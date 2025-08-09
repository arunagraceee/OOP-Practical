package Practical2;

import java.util.Scanner;
public class Stringfunctions {

	public static void main(String[] args) {
		System.out.println("Enter a string");
		Scanner sc= new Scanner(System.in);
		String str=sc.nextLine();
		System.out.println("Enter the index of the string which you want to display");
		int i=sc.nextInt();
		System.out.println("The letter at the index "+i+" is "+str.charAt(i));
		System.out.println("The length of the given string is "+str.length());
		System.out.println("The string in unppercase is "+str.toUpperCase());
		System.out.println("The string in lowercase is "+str.toLowerCase());
		System.out.println("Enter the indexes of the substring you want");
		int i1=sc.nextInt();
		int i2=sc.nextInt();
		if(i1<0||i2>str.length()) {
			System.out.println("String is too short for the substring");
		}
		else {
			System.out.println("Substring from "+i1+" to "+i2+" is "+str.substring(i1, i2));
		}
		System.out.println("Enter the string you want to know if it is present");
		sc.next();
		String contain=sc.nextLine();
		System.out.println("Does it contain the string "+contain+" ? "+str.contains(contain));
		System.out.println("Enter the character you want to replace and the character you want to replace it with");
		char replace=sc.next().charAt(0);
		char replacewith=sc.next().charAt(0);
		System.out.println("Replacing "+replace+" with "+replacewith+" : "+str.replace(replace,replacewith));
		sc.close();
	
		

	}

}
