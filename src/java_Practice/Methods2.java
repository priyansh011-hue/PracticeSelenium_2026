package java_Practice;

public class Methods2 {

	public static void sub(int x , int y)
	{
		System.out.println("The subtraction of these interger value is : "+ (x - y));
	}
	
	//mul() - This is a return method without arguments that multiplies two integer values and returns the result.
	public static int mul()
	{
		int a = 10;
		int b = 5;
		return a*b;
	}
	
	//Multiplication With argument
	public static int myNum(int a , int b)
	{
		return a*b;
	}
	
	//div(int x, int y) - This is a return method with arguments that divides the first integer value by the second integer 
	// value and returns the result as a float.
	
	static int div(int x, int y)
	{
		return x/y;
	}
	
	//Factorial
	static int factorial(int n)
	{
		if(n==1)
		{
			return 1;
		}
		else
		{
			return(n*factorial(n-1));
		}
	}
	
	
	public static void main(String[]args)
	{
		sub(10, 20);
		System.out.println("Multiplication is : " +mul());
		System.out.println("Multiplication with arguments is: " + myNum(2,3));
		System.out.println("dividon with arguments is :" +div(6,3));
		System.out.println("Fcatorial value is : " +factorial(5));
		
		
		
		
		
	}
}
