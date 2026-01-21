package java_Practice;

import java.util.Scanner;

public class GroupSwitchStatements {

	public static void main(String[]args)
	//a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', or 'U',
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the character :");
		char c = input.next().charAt(0);
		
		switch(c) {
		case 'a':
		case 'e':
		case 'i':
		case 'o':
		case 'u':
		case 'A':
		case 'E':
		case 'I':
		case 'O':
		case 'U':
			System.out.println("The charcter is vowel : "+c);
			break;
			default:
				System.out.println("The character is consonant : "+c);
		}
	}
}
