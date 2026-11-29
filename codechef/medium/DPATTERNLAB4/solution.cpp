package com.strategy;

public class StandardShipping implements ShippingStrategy {

    @Override
    public double calculateCost(double weight) {
        return weight * 5;
    }
}