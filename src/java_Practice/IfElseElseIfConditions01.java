package java_Practice;

import java.util.Scanner;

//1. Write a program to find maximum between two numbers

public class IfElseElseIfConditions01 {
	
	public static void main(String[]args)
	{
		//Use scanner class
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the Number 1: ");
		
		int num1 = input.nextInt();
		
		System.out.println("Enter the Number 2 : ");
		int num2 = input.nextInt();
		
		
		//Statement Used
		if(num1>num2)
		{
			System.out.println("Maximum Number is Num1 : "+num1);
		}
		else if(num1<num2)
		{
			System.out.println("Maximum Number is Num2 : " +num2);
			
		}
		else
		{
			System.out.println("Both numbers are equal");
			
		}
	}

}
