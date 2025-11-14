package com.example.RE3.model;

import com.example.RE3.model.status.TransactionStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="property_id",nullable=false)
    private Property property;
    @ManyToOne
    @JoinColumn(name="seller_id",nullable=false)
    private User seller;
    @ManyToOne
    @JoinColumn(name="buyer_id",nullable=false)
    private User buyer;
    @Column(nullable=false)
    private LocalDateTime transactionDate;

    public Transaction(Property property, User seller, User buyer, LocalDateTime transactionDate, TransactionStatus status) {
        this.property = property;
        this.seller = seller;
        this.buyer = buyer;
        this.transactionDate = transactionDate;
        this.status = status;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public String getTransactionHash() {
        return transactionHash;
    }

    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public User getBuyer() {
        return buyer;
    }

    public void setBuyer(User buyer) {
        this.buyer = buyer;
    }

    public User getSeller() {
        return seller;
    }

    public void setSeller(User seller) {
        this.seller = seller;
    }

    public Property getProperty() {
        return property;
    }

    public void setProperty(Property property) {
        this.property = property;
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private TransactionStatus status;

    private String transactionHash;//optional blockchain ref
    private Double amount;
    private String remarks;
    public Transaction(){}

}
