/**
 * Charles Goncharov-Pitts
 * 08/17/2025
 * 01.04 Integers and Variables Project
 * This program demonstrates integer variables, arithmetic operations,
 * and concatenation for user-friendly output.
 */
public class CalculationsV4
{
    public static void main(String[] args)
    {
        // Declare integer variables
        int iNum1 = 25;
        int iNum2 = 9;
        int iNum3 = 43;
        int iNum4 = 3;
        int iNum5 = 10;
        int iNum6 = 5;
        int iNum7 = 12;

        // Addition
        System.out.println("Addition");
        System.out.println(iNum1 + " + " + iNum2 + " = " + (iNum1 + iNum2));
        System.out.println(iNum3 + " + " + iNum4 + " = " + (iNum3 + iNum4));
        System.out.println();

        // Subtraction
        System.out.println("Subtraction");
        System.out.println(iNum1 + " - " + iNum2 + " = " + (iNum1 - iNum2));
        System.out.println(iNum3 + " - " + iNum4 + " = " + (iNum3 - iNum4));
        System.out.println();

        // Multiplication
        System.out.println("Multiplication");
        System.out.println(iNum2 + " * " + iNum5 + " = " + (iNum2 * iNum5));
        System.out.println(iNum6 + " * " + iNum7 + " = " + (iNum6 * iNum7));
        System.out.println();

        // Division
        System.out.println("Division");
        System.out.println(iNum1 + " / " + iNum2 + " = " + (iNum1 / iNum2));
        System.out.println(iNum7 + " / " + iNum6 + " = " + (iNum7 / iNum6));
        System.out.println();

        // Modulus
        System.out.println("Modulus");
        System.out.println(iNum1 + " % " + iNum2 + " = " + (iNum1 % iNum2));
        System.out.println(iNum7 + " % " + iNum6 + " = " + (iNum7 % iNum6));
        System.out.println();

        // Extra expressions
        System.out.println("Extra Expressions");
        // Expression 1: Mix of + and *
        System.out.println(iNum1 + " + " + iNum2 + " * " + iNum6 + " = " + (iNum1 + iNum2 * iNum6));

        // Expression 2: Mix of - and %
        System.out.println(iNum7 + " - " + iNum5 + " % " + iNum4 + " = " + (iNum7 - iNum5 % iNum4));

        // Expression 3: Mix of * and /
        System.out.println(iNum3 + " * " + iNum6 + " / " + iNum2 + " = " + (iNum3 * iNum6 / iNum2));
    }
}
