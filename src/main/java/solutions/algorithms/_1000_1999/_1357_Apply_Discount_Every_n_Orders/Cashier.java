package solutions.algorithms._1000_1999._1357_Apply_Discount_Every_n_Orders;

import java.util.HashMap;
import java.util.Map;

class Cashier {

    private final double discountToMultiply;
    private int customerCounter = 1;
    private final int n;
    private final Map<Integer, Integer> productIdToPrice;

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discountToMultiply = (100 - discount) / 100.0;
        this.productIdToPrice = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            int productId = products[i];
            int productPrice = prices[i];
            productIdToPrice.put(productId, productPrice);
        }
    }

    public double getBill(int[] product, int[] amount) {

        double totalBill = 0;
        for (int i = 0; i < product.length; i++) {
            int price = productIdToPrice.get(product[i]);
            int currAmount = amount[i];
            totalBill += (price * currAmount);
        }

        if(customerCounter == n) {
            customerCounter = 1;
            return totalBill * discountToMultiply;
        } else {
            customerCounter++;
            return totalBill;
        }
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */