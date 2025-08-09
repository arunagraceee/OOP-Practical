package Practical3;
import java.util.Scanner;
public class Vowels {

	public static void main(String[] args) {
		System.out.println("Enter a string");
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		String vowels="aeiouAEIOU";
		int count=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(vowels.indexOf(ch)!=-1) {
				count++;
			}
		}
System.out.println("Number of vowels: "+count);
sc.close();
	}

}
