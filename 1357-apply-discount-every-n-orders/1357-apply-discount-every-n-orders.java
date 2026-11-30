class Cashier 
{
    public final int n, discount;
    public final Map<Integer, Integer> price = new HashMap<>();
    public int customers = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) 
    {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++)
        {
            price.put(products[i], prices[i]);
        } 
    }

    public double getBill(int[] product, int[] amount) 
    {
        customers++;
        long bill = 0;  
        for (int j = 0; j < product.length; j++)
        {
            bill += price.get(product[j]) * amount[j];
        }

        if (customers % n == 0)
        {
            return bill * (100 - discount) / 100.0;
        }
         
        return bill;
    }
}