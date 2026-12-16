package com.robson.smartbudget.dto;
import com.robson.smartbudget.model.TransactionType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record TransactionRequest(@NotNull TransactionType type,@NotNull @DecimalMin("0.01") BigDecimal amount,@NotBlank String category,@NotBlank String description,LocalDate date) {}
