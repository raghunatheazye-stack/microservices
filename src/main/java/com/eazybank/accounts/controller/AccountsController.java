package com.eazybank.accounts.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eazybank.accounts.constants.AccountsConstants;
import com.eazybank.accounts.dto.AccountsContactDto;
import com.eazybank.accounts.dto.CustomerDto;
import com.eazybank.accounts.dto.ResponseDto;
import com.eazybank.accounts.service.IAccountsService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping(path = "/api", produces = "application/json")
@Validated
@AllArgsConstructor
public class AccountsController {

    private IAccountsService accountsService;

    @Autowired
    private AccountsContactDto accountsContactDto;

    @PostMapping("/createAccounts")
    public ResponseEntity<ResponseDto> createAccounts(@Valid @RequestBody CustomerDto customerDto) {
        // Logic to create accounts for the customer
        accountsContactDto.message();
        accountsService.createAccount(customerDto);
        // ResponseDto response = new ResponseDto(AccountsConstants.STATUS_201,
        // AccountsConstants.MESSAGE_201);
        ResponseDto response = new ResponseDto(AccountsConstants.STATUS_201, accountsContactDto.message());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/fetchAccounts")
    public ResponseEntity<CustomerDto> fetchAccounts(
            @RequestParam @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits") String mobileNumber) {
        CustomerDto customerDto = accountsService.fetchAccounts(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(customerDto);
    }

}
