package com.torben.dreambank;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.torben.dreambank.account.Account;
import com.torben.dreambank.account.AccountRepository;
import com.torben.dreambank.user.User;
import com.torben.dreambank.user.UserRepository;

@SpringBootApplication
public class DreambankApplication {

	public static void main(String[] args) {
		SpringApplication.run(DreambankApplication.class, args);
	}

	@Bean
	CommandLineRunner init(UserRepository userRepository, AccountRepository accountRepository) {
		return args -> {
			User user = new User();
			user.setFirstName("John");
			user.setLastName("Doe");
			user.setEmail("john.doe@example.com");
			user.setPassword("password123"); 
			user.setDateOfBirth(LocalDate.of(1990, 5, 15));
			user.setTelephoneNumber("+4923423423432");

			user.setStreetAddress("Musterstraße 12");
			user.setCity("Dortmund");
			user.setState("NRW");
			user.setZipCode("44135");
			user.setCountry("Germany");

			user.setIdType("Passport");
			user.setIdNumber("C01X9AB23");

			user.setEmploymentStatus("Employed");
			user.setAnnualIncome(new BigDecimal("55000"));

			userRepository.save(user);

			System.out.println("Dummy user inserted with id: " + user.getId());

			Account acc1 = new Account();
			acc1.setName("Main Checking");
			acc1.setType("checking");
			acc1.setBalance(BigDecimal.valueOf(2500));
			acc1.setCurrency("USD");
			acc1.setUser(user);

			Account acc2 = new Account();
			acc2.setName("Savings");
			acc2.setType("savings");
			acc2.setBalance(BigDecimal.valueOf(10000));
			acc2.setCurrency("USD");
			acc2.setUser(user);

			accountRepository.save(acc1);
			accountRepository.save(acc2);
			;
		};
	}

}
