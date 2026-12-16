package org.example;

public class FixedFeeCalculationStrategy implements FeeCalculationStrategy{

    private double fixedFee = 10d;
    @Override
    public double calculateFee(Ticket ticket, int currentTime) {
        return fixedFee * (currentTime - ticket.getEntryTime());
    }
}
