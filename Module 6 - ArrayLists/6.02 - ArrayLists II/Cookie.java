/**
 * Write a description of class Cookie here.
 *
 * @author APCS Team
 * @version2025
 */
public class Cookie
{
    //instance variables
    private String name;
    private double price;
    private int quantity;
    private double total;

    //constructor with all instance variables initialized
    public Cookie(String name, double price, int quantity)
    {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.total = 0;
    }

    //getter methods
    public String getName() 
    {
        return this.name;
    }

    public double getPrice() 
    {
        return this.price;
    }

    public int getQuantity()
    {
        return this.quantity;
    }

    //setter methods
    public void setName(String name) 
    {
        this.name = name;
    }

    public void setPrice(double price) 
    {
        this.price = price;
    }

    public void setQuantity(int quantity)
    {
        this.quantity = quantity;
    }

    //methods to calculate and get the total
    public void calcTotal()
    {
        total = price * quantity;
    }

    public double getTotal() 
    {

        return total;
    }

    //overrides the toString() method for output
    public String toString() 
    {

        return String.format("%-25s %-12.2f %-10d", getName(), getPrice(), getQuantity());  
    }    
}
