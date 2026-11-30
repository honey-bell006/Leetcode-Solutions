class Cashier {
    private final int n;
    private final int discount;
    private final int[] priceMap;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.priceMap = new int[201];
        this.customerCount = 0;

        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        long subtotal = 0;

        for (int j = 0; j < product.length; j++) {
            subtotal += (long) priceMap[product[j]] * amount[j];
        }

        if (customerCount % n == 0) {
            return subtotal * ((100.0 - discount) / 100.0);
        }
        return (double) subtotal;
    }
}
/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */