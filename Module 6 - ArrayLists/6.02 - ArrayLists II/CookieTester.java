/**
 * Write a description of class CookieTester here.
 *
 * @author APCS Team
 * @version2025
 */
import java.io.IOException;
import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;

public class CookieTester
{
    public static void main(String [] args) throws IOException
    {
        //read data from text file & put in an array
        File fileName = new File("CookieData.txt");
        Scanner inFile = new Scanner(fileName);
        Scanner inData = new Scanner(System.in);

        //initialize arrays based on lines in the text file
        String [] name = new String[10];
        double [] price = new double[10];
        int [] quantity = new int[10];

        //read and assign data from text file to the arrays
        inFile = new Scanner(fileName);
        int index = 0;
        while(inFile.hasNext() )
        {
            name[index] = inFile.next();
            price[index] = inFile.nextDouble();
            quantity[index] = inFile.nextInt();
            index++;
        }
        inFile.close();

        //creates an ArrayList       
        ArrayList<Cookie> order = new ArrayList<Cookie>();

        //Add objects to the ArrayList using the data in the arrays simultaneously
        for (index = 0; index < name.length; index++) 
        {
            order.add(new Cookie(name[index], price[index], quantity[index]));
        }

        //outupt the results     
        System.out.printf("%s %23s %13s %10s %n", "Name", "Price", "Quantity", "Total");
        System.out.println("=========================================================");

        for(Cookie o: order) 
        {
            o.calcTotal();
            System.out.println(o + " " + o.getTotal());
        }

    }
}
