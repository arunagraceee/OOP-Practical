package Practical3;
import java.util.Scanner;
public class Palindrome {

	public static void main(String[] args) {
		System.out.println("Enter a string");
		Scanner sc=new Scanner(System.in);
	    String input=sc.next();
		StringBuilder sb= new StringBuilder(input);
		StringBuilder ss= new StringBuilder(input);
		sb.reverse();
		int x;
		x=ss.compareTo(sb);
		if(x==0) {
			System.out.println("The string is a palindrome");
		}
		else {
			System.out.println("The string is not a palindrome");
		}
		sc.close();

	}

}
