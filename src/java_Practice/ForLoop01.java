package java_Practice;

public class ForLoop01 {

	public static void main(String[] args) {
		/*Syntax: - for(initialisation;condition;incr/decre)
					{
						code to be executed
					}*/
		
		for(int i=1 ; i<=10 ; i++)
		{
			if(i==5)
				break;
			System.out.println(i);
		}
		System.out.println("if condition meets loop will exited.");
	}

}
