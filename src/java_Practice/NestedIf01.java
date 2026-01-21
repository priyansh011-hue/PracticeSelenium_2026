package java_Practice;

import java.util.Scanner;

public class NestedIf01 {

	public static void main(String[]args)
	{
		 /*
        Nested if Statement
        A company insures its drivers in the following cases:
            a.	If the driver is married.
            b.	If the driver is unmarried, male & above 30 years of age.
            c.	If the driver is unmarried, female & above 25 years of age.
    */
		
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the Martial Status M/U: ");
		char marital = input.next().charAt(0);
		
        
		if(marital == 'u' || marital == 'U')
		{
			System.out.println("Enter the Gender M/F :" );
			char gender = input.next().charAt(0);
			System.out.println("Enter the Age: ");
			
			
		}
		
	}
}
