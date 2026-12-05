package javaMultiThreading;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 * Problem 6: Async Order Processing using CompletableFuture
 *
 * When an order is placed, the system must:
 *  1. Fetch the customer details and the product price at the same time.
 *     Each lookup is slow (about 300 ms) and runs asynchronously.
 *  2. Combine both results to get the subtotal; premium customers get 10% off.
 *  3. Add 18% GST to the subtotal.
 *  4. If any step fails (unknown customer or product), print the error and
 *     use 0 as the bill instead of crashing.
 * Process three orders, one of them with an unknown product, and print each
 * final bill. Because the lookups run in parallel, the total time should be
 * close to 300 ms per order, not 600 ms.
 */
public class OrderPipelineCompletableFuture {

    // Simple customer data holder
    static class Customer {
        private final String customerName;
        private final boolean isPremiumMember;

        Customer(String customerName, boolean isPremiumMember) {
            this.customerName = customerName;
            this.isPremiumMember = isPremiumMember;
        }
    }

    private static final Map<String, Customer> customerDatabase = new HashMap<>();
    private static final Map<String, Double> productPriceDatabase = new HashMap<>();

    // Fill the fake databases
    static {
        customerDatabase.put("C1", new Customer("Ravi", true));
        customerDatabase.put("C2", new Customer("Meena", false));
        productPriceDatabase.put("P1", 1000.0);
        productPriceDatabase.put("P2", 2500.0);
    }

    // Simulates a slow network or database call
    private static void simulateDelay() {
        try {
            Thread.sleep(300);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    // Looks up a customer asynchronously
    private static CompletableFuture<Customer> fetchCustomer(String customerId, ExecutorService lookupPool) {
        return CompletableFuture.supplyAsync(() -> {
            simulateDelay();
            Customer foundCustomer = customerDatabase.get(customerId);
            if (foundCustomer == null) {
                throw new IllegalArgumentException("Unknown customer " + customerId);
            }
            return foundCustomer;
        }, lookupPool);
    }

    // Looks up a product price asynchronously
    private static CompletableFuture<Double> fetchProductPrice(String productId, ExecutorService lookupPool) {
        return CompletableFuture.supplyAsync(() -> {
            simulateDelay();
            Double productPrice = productPriceDatabase.get(productId);
            if (productPrice == null) {
                throw new IllegalArgumentException("Unknown product " + productId);
            }
            return productPrice;
        }, lookupPool);
    }

    // Builds the full pipeline for one order
    private static CompletableFuture<Double> processOrder(String orderId, String customerId,
                                                          String productId, ExecutorService lookupPool) {
        return fetchCustomer(customerId, lookupPool)
                // Both lookups run in parallel; combine once both are done
                .thenCombine(fetchProductPrice(productId, lookupPool),
                        (customer, productPrice) -> customer.isPremiumMember ? productPrice * 0.90 : productPrice)
                // Add 18% GST
                .thenApply(subtotal -> subtotal * 1.18)
                // Handle any failure from the steps above
                .exceptionally(failure -> {
                    Throwable rootCause = (failure.getCause() != null) ? failure.getCause() : failure;
                    System.out.println("Order " + orderId + " failed: " + rootCause.getMessage());
                    return 0.0;
                });
    }

    public static void main(String[] args) {
        ExecutorService lookupPool = Executors.newFixedThreadPool(6);
        long startTime = System.currentTimeMillis();

        // Start all three orders at once
        CompletableFuture<Double> firstOrderBill = processOrder("O1", "C1", "P1", lookupPool);
        CompletableFuture<Double> secondOrderBill = processOrder("O2", "C2", "P2", lookupPool);
        CompletableFuture<Double> thirdOrderBill = processOrder("O3", "C1", "P99", lookupPool);

        // join() waits for each result
        System.out.printf("Order O1 bill: %.2f%n", firstOrderBill.join());
        System.out.printf("Order O2 bill: %.2f%n", secondOrderBill.join());
        System.out.printf("Order O3 bill: %.2f%n", thirdOrderBill.join());

        System.out.println("Total time: " + (System.currentTimeMillis() - startTime) + " ms");
        lookupPool.shutdown();
    }
}
