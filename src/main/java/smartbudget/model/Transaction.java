package com.robson.smartbudget.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="transactions") public class Transaction {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private TransactionType type;
 @Column(nullable=false,precision=15,scale=2) private BigDecimal amount;
 @Column(nullable=false) private String category;
 @Column(nullable=false) private String description;
 @Column(nullable=false) private LocalDate date;
 protected Transaction() {}
 public Transaction(TransactionType type,BigDecimal amount,String category,String description,LocalDate date){this.type=type;this.amount=amount;this.category=category;this.description=description;this.date=date;}
 public Long getId(){return id;} public TransactionType getType(){return type;} public BigDecimal getAmount(){return amount;} public String getCategory(){return category;} public String getDescription(){return description;} public LocalDate getDate(){return date;}
}
