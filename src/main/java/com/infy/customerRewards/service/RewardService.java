package com.infy.customerRewards.service;


import com.infy.customerRewards.dto.CustomerDTO;
import com.infy.customerRewards.dto.CustomerResponseDTO;
import com.infy.customerRewards.dto.RewardResponseDTO;
import com.infy.customerRewards.dto.TransactionDTO;

import java.time.LocalDate;
import java.util.List;

public interface RewardService {
    
    CustomerResponseDTO createCustomer(CustomerDTO customerDTO);
    
    List<TransactionDTO> getCustomerTransactions(Long customerId);
    
    RewardResponseDTO getRewardsForCustomer(Long customerId, LocalDate startDate, LocalDate endDate);
}