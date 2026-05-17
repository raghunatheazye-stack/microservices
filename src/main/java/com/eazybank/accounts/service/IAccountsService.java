package com.eazybank.accounts.service;

import com.eazybank.accounts.dto.CustomerDto;

public interface IAccountsService {

    /**
     * This method is responsible for creating a new account for a customer. It
     * takes a CustomerDto object as input, which contains the necessary information
     * about the customer. The method will handle the logic to create an account
     * based on the provided customer details.
     */
    void createAccount(CustomerDto customerDto);

    CustomerDto fetchAccounts(String mobileNumber);

}
