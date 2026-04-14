package com.torben.dreambank.account;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.torben.dreambank.dashboard.DashboardService;
import com.torben.dreambank.dashboard.dto.DashboardDTO;
import com.torben.dreambank.user.User;
import com.torben.dreambank.user.UserRepository;

// TODO: Mock all stuffs in @BeforeEach
@ExtendWith(MockitoExtension.class)
public class AccountServiceTest {
    @Mock
    private UserRepository userRepository;

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private DashboardService dashboardService;

    @Test
    void shouldReturnDashboardData() {
        UUID userId = UUID.randomUUID();

        User user = new User();
        user.setFirstName("John");
        user.setLastName("Doe");

        Account acc1 = new Account();
        acc1.setBalance(BigDecimal.valueOf(100));

        Account acc2 = new Account();
        acc2.setBalance(BigDecimal.valueOf(200));

        Mockito.when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        Mockito.when(accountRepository.findByUserId(userId)).thenReturn(List.of(acc1, acc2));

        DashboardDTO dashboardDTO = dashboardService.geDashboard(userId);

        assertEquals("John Doe", user.getFullName());
        assertEquals(BigDecimal.valueOf(300), dashboardDTO.totalBalance());
        assertEquals("USD", dashboardDTO.currency());
    }

}
