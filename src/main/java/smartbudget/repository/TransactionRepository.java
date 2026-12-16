package com.robson.smartbudget.repository;
import com.robson.smartbudget.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface TransactionRepository extends JpaRepository<Transaction,Long> {
 List<Transaction> findByDateBetween(LocalDate start,LocalDate end);
 List<Transaction> findByTypeAndCategoryIgnoreCaseAndDateBetween(TransactionType type,String category,LocalDate start,LocalDate end);
}
