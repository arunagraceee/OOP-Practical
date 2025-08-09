package Practical1;
import java.util.Scanner;
public class Squareroot {

	public static void main(String[] args) {
		int i,n;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter n value");
		n=sc.nextInt();
		for(i=1;i<=n;i++) {
			double root=Math.sqrt(i);
			System.out.println("The square root of "+i+ " is "+root);
			sc.close();
		}	
	}
}
