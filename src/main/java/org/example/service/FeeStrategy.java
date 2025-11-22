package org.example.service;

import org.example.entity.Ticket;

public interface FeeStrategy {
    double calculateFee(Ticket ticket);
}