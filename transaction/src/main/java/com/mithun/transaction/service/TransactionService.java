package com.mithun.transaction.service;

import com.mithun.transaction.model.Transaction;
import com.mithun.transaction.repo.TransactionRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class TransactionService {

    @Autowired
    TransactionRepo transactionRepo;

    public Transaction makeTransaction(@Valid Transaction data) {
        try{
            Transaction saveData = new Transaction();
            saveData.setDate(LocalDate.now());
            saveData.setTime(LocalTime.now());
            saveData.setTransactionType(data.getTransactionType());
            saveData.setAmount(data.getAmount());
            saveData.setStatus("Successful");
            saveData.setTransactionTo(data.getTransactionTo());

            return transactionRepo.save(saveData);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
