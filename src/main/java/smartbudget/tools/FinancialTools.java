package com.robson.smartbudget.tools;
import com.robson.smartbudget.dto.TransactionRequest;
import com.robson.smartbudget.model.TransactionType;
import com.robson.smartbudget.service.TransactionService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
@Component public class FinancialTools {
 private final TransactionService service;
 public FinancialTools(TransactionService service){this.service=service;}
 @Tool(description="Registra uma receita ou despesa em reais. Tipo INCOME para receita ou EXPENSE para despesa. Exige confirmacao explicita do usuario na mensagem atual.")
 public String registerTransaction(String type,BigDecimal amount,String category,String description){var t=service.create(new TransactionRequest(TransactionType.valueOf(type.toUpperCase()),amount,category,description,LocalDate.now()));return "Transacao registrada com id "+t.getId();}
 @Tool(description="Consulta saldo financeiro total em reais") public String getBalance(){return "Saldo: R$ "+service.balance();}
 @Tool(description="Consulta despesas de uma categoria em determinado mes e ano") public String expensesByCategory(String category,int year,int month){return "Despesas de "+category+": R$ "+service.categoryExpenses(category,year,month);}
 @Tool(description="Resumo de receitas, despesas e saldo de determinado mes e ano") public String monthlySummary(int year,int month){return service.monthlySummary(year,month);}
}
