package java_Practice;

import java.util.Scanner;

public class WhileLoop {
	
	/*Syntax:
		   while(Condition)
		   {
		       // body of loop;
		       // Increment (or) Decrement;
		   } */

	public static void main(String[]args)
	{
		System.out.println("Enter the number limit need to loop :");
		Scanner input = new Scanner(System.in);
		int n = input.nextInt();
		
		
		int i = 0 ;
		
		while(i<=n)
		{
			System.out.println(i);
			i++;
			
		}
		
		
		
		
	}
}
