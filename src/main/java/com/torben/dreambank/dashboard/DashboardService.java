package com.torben.dreambank.dashboard;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.torben.dreambank.account.Account;
import com.torben.dreambank.account.AccountRepository;
import com.torben.dreambank.account.dto.AccountDTO;
import com.torben.dreambank.dashboard.dto.DashboardDTO;
import com.torben.dreambank.exception.NotFoundException;
import com.torben.dreambank.user.User;
import com.torben.dreambank.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardService {
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    public DashboardDTO geDashboard(UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));

        List<Account> accounts = accountRepository.findByUserId(userId);

        List<AccountDTO> accountDtos = accounts.stream().map(account -> new AccountDTO(
                account.getId(),
                account.getName(),
                account.getType(),
                account.getBalance(),
                account.getCurrency())).toList();

        BigDecimal totalBalance = accounts.stream().map(Account::getBalance).reduce(BigDecimal.ZERO, BigDecimal::add);

        return new DashboardDTO(
                user.getFullName(),
                totalBalance ,
                "USD",
                accountDtos

        );
    }

}
