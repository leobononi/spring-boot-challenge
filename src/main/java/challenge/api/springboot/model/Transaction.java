package challenge.api.springboot.model;

import java.time.OffsetDateTime;

public class Transaction {
    private double value;
    private OffsetDateTime dateTime;

    public Transaction (final double value, final OffsetDateTime dateTime){
        this.value = value;
        this.dateTime = dateTime;
    }

    public double getValue(){
        return this.value;
    }

    public OffsetDateTime getDateTime(){
        return this.dateTime;
    }
}
