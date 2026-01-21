package java_Practice;

public class Arrays {

	public static void main(String[] args) {
		
		String[] cars = {"BMW","ALTO","MAZDA","PUNCH"};
		System.out.println(cars.length);
		System.out.println(cars[3]);
		
		
		try
		{
			System.out.println(cars[9]);	
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Error: Tried to access Invalid Index!");
			
		}
		
		//Changing an Array Element
		cars[0] = "opel";
		System.out.println("The change Array is :" +cars[0]);
	}

}
