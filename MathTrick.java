/**
 * 
 * @author Charles Goncharov-Pitts, Date: 11/11/2025
 * @version2025
 * 
 * This Math trick and many more can be found at: http://www.pleacher.com/handley/puzzles/mtricks.html
 * This program performs a math magic trick that displays a message according to the numbers generated.
 */
public class MathTrick {
	
	/**
	 * 
	 ******  DO NOT USE ARRAYS AT ALL,  AND DO NOT CONVERT NUMBERS TO STRING UNTIL STEP 7 ******
	 *
	 */
	
	// Step 1) Create a random 3-digit (100-999) number where the first and last digits differ by more than one
	public static int getRandomNum() 
	{	
		int num = 0;
		int firstDigit = 0;
		int lastDigit = 0;
		int difference = 0;
		
		
		while(difference <= 1)
		{
			
			num = (int)(Math.random() * 900) + 100;
			
			
			firstDigit = num / 100;
			
			
			lastDigit = num % 10;
			
			
			difference = Math.abs(firstDigit - lastDigit);
		}
		
		return num;
	}

	// Steps 2 & 4) Reverse the digits of a number
	public static int reverseDigits (int num) 
	{
		int reversed = 0;
		
		
		while(num > 0)
		{
			
			int lastDigit = num % 10;
			
			
			reversed = reversed * 10 + lastDigit;
			
			
			num = num / 10;
		}
		
		return reversed;
	}
	
	// Step 7) Replace characters in a String according to the chart.
	public static String replaceLtr(String str)
	{
		String result = "";
		
		
		for(int i = 0; i < str.length(); i++)
		{
			
			String digit = str.substring(i, i + 1);
			
			
			if(digit.equals("0"))
			{
				result += "Y";
			}
			else if(digit.equals("1"))
			{
				result += "M";
			}
			else if(digit.equals("2"))
			{
				result += "P";
			}
			else if(digit.equals("3"))
			{
				result += "L";
			}
			else if(digit.equals("4"))
			{
				result += "R";
			}
			else if(digit.equals("5"))
			{
				result += "O";
			}
			else if(digit.equals("6"))
			{
				result += "F";
			}
			else if(digit.equals("7"))
			{
				result += "A";
			}
			else if(digit.equals("8"))
			{
				result += "T";
			}
			else if(digit.equals("9"))
			{
				result += "B";
			}
		}
		
		return result;
	}
	
	// Step 8) Reverse the letters in a String
	public static String reverseString(String str) 
	{
		String reversed = "";
		
		
		for(int i = 0; i < str.length(); i++)
		{
			
			String letter = str.substring(i, i + 1);
			
			
			reversed = letter + reversed;
		}
		
		return reversed;
	}
		
	public static void main(String[] args) 
	{
		// 1. Generate a random 3-digit number so that the first and third digits differ by more than one.
		int num1 = getRandomNum();
		System.out.println("1. The starting number: " + num1);
		
		// 2. Reverse the digits to form a second number.
		int num2 = reverseDigits(num1);
		System.out.println("2. The reversed number: " + num2);
		
		// 3. Subtract the smaller number from the larger one.
		int num3;
		
		if(num1 > num2)
		{
			num3 = num1 - num2;
		}
		else
		{
			num3 = num2 - num1;
		}
		System.out.println("3. The difference is: " + num3);
		
		// 4. In the result you got in step 3, reverse the digits. Add it to that number.
		int num4 = reverseDigits(num3);
		int num5 = num3 + num4;
		System.out.println("4. The reversed number added to the difference: " + num5);
		
		// 5. Multiply by one million.
		
		int num6 = num5 * 1000000;
		System.out.println("5. Number x one million: " + num6);
		
		// 6. Subtract 733,361,573.
		int num7 = num6 - 733361573;
		System.out.println("6. Number subtracted and converted to String: " + num7);
		
		// 7. Convert the number to a string to replace the numbers with letters.
		String numString = String.valueOf(num7);
		String replacedString = replaceLtr(numString);
		System.out.println("7. Replaced string: " + replacedString);
		
		// 8. Reverse the letters in the string to read your message backward.
		String finalMessage = reverseString(replacedString);
		System.out.println("8. Reversed string: " + finalMessage);
		
	} // end main
} // end class

