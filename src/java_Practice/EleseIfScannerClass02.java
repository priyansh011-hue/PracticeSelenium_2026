package java_Practice;

import java.util.Scanner;

public class EleseIfScannerClass02 {

	//3. Write a program to check whether a number is negative, positive or zero
	
	public static void main(String[]args)
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the 1st number :");
		
		int num = input.nextInt();
		
		if(num>0)
		{
			System.out.println("Num is positive :" +num);
		}
		else if (num<0)
		{
			System.out.println("Num is negative : "+num);
		}
		else
		{
			System.out.println("Num is zero");
		}
	}
	
}

