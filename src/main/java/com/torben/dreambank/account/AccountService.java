package com.torben.dreambank.account;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.torben.dreambank.account.dto.AccountDTO;
import com.torben.dreambank.exception.NotFoundException;
import com.torben.dreambank.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository; // Like constructor DI because of the @RequiredArgsConstructor
    private final UserRepository userRepository; // To check if user exists

    public List<AccountDTO> getAccounts(UUID userId) {
        if (!userRepository.existsById(userId)) {
            throw new NotFoundException("User not found");
        }

        return accountRepository.findByUserId(userId)
                .stream()
                .map(account -> new AccountDTO(
                        account.getId(),
                        account.getName(),
                        account.getType(),
                        account.getBalance(),
                        account.getCurrency()

                )).toList();
    }

}
