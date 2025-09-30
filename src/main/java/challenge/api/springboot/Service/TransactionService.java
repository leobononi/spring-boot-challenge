package challenge.api.springboot.Service;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.springframework.stereotype.Service;

import challenge.api.springboot.model.Transaction;

@Service
public class TransactionService {
    
    private final Queue<Transaction> transactions = new ConcurrentLinkedQueue<>();


    public void addTransaction(Transaction transaction){
        transactions.add(transaction);
    }

    public void clearTransactions(){
        transactions.clear();
    }

    public List<Transaction> GetTransactions() {
        return transactions.stream().toList();
    }

    public DoubleSummaryStatistics getStatistics(){
        OffsetDateTime now = OffsetDateTime.now();
        return transactions.stream()
            .filter(t -> t.getDateTime().isAfter(now.minusSeconds(30)))
            .mapToDouble(Transaction::getValue)
            .summaryStatistics();
    }
}
