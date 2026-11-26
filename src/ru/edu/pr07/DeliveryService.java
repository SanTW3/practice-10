package ru.edu.pr07;

public final class DeliveryService {
    private final DeliveryPolicyFactory factory = new DeliveryPolicyFactory();

    public double calculate(DeliveryRequest request) {
        if (request == null) throw new IllegalArgumentException("request is null");
        DeliveryPolicy policy = factory.get(request.type());
        if (!policy.supports(request)) throw new IllegalArgumentException("unsupported delivery");
        double cost = policy.calculateCost(request);
        if (!Double.isFinite(cost)) throw new IllegalArgumentException("cost overflow");
        return cost;
    }

    public double addDroneCost(DeliveryService service, DeliveryRequest request) {
        if (service == null || request == null) throw new IllegalArgumentException("arguments required");
        return service.calculate(new DeliveryRequest(DeliveryType.DRONE,
                request.distanceKm(), request.weightKg(), request.orderAmount()));
    }
}
