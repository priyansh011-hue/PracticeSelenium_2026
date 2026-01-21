package java_Practice;

public class MultiDimensionalArray {
	
	public static void main(String[]args)
	{
		
		int[][] i = {{1,2,3,4},{5,6,7,8}};
		
		i [0][3] = 9;
		System.out.println("The change Index value is : " +i[0][3]);
		
		System.out.println(i[1][3]);
	}

}
