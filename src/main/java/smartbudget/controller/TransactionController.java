package com.robson.smartbudget.controller;
import com.robson.smartbudget.dto.TransactionRequest;
import com.robson.smartbudget.model.Transaction;
import com.robson.smartbudget.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
@RestController @RequestMapping("/api/transactions") public class TransactionController {
 private final TransactionService service;public TransactionController(TransactionService service){this.service=service;}
 @PostMapping public Transaction create(@Valid @RequestBody TransactionRequest request){return service.create(request);}
 @GetMapping public List<Transaction> list(){return service.list();}
 @GetMapping("/balance") public Map<String,BigDecimal> balance(){return Map.of("balance",service.balance());}
 @GetMapping("/expenses") public Map<String,BigDecimal> expenses(@RequestParam String category,@RequestParam int year,@RequestParam int month){return Map.of("total",service.categoryExpenses(category,year,month));}
 @GetMapping("/summary") public Map<String,String> summary(@RequestParam int year,@RequestParam int month){return Map.of("summary",service.monthlySummary(year,month));}
}
