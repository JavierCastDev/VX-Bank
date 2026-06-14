package com.vx.vxbank.config;

import com.vx.vxbank.entities.Account;
import com.vx.vxbank.entities.User;
import com.vx.vxbank.repositories.AccountRepository;
import com.vx.vxbank.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class InitialDataConfiguration {

    @Bean
    public CommandLineRunner initializeData(AccountRepository accountRepository, UserRepository userRepository) {
        return args -> {
            var centralAccount = accountRepository.findByAccountNumber("0000000000");
            var centralUser = userRepository.findByEmail("vxbankcentral@gmail.com");

            if (centralAccount.isEmpty() && centralUser.isEmpty()) {

                User createCentralUser = new User();
                createCentralUser.setEmail("vxbankcentral@gmail.com");
                createCentralUser.setPassword("password");
                createCentralUser.setFirstName("VX");
                createCentralUser.setLastName("BANK");
                createCentralUser.setPhone("5511240647");
                userRepository.save(createCentralUser);

                Account createCentralAccount = new Account();
                createCentralAccount.setAccountNumber("0000000000");
                createCentralAccount.setUser(createCentralUser);
                createCentralAccount.setBalance(BigDecimal.valueOf(1_000_000));
                accountRepository.save(createCentralAccount);
            }
        };
    }
}
