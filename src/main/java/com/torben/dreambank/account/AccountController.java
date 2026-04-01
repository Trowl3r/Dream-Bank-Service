package com.torben.dreambank.account;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.torben.dreambank.account.dto.AccountDTO;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService; // Like constructor DI because of the @RequiredArgsConstructor

    @GetMapping("/{userId}")
    public List<AccountDTO> getAccounts(@PathVariable() UUID userId) {
        return accountService.getAccounts(userId);
    }
    

}
