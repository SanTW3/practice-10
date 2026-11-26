package ru.edu.pr07;

import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.*;
import java.util.*;

public final class SelfCheck {
    private static int passed, failed;
    interface Test { void run() throws Exception; }
    private static void check(String name, Test test) {
        try { test.run(); passed++; System.out.println("PASS " + name); }
        catch (Throwable e) { failed++; System.out.println("FAIL " + name + " " + e); }
    }
    private static void expect(boolean condition) {
        if (!condition) throw new AssertionError("unexpected result");
    }
    private static void error(Class<? extends Throwable> type, Test test) throws Exception {
        try { test.run(); }
        catch (Throwable e) { if (type.isInstance(e)) return; throw new AssertionError(e); }
        throw new AssertionError("exception expected");
    }
    private static DeliveryRequest req(DeliveryType t, double d, double w, double a) { return new DeliveryRequest(t,d,w,a); }
    private static double cost(DeliveryType t, double d, double w, double a) { return new DeliveryService().calculate(req(t,d,w,a)); }
    private static void close(double a, double b) { expect(Math.abs(a-b) < 0.001); }
    public static void main(String[] args) throws Exception {
        if (args.length > 0 && args[0].equals("--interactive")) { interactive(); return; }
        units();
        data();
        System.out.println("TOTAL PASS=" + passed + " FAIL=" + failed);
        if (failed > 0) System.exit(1);
    }
    private static void units() {
        // pickup supports
        check("unit/1 pickup supports", () -> { expect(new PickupPolicy().supports(req(DeliveryType.STANDARD, 100, 100, 0))); });
        // pickup cost
        check("unit/2 pickup cost", () -> { close(new PickupPolicy().calculateCost(req(DeliveryType.PICKUP, 0, 10, 8000)), 0); });
        // standard supports
        check("unit/3 standard supports", () -> { expect(new StandardCourierPolicy().supports(req(DeliveryType.STANDARD, 12, 15, 0))); });
        // standard wrong type
        check("unit/4 standard wrong type", () -> { expect(!new StandardCourierPolicy().supports(req(DeliveryType.EXPRESS, 12, 1, 0))); });
        // standard overweight
        check("unit/5 standard overweight", () -> { expect(!new StandardCourierPolicy().supports(req(DeliveryType.STANDARD, 12, 25, 0))); });
        // standard distance
        check("unit/6 standard distance", () -> { close(cost(DeliveryType.STANDARD, 12, 4.5, 0), 600); });
        // standard minimum
        check("unit/7 standard minimum", () -> { close(cost(DeliveryType.STANDARD, 5, 1, 0), 500); });
        // express supports
        check("unit/8 express supports", () -> { expect(new ExpressPolicy().supports(req(DeliveryType.EXPRESS, 5, 5, 0))); });
        // express overweight
        check("unit/9 express overweight", () -> { expect(!new ExpressPolicy().supports(req(DeliveryType.EXPRESS, 5, 15, 0))); });
        // express minimum surcharge
        check("unit/10 express minimum surcharge", () -> { close(cost(DeliveryType.EXPRESS, 5, 1.2, 4000), 1040); });
        // express distance surcharge
        check("unit/11 express distance surcharge", () -> { close(cost(DeliveryType.EXPRESS, 20, 5, 10000), 2100); });
        // factory standard
        check("unit/12 factory standard", () -> { expect(new DeliveryPolicyFactory().get(DeliveryType.STANDARD) instanceof StandardCourierPolicy); });
        // factory express
        check("unit/13 factory express", () -> { expect(new DeliveryPolicyFactory().get(DeliveryType.EXPRESS) instanceof ExpressPolicy); });
        // factory pickup
        check("unit/14 factory pickup", () -> { expect(new DeliveryPolicyFactory().get(DeliveryType.PICKUP) instanceof PickupPolicy); });
        // service standard
        check("unit/15 service standard", () -> { close(cost(DeliveryType.STANDARD, 12, 4.5, 12000), 600); });
        // service rejects unsupported
        check("unit/16 service rejects unsupported", () -> { error(IllegalArgumentException.class, () -> cost(DeliveryType.STANDARD, 12, 25, 0)); });
        // service pickup
        check("unit/17 service pickup", () -> { close(cost(DeliveryType.PICKUP, 0, 2, 0), 0); });
        // service express
        check("unit/18 service express", () -> { close(cost(DeliveryType.EXPRESS, 5, 1.2, 4000), 1040); });
        // variant A drone boundary
        check("unit/19 variant A drone boundary", () -> { close(cost(DeliveryType.DRONE, 20, 5, 100), 4000); });
        // variant A drone forbidden
        check("unit/20 variant A drone forbidden", () -> { error(IllegalArgumentException.class, () -> cost(DeliveryType.DRONE, 20.01, 5, 0)); error(IllegalArgumentException.class, () -> cost(DeliveryType.DRONE, 20, 5.01, 0)); });
        // variant B forces drone type
        check("unit/21 variant B forces drone type", () -> { DeliveryService s = new DeliveryService(); close(s.addDroneCost(s, req(DeliveryType.STANDARD, 2, 1, 0)), 400); });
        // variant B unsupported
        check("unit/22 variant B unsupported", () -> { DeliveryService s = new DeliveryService(); error(IllegalArgumentException.class, () -> s.addDroneCost(s, req(DeliveryType.PICKUP, 21, 1, 0))); });
        // finite nonnegative request
        check("unit/23 finite nonnegative request", () -> { error(IllegalArgumentException.class, () -> req(DeliveryType.STANDARD, -1, 1, 0)); error(IllegalArgumentException.class, () -> req(DeliveryType.STANDARD, Double.NaN, 1, 0)); });
        // drone factory and zero distance
        check("unit/24 drone factory and zero distance", () -> { expect(new DeliveryPolicyFactory().get(DeliveryType.DRONE) instanceof DronePolicy); close(cost(DeliveryType.DRONE, 0, 0, 0), 0); });
        // service null
        check("unit/25 service null", () -> { error(IllegalArgumentException.class, () -> new DeliveryService().calculate(null)); });
    }
    private static DeliveryRequest parse(String row) {
        String[] a = row.split(";", -1);
        if (a.length != 4) throw new IllegalArgumentException("expected 4 fields");
        for (String f : a) if (!f.equals(f.strip())) throw new IllegalArgumentException("surrounding spaces");
        return req(DeliveryType.valueOf(a[0]), Double.parseDouble(a[1]), Double.parseDouble(a[2]), Double.parseDouble(a[3]));
    }
    private static void data() throws IOException {
        int number = 0;
        for (String row : Files.readAllLines(Path.of("data/sample.csv"))) {
            number++;
            if (row.isBlank() || row.startsWith("#") || row.startsWith("type;")) continue;
            int split = row.lastIndexOf(';');
            String input = row.substring(0, split), expected = row.substring(split+1);
            check("data/" + number, () -> {
                double actual;
                try { actual = new DeliveryService().calculate(parse(input)); }
                catch (IllegalArgumentException e) { expect(expected.equals("SKIP:" + e.getMessage())); return; }
                expect(expected.startsWith("OK:cost="));
                close(actual, Double.parseDouble(expected.substring(8)));
            });
        }
    }
    private static void interactive() {
        System.out.println("type;distanceKm;weightKg;orderAmount | exit");
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.isBlank() || line.equals("exit")) break;
            try { System.out.printf(Locale.ROOT, "cost=%.2f%n", new DeliveryService().calculate(parse(line))); }
            catch (IllegalArgumentException e) { System.out.println("ERROR " + e.getMessage()); }
        }
    }
}
