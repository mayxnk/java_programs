class Product
{
    private int product_id;
    private String name;
    private float price;

    Product(int pid,String name,float price)
    {
        product_id = pid;
        this.name = name;
        this.price = price;
    }
    void show()
    {
        System.out.println("Product name - "+name);
        System.out.println("Product Id - "+product_id);
        System.out.println("Price - "+price);
    }
}
public class class_product 
{
    public static void main(String[] args) 
    {
        Product p1 = new Product(1002, "IPhone", 110000);
        p1.show();
    }
    
}
