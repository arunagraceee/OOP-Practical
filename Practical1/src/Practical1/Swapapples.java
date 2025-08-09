package Practical1;

public class Swapapples {
	public static void main(String[] args) {
		int tom=3,jerry=5;
		System.out.println("Before swapping, Tom has "+tom+" apples\nJerry has "+jerry+" apples");
         int temp;
         temp=tom;
         tom=jerry;
         jerry=temp;
         System.out.println("After swapping, Tom has "+tom+" apples\nJerry has "+jerry+" apples");
	}
}
