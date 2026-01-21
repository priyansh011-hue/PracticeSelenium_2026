package java_Practice;

public class DoWhileLoop01 {
	/*Syntax:
		   do
		   {
		        // body of loop;
		        // Increment (or) Decrement;
		   }  while(Condition) ;*/

	public static void main(String[]args)
	{
		int i = 10;
		
		do
		{
			System.out.println("i is : "+i);
			i++;
		}
		while(i<5);
			
		
	}
}
