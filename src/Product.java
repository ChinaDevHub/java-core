public class Product {
    public String name;
    public double price;
    public int stock;

    public Product(String name, double price, int stock){
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public void sell(int amount){
        if(stock>= amount){
            stock -= amount;
            System.out.println(amount + " " + name + " sold successfully");
        }else {
            System.out.println("Not enough stock for " + amount + " " + name);
        }
    }

    public void buy(int amount){
        stock+=amount;
        System.out.println(amount + " " + name + " bought successfully");
    }
}
