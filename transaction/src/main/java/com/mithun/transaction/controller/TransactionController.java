package com.mithun.transaction.controller;

import com.mithun.transaction.model.Transaction;
import com.mithun.transaction.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalTime;

@RestController
public class TransactionController {

    @Autowired
    TransactionService transactionService;

    @GetMapping("test")
    public void getDate(){
        LocalDate date1 = LocalDate.now();
        LocalTime time1 = LocalTime.now();
        System.out.println(date1);
        System.out.println(time1);
    }

    @PostMapping("transaction")
    public Transaction makeTransaction(@Valid @RequestBody Transaction data) {
        return transactionService.makeTransaction(data);
    }
}
