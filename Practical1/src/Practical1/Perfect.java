package Practical1;
import java.util.Scanner;
public class Perfect {

	public static void main(String[] args) {
		int n,i,sum=0;
		System.out.println("Enter a number");
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		for(i=1;i<n;i++) {
			if(n%i==0) {
				sum+=i;
			}
		}
			if(sum==n) {
				System.out.println("It is a perfect number");
			}
			else {
				System.out.println("It is not a perfect number");
			}
			sc.close();
		}

	}


