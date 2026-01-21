package java_Practice;

import java.util.Scanner;

public class ElseifScannerClass {
	
	//2. Write a program to find maximum between three numbers
	
	public static void main(String[]args)
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the 1st number :");
		
		int num1 = input.nextInt();
		
		System.out.println("Enter the 2nd number :");
		int num2 = input.nextInt();
		
		System.out.println("Enter the 3rd number :");
		int num3 = input.nextInt();
		
		
		if(num1>num2 && num1>num3)
		{
			System.out.println("Maximum number is num1 :");
		}
		else if(num2>num1 && num2>num3)
		{
			System.out.println("Maximum number is num2 :");
		}
		else
		{
			System.out.println("Mximum number is num3 :");
		}
		
		
		
		
	}

}
