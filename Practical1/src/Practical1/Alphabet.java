package Practical1;
import java.util.Scanner;
public class Alphabet {

	public static void main(String[] args) {
		char ch;
		System.out.println("Enter a character");
		Scanner sc= new Scanner(System.in);
		ch=sc.next().charAt(0);
		if((ch>='a'&&ch<='z')||(ch>='A'&&ch<='Z')) {
			System.out.println("It is an alphabet");
		}
		else {
			System.out.println("It is not an alphabet");
		}
sc.close();
	}

}
