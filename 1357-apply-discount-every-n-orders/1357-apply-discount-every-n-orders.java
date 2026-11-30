class Cashier {
    int n;
    int discount;
    int[] products;
    int[] prices;
    int count = 1;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
    }
    
    public double getBill(int[] product, int[] amount) {
        double total=0;
        for(int i=0;i<product.length;i++){
            for(int j=0;j<products.length;j++){
                if(product[i]==products[j]){
                    total+=amount[i]*prices[j];
                    break;
                }
            }
        }
        if(count%n==0){
            total*=(100-discount)/100.0;
        }
         count++;
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */