package java_Practice;

public class NestedIf02 {

	public static void main(String[]args)
	{
		int age = 20;
		boolean isCitizen = true;
		
		
		if(age>=20)
		{
			System.out.println("User is enough to vote");
			
			if(isCitizen)
			{
			System.out.println("User is Indian Citizen they can also vote");
			}
			else
			{
			System.out.println("User is not Indian citizen not eligible to vote");
			}
		}
			
		else
			{
			System.out.println("User not enough to vote");
			}
		}
	}
