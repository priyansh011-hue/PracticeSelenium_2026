package java_Practice;

import java.util.Scanner;

public class SwitchStatements {
	/*This is a Java program that demonstrates the use of the switch statement. The program prompts the user to choose an operation to perform (addition, subtraction, multiplication, or division), and then prompts the user to enter two numbers. The program then performs the selected operation on the two numbers and prints the result. Here's how the program works:

	The program starts by printing out the available options (addition, subtraction, multiplication, or division) to the console.
	The program prompts the user to enter their choice by printing out "Enter Your Choice : ".
	The user's choice is read in using the Scanner class and stored in the variable ch.
	The program prompts the user to enter two numbers by printing out "Enter 2 Nos : ".
	The user's two numbers are read in using the Scanner class and stored in the variables a and b.
	The program uses a switch statement to perform the operation selected by the user. If the user entered 1, the program performs addition; if the user entered 2, the program performs subtraction; if the user entered 3, the program performs multiplication; and if the user entered 4, the program performs division. If the user enters any other value, the program prints "Invalid Selection".
	The result of the operation is stored in the variable c.
	The result of the operation is printed out to the console using System.out.println(). */
	
	public static void main(String[]args)
	{
	
		System.out.println("1. addition");
		System.out.println("2. Substraction");
		System.out.println("3. Mulitplication");
		System.out.println("4. division");
		System.out.println("5. Enter your choioce");
		
		
		Scanner input = new Scanner(System.in);
		int ch = input.nextInt();
		
		System.out.println("Enter 2 No's :");
		int a = input.nextInt();
		int b = input.nextInt();
		
		//declare of int type c
		int c ;
		
		switch(ch)
		{
		case 1:
			c = a+b;
			System.out.println("Addition is : "+c);
			break;
		case 2:
			c = a-b;
			System.out.println("Subtraction is : "+c);
			break;
		case 3:
			c = a*b;
			System.out.println("Multipliaction is : "+c);
			break;
		case 4:
			c = a/b;
			System.out.println("Division is : " +c);
			break;
		default:
			System.out.println("Invalid selection");
			break;
				
		}
		
	}

}
