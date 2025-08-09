package Practical3;
import java.util.Scanner;
public class CharacerInNewLine {

	public static void main(String[] args) {
		System.out.println("Enter your name");
		Scanner sc=new Scanner(System.in);
		String name=sc.next();
		int n=name.length();
		for(int i=0;i<n;i++) {
			System.out.println(name.charAt(i));
		}
		sc.close();
	}
}
