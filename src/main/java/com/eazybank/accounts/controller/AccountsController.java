package com.eazybank.accounts.controller;

import java.beans.Customizer;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eazybank.accounts.constants.AccountsConstants;
import com.eazybank.accounts.dto.CustomerDto;
import com.eazybank.accounts.dto.ResponseDto;
import com.eazybank.accounts.service.IAccountsService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping(path = "/api", produces = "application/json")
@AllArgsConstructor
public class AccountsController {
    private IAccountsService accountsService;

    @PostMapping("/createAccounts")
    public ResponseEntity<ResponseDto> createAccounts(@RequestBody CustomerDto customerDto) {
        // Logic to create accounts for the customer
        accountsService.createAccount(customerDto);
        ResponseDto response = new ResponseDto(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/fetchAccounts")
    public ResponseEntity<CustomerDto> fetchAccounts(@RequestParam String mobileNumber) {
        CustomerDto customerDto = accountsService.fetchAccounts(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(customerDto);
    }

}
