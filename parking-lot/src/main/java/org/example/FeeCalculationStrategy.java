package org.example;

public interface FeeCalculationStrategy {
    double calculateFee(Ticket ticket, int currentTime);
}
