class Cashier {
    int n;
    double d;
    int cnt;
    int[] products;
    int[] prices;
    HashMap<Integer,Integer> mp;
    public Cashier(int n, int discount, int[] products, int[] prices) { 
        cnt = 0;
        this.n = n;
        d = discount;
        mp = new HashMap<>();
        for(int i=0;i<products.length;i++){
            mp.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double total = 0;
        cnt++;
        for(int i=0;i<product.length;i++){
            total += mp.get(product[i])*amount[i];
        }    
        if(cnt%n==0){
            return total * ((100-d)/100);
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */