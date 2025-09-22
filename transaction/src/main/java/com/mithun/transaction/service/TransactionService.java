package com.mithun.transaction.service;

import com.mithun.transaction.exceptionHandling.TransactionExceptions;
import com.mithun.transaction.model.BankDto;
import com.mithun.transaction.model.Transaction;
import com.mithun.transaction.repo.TransactionRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import javax.xml.transform.TransformerException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    TransactionRepo transactionRepo;

    public Transaction makeTransaction(Long accountId,@Valid Transaction data) {
        try{
                Transaction saveData = new Transaction();
                saveData.setDate(LocalDate.now());
                saveData.setTime(LocalTime.now());
                saveData.setTransactionType(data.getTransactionType());
                saveData.setAmount(data.getAmount());
                saveData.setStatus("Successful");
                saveData.setTransactionFrom(Long.toString(accountId));
                saveData.setTransactionTo(data.getTransactionTo());
                if(data.getTransactionType().equalsIgnoreCase("credited")) saveData.setTotalAmount(saveData.getTotalAmount()+ data.getAmount());
                else saveData.setTotalAmount(saveData.getTotalAmount() - data.getAmount());

                return transactionRepo.save(saveData);
        } catch (Exception e) {
            throw new RuntimeException("Please make sure Transaction Type should be CREDITED or DEBITED  and   Amount should be less than RS: 50000.0 " + e.getMessage());
        }
    }

    public Transaction actualTransaction(Long accountId, @Valid Transaction data) {
        try{
            String bankUrl = "http://localhost:8081/bank/getBankByAccId/{accountId}";
            String bankUrlAccId = UriComponentsBuilder.fromUriString(bankUrl)
                    .buildAndExpand(accountId)
                    .toString();
            ResponseEntity<BankDto> bankData = restTemplate.exchange(bankUrlAccId, HttpMethod.GET,null, BankDto.class);
            if(bankData.getBody() != null){
                return this.makeTransaction(accountId,data);
            }
            else {
                throw new RuntimeException("Bank Account not found. Please Create an account");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
