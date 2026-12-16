package com.robson.smartbudget.service;
import com.robson.smartbudget.dto.TransactionRequest;
import com.robson.smartbudget.model.*;
import com.robson.smartbudget.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Service public class TransactionService {
 private final TransactionRepository repository;
 public TransactionService(TransactionRepository repository){this.repository=repository;}
 @Transactional public Transaction create(TransactionRequest request){
  if(request.amount()==null||request.amount().signum()<=0)throw new IllegalArgumentException("O valor deve ser positivo");
  return repository.save(new Transaction(request.type(),request.amount(),request.category().trim(),request.description().trim(),request.date()==null?LocalDate.now():request.date()));
 }
 @Transactional(readOnly=true) public List<Transaction> list(){return repository.findAll();}
 @Transactional(readOnly=true) public BigDecimal balance(){return repository.findAll().stream().map(t->t.getType()==TransactionType.INCOME?t.getAmount():t.getAmount().negate()).reduce(BigDecimal.ZERO,BigDecimal::add);}
 @Transactional(readOnly=true) public BigDecimal categoryExpenses(String category,int year,int month){LocalDate start=LocalDate.of(year,month,1);return repository.findByTypeAndCategoryIgnoreCaseAndDateBetween(TransactionType.EXPENSE,category,start,start.plusMonths(1).minusDays(1)).stream().map(Transaction::getAmount).reduce(BigDecimal.ZERO,BigDecimal::add);}
 @Transactional(readOnly=true) public String monthlySummary(int year,int month){LocalDate start=LocalDate.of(year,month,1);var transactions=repository.findByDateBetween(start,start.plusMonths(1).minusDays(1));BigDecimal income=BigDecimal.ZERO,expense=BigDecimal.ZERO;for(var t:transactions){if(t.getType()==TransactionType.INCOME)income=income.add(t.getAmount());else expense=expense.add(t.getAmount());}return "Receitas: R$ "+income+"; despesas: R$ "+expense+"; saldo do periodo: R$ "+income.subtract(expense);}
}
