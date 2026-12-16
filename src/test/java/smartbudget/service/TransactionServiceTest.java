package com.robson.smartbudget.service;
import com.robson.smartbudget.dto.TransactionRequest;
import com.robson.smartbudget.model.*;
import com.robson.smartbudget.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class TransactionServiceTest {
 @Test void rejectsNegativeAmount(){var service=new TransactionService(mock(TransactionRepository.class));assertThrows(IllegalArgumentException.class,()->service.create(new TransactionRequest(TransactionType.EXPENSE,new BigDecimal("-1"),"Casa","Teste",LocalDate.now())));}
 @Test void computesBalance(){var repository=mock(TransactionRepository.class);when(repository.findAll()).thenReturn(List.of(new Transaction(TransactionType.INCOME,new BigDecimal("200"),"Salario","Entrada",LocalDate.now()),new Transaction(TransactionType.EXPENSE,new BigDecimal("75"),"Casa","Saida",LocalDate.now())));assertEquals(0,new TransactionService(repository).balance().compareTo(new BigDecimal("125")));}
}
