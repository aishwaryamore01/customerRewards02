package com.infy.customerRewards.dto;

import java.util.List;
import java.util.Map;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RewardResponseDTO {
    private Long customerId;
    private String custName;
    private String phoneNo;
    private List<TransactionDTO> transactions;
    private Map<String, Integer> monthlyRewards;
    private int totalRewards;
    private Map<String, String> timeFrame;

    // Default constructor
    public RewardResponseDTO() {}

    // Builder constructor
    private RewardResponseDTO(Builder builder) {
        this.customerId = builder.customerId;
        this.custName = builder.custName;
        this.phoneNo = builder.phoneNo;
        this.transactions = builder.transactions;
        this.monthlyRewards = builder.monthlyRewards;
        this.totalRewards = builder.totalRewards;
        this.timeFrame = builder.timeFrame;
    }

    // Static builder method
    public static Builder builder() {
        return new Builder();
    }

    // Getters and setters
    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public List<TransactionDTO> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<TransactionDTO> transactions) {
        this.transactions = transactions;
    }

    public Map<String, Integer> getMonthlyRewards() {
        return monthlyRewards;
    }

    public void setMonthlyRewards(Map<String, Integer> monthlyRewards) {
        this.monthlyRewards = monthlyRewards;
    }

    public int getTotalRewards() {
        return totalRewards;
    }

    public void setTotalRewards(int totalRewards) {
        this.totalRewards = totalRewards;
    }

    public Map<String, String> getTimeFrame() {
        return timeFrame;
    }

    public void setTimeFrame(Map<String, String> timeFrame) {
        this.timeFrame = timeFrame;
    }

    // Builder class
    public static class Builder {
        private Long customerId;
        private String custName;
        private String phoneNo;
        private List<TransactionDTO> transactions;
        private Map<String, Integer> monthlyRewards;
        private int totalRewards;
        private Map<String, String> timeFrame;

        public Builder customerId(Long customerId) {
            this.customerId = customerId;
            return this;
        }

        public Builder custName(String custName) {
            this.custName = custName;
            return this;
        }

        public Builder phoneNo(String phoneNo) {
            this.phoneNo = phoneNo;
            return this;
        }

        public Builder transactions(List<TransactionDTO> transactions) {
            this.transactions = transactions;
            return this;
        }

        public Builder monthlyRewards(Map<String, Integer> monthlyRewards) {
            this.monthlyRewards = monthlyRewards;
            return this;
        }

        public Builder totalRewards(int totalRewards) {
            this.totalRewards = totalRewards;
            return this;
        }

        public Builder timeFrame(Map<String, String> timeFrame) {
            this.timeFrame = timeFrame;
            return this;
        }

        public RewardResponseDTO build() {
            return new RewardResponseDTO(this);
        }
    }
}