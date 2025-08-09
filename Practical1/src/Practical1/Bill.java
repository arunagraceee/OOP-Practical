package Practical1;
import java.util.Scanner;
public class Bill {

	public static void main(String[] args) {
	 float bill,gst,maint,total;
	 double finalamt;
	 String discount;
	 System.out.println("Enter the bill amount, GST and maintenance charges");
	 Scanner sc= new Scanner(System.in);
	 bill=sc.nextFloat();
	 gst=sc.nextFloat();
	 maint=sc.nextFloat();
	 total=bill+gst+maint;
	 if(total>1000) {
		 discount="10%";
		 finalamt=total-(0.1*total);
	 }
	 else {
		 discount="5%";
		 finalamt=total-(0.05*total);
	 }
	 System.out.println("Bill: "+bill+ " \nGST: "+gst+" \nMaintenance charges: "+maint+" \nTotal amount: "+total+" \nDiscount: "+discount+" \nFinal amount: "+finalamt);
sc.close();
	}

}
