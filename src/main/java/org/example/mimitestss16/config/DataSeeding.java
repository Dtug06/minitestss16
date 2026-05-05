package org.example.mimitestss16.config;

import org.example.mimitestss16.entity.TransactionHistory;
import org.example.mimitestss16.entity.Wallet;
import org.example.mimitestss16.repository.TransactionHistoryRepository;
import org.example.mimitestss16.repository.WalletRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeding {

    @Bean
    CommandLineRunner initDatabase(WalletRepository walletRepository,
                                   TransactionHistoryRepository transactionHistoryRepository) {
        return args -> {
            Wallet wallet1 = new Wallet();
            wallet1.setBalance(1000.0);

            Wallet wallet2 = new Wallet();
            wallet2.setBalance(500.0);

            walletRepository.save(wallet1);
            walletRepository.save(wallet2);
            TransactionHistory th1 = new TransactionHistory();
            th1.setMoney(-200.0);
            th1.setWallet(wallet1);

            TransactionHistory th2 = new TransactionHistory();
            th2.setMoney(300.0);
            th2.setWallet(wallet1);

            transactionHistoryRepository.save(th1);
            transactionHistoryRepository.save(th2);

            TransactionHistory th3 = new TransactionHistory();
            th3.setMoney(-100.0);
            th3.setWallet(wallet2);

            transactionHistoryRepository.save(th3);

            System.out.println("Data seeding completed!");
        };
    }
}

