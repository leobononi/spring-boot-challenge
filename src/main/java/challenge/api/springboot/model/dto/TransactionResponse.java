package challenge.api.springboot.model.dto;

import java.time.OffsetDateTime;

import challenge.api.springboot.model.Transaction;

public class TransactionResponse {

    private double value;
    private OffsetDateTime dateTime;
    
    public TransactionResponse(Transaction transaction) {
        this.value = transaction.getValue();
        this.dateTime = transaction.getDateTime();
    }

    public OffsetDateTime getDateTime() {
        return dateTime;
    }
    public double getValue() {
        return value;
    }
}
