package com.torben.dreambank.dashboard.dto;

import java.math.BigDecimal;
import java.util.List;

import com.torben.dreambank.account.dto.AccountDTO;

public record DashboardDTO(
        String userName,
        BigDecimal totalBalance,
        String currency,
        List<AccountDTO> accounts) {
}
