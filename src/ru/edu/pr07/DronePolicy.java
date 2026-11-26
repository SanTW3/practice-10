package ru.edu.pr07;

public final class DronePolicy implements DeliveryPolicy {
    @Override
    public boolean supports(DeliveryRequest request) {
        return request.type() == DeliveryType.DRONE && request.weightKg() <= 5 && request.distanceKm() <= 20;
    }

    @Override
    public double calculateCost(DeliveryRequest request) {
        return request.distanceKm() * 200;
    }
}
