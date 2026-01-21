package java_Practice;

import java.util.Scanner;

public class DoWhileLoop02 {

	public static void main(String[] args) {
		
		System.out.println("Enter the Limit :");
		Scanner input = new Scanner(System.in);
		int n = input.nextInt();
		
		int i = 2;
		
		do
		{
			System.out.println(i);
			i=i+2;
		}
		while(i<=n);
		
		
	}

}
