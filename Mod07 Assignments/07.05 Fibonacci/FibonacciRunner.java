/**
 * This class prompts the user for a number n, writes the nth Fibonacci number,
 * then asks to continue. Uses recursion to repeat (like ReverseUserInput in 07.04).
 *
 * @author Charles Goncharov-Pitts
 * @date March 6, 2026
 */
import java.util.Scanner;

public class FibonacciRunner
{
    Scanner in = new Scanner(System.in);
    FibonacciCalculator calc = new FibonacciCalculator();

    public void run()
    {
        System.out.println("Enter a number less than 30 and");
        System.out.println("I will write the Fibonacci number");
        System.out.println("for that value (no negatives):");

        String numStr = in.next();
        int n = Integer.parseInt(numStr);

        if (n < 0 || n > 30)
        {
            System.out.println("Invalid input. Please enter a number from 0 to 30.");
        }
        else
        {
            System.out.println(calc.fib(n));
        }

        System.out.println("Would you like to continue? (Y or N):");
        String response = in.next();

        if (response.equalsIgnoreCase("Y"))
        {
            run();
        }
        else
        {
            System.out.println("Thank you for playing.");
        }
    }

    public static void main(String[] args)
    {
        FibonacciRunner runner = new FibonacciRunner();
        runner.run();
    }
}


class FibonacciCalculator
{
    FibonacciCalculator()
    {
    }

    public int fib(int n)
    {
        if (n == 0)
        {
            return 0;
        }
        else if (n == 1)
        {
            return 1;
        }
        else
        {
            return fib(n - 1) + fib(n - 2);
        }
    }
}
