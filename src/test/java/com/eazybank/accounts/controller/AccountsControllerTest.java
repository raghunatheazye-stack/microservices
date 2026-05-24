package com.eazybank.accounts.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import com.eazybank.accounts.dto.CustomerDto;
import com.eazybank.accounts.service.impl.AccountsServiceImpl;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class AccountsControllerTest {
    @Mock
    private AccountsServiceImpl accountsService;

    @Test
    void fetchAccountsValidMobileNumber() {
        CustomerDto customerDto1 = new CustomerDto();
        CustomerDto customerDto = accountsService.fetchAccounts("1234567890");
        assertEquals(customerDto, customerDto1);
    }

}
