package Practical2;
import java.util.Scanner;
public class Equal {

	public static void main(String[] args) {
		String s1,s2;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the first string");
		s1=sc.nextLine();
		System.out.println("Enter the second string");
		s2=sc.nextLine();
		if(s1==s2) {
			System.out.println("Both strings are stored in same memory location");
		}
		else {
			System.out.println("Both strings are not store in same memory location");
		}
		if(s1.equals(s2)) {
			System.out.println("Both strings have same content");
		}
		else {
			System.out.println("Both strings don't have same content");
		}
		sc.close();
		

	}

}
