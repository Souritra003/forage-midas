package com.jpmc.midascore.component;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.UserRepository;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class FinalBalancePrinter {

    private final UserRepository userRepository;

    public FinalBalancePrinter(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PreDestroy
    public void printWaldorfBalance() {
        userRepository.findById(Long.valueOf("waldorf")).ifPresent(user -> {
            long finalBalance = (long) Math.floor(user.getBalance());
            System.out.println(finalBalance);
        });
    }
}
