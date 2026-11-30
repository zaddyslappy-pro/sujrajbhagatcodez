import java.util.HashMap;
import java.util.Map;

class Cashier {
    private int n;
    private int discount;
    private int customerCount;
    private Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.priceMap = new HashMap<>();

        // Map each product ID to its price for O(1) lookup
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double totalBill = 0.0;

        // Calculate subtotal for the current customer
        for (int i = 0; i < product.length; i++) {
            totalBill += priceMap.get(product[i]) * amount[i];
        }

        // Apply discount for every n-th customer
        if (customerCount % n == 0) {
            totalBill = totalBill * ((100.0 - discount) / 100.0);
        }

        return totalBill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */