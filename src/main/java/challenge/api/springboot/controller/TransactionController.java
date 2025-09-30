package challenge.api.springboot.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import challenge.api.springboot.Service.TransactionService;
import challenge.api.springboot.model.Transaction;
import challenge.api.springboot.model.dto.StatisticsResponse;
import challenge.api.springboot.model.dto.TransactionRequest;
import challenge.api.springboot.model.dto.TransactionResponse;
import io.micrometer.core.ipc.http.HttpSender.Response;
import jakarta.validation.Valid;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;



@RestController
@RequestMapping("/transaction")
public class TransactionController {
    
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping()
    public ResponseEntity<Void> createTransaction(@Valid @RequestBody TransactionRequest request) {
        if (request.getDateTime().isAfter(OffsetDateTime.now()) || request.getValue() < 0 ){
            return ResponseEntity.unprocessableEntity().build();
        }
        transactionService.addTransaction(new Transaction(request.getValue(), request.getDateTime()));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @GetMapping()
    @ResponseBody
    public ResponseEntity<List<TransactionResponse>> getTransactions() {
        List<Transaction> transactions = this.transactionService.GetTransactions();
        if (transactions.size() == 0){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(
            transactions.stream()
            .map(this::convertToDto)
            .collect(Collectors.toList())
        );
    }

    @DeleteMapping
    public ResponseEntity<Void> clearTransactions(){
        this.transactionService.clearTransactions();
        return ResponseEntity.ok().build();
    }

    private TransactionResponse convertToDto(Transaction transaction) {
        return new TransactionResponse(transaction);
    }
    
}
