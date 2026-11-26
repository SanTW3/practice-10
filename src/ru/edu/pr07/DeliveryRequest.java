package ru.edu.pr07;

public record DeliveryRequest(DeliveryType type, double distanceKm, double weightKg, double orderAmount) {
    public DeliveryRequest {
        if (type == null || !Double.isFinite(distanceKm) || distanceKm < 0
                || !Double.isFinite(weightKg) || weightKg < 0
                || !Double.isFinite(orderAmount) || orderAmount < 0) {
            throw new IllegalArgumentException("invalid request");
        }
    }
}
