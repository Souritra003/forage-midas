package com.jpmc.midascore.component;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.stereotype.Component;
import com.jpmc.midascore.foundation.Transaction;

@Component
public class DatabaseConduit {
    private final UserRepository userRepository;

    public DatabaseConduit(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public void processTransaction(Transaction transaction) {

            Long userId = transaction.getUserId();
            Double amount = (double) transaction.getAmount();

            // Fetch user if exists, else create new
            UserRecord userRecord = userRepository
                    .findById(userId)
                    .orElseGet(() -> {
                        UserRecord user = new UserRecord();
                        user.setUserId(userId);
                        user.setBalance(0.0F);
                        return user;
                    });

            // Update balance
            userRecord.setBalance((float) (userRecord.getBalance() + amount));

            // Save back to DB
            userRepository.save(userRecord);
        }

    public void save(UserRecord userRecord) {
        userRepository.save(userRecord);
    }

}
