package com.mithun.transaction.model;

import com.mithun.transaction.customAnnotation.TransactionType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    private LocalDate date;
    private LocalTime time;
    @TransactionType
    private String transactionType;
    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be greater than 0")
    @DecimalMax(value= "50000.0",message = "Amount should not exceed 50000.0")
    private Double amount;
    private String status;
    @NotBlank(message = "Transaction To cannot be blank")
    private String transactionFrom;
    @NotBlank(message = "Transaction To cannot be blank")
    private String transactionTo;
   // @DecimalMin(value = "0.00")
    private Double totalAmount = 0.0;

    public Transaction() {
    }

    public Transaction(Long transactionId, LocalDate date, LocalTime time, String transactionType, Double amount, String status, String transactionFrom, String transactionTo,Double totalAmount) {
        this.transactionId = transactionId;
        this.date = date;
        this.time = time;
        this.transactionType = transactionType;
        this.amount = amount;
        this.status = status;
        this.transactionFrom = transactionFrom;
        this.transactionTo = transactionTo;
        this.totalAmount = totalAmount;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransactionFrom() {
        return transactionFrom;
    }

    public void setTransactionFrom(String transactionFrom) {
        this.transactionFrom = transactionFrom;
    }

    public String getTransactionTo() {
        return transactionTo;
    }

    public void setTransactionTo(String transactionTo) {
        this.transactionTo = transactionTo;
    }

    public void setTotalAmount(Double totalAmount){
        this.totalAmount = totalAmount;
    }

    public Double getTotalAmount(){
        return totalAmount;
    }
}
