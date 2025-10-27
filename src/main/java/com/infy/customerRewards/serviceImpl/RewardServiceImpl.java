package com.infy.customerRewards.serviceImpl;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.infy.customerRewards.dto.CustomerDTO;
import com.infy.customerRewards.dto.CustomerResponseDTO;
import com.infy.customerRewards.dto.RewardResponseDTO;
import com.infy.customerRewards.dto.TransactionDTO;
import com.infy.customerRewards.entity.Customer;
import com.infy.customerRewards.entity.Transaction;
import com.infy.customerRewards.repository.CustomerRepository;
import com.infy.customerRewards.repository.TransactionRepository;
import com.infy.customerRewards.service.RewardService;
import com.infy.customerRewards.utility.RewardCalculator;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class RewardServiceImpl implements RewardService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private Environment env;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RewardCalculator rewardCalculator;

    @Override
    public CustomerResponseDTO createCustomer(CustomerDTO customerDTO) {
        Customer customer = mapper.map(customerDTO, Customer.class);

        if (customer.getTransactions() != null) {
            customer.getTransactions().forEach(tx -> tx.setCustomer(customer));
        }
        customer.setPhoneNo(passwordEncoder.encode(customer.getPhoneNo()));
        Customer savedCustomer = customerRepository.save(customer);
        return mapper.map(savedCustomer, CustomerResponseDTO.class);
    }
    
    @Override
    public List<TransactionDTO> getCustomerTransactions(Long customerId) {
        List<Transaction> transactions = transactionRepository.findByCustomerId(customerId);

        return transactions.stream()
                .map(tx -> {
                    TransactionDTO dto = mapper.map(tx, TransactionDTO.class);
                    dto.setRewardPoints(rewardCalculator.calculatePoints(tx.getAmount()));
                    return dto;
                })
                .toList();
    }

    @Override
    public RewardResponseDTO getRewardsForCustomer(Long customerId, LocalDate startDate, LocalDate endDate) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException(
                        String.format("%s %d", env.getProperty("customer.notfound", "Customer not found:"), customerId)
                ));

        List<Transaction> transactions = transactionRepository
                .findByCustomerIdAndDateBetween(customerId, startDate, endDate);

        if (transactions.isEmpty()) {
            throw new RuntimeException(env.getProperty("transaction.notfound", "No transactions found"));
        }

        return buildRewardResponse(customer, transactions, startDate, endDate);
    }

    private RewardResponseDTO buildRewardResponse(Customer customer, List<Transaction> transactions, 
                                                 LocalDate startDate, LocalDate endDate) {
        RewardCalculator.RewardCalculationResult calculationResult = rewardCalculator.calculateRewards(transactions);
        
        Map<String, String> timeFrame = Map.of(
            "startDate", startDate.toString(),
            "endDate", endDate.toString()
        );

        return RewardResponseDTO.builder()
                .customerId(customer.getId())
                .custName(customer.getCustName())
                .phoneNo(customer.getPhoneNo())
                .transactions(calculationResult.transactionDTOs())
                .monthlyRewards(calculationResult.monthlyRewards())
                .totalRewards(calculationResult.totalRewards())
                .timeFrame(timeFrame)
                .build();
    }
}
