package ControlFlow;
import java.util.Scanner;
public class ifelseifladderexample {

		public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		System.out.println("Enter the number(1-7):");
		int day = Sc.nextInt();
		if (day == 1){
			System.out.println("Monday");
			
		}
		else if(day == 2) {
			System.out.println("Tuesday");
		}
	    else if(day==2) {
	        System.out.println("Wednesday");
	     }
	     else if(day==2) {
		        System.out.println("Thursday");
		     }else if(day==2){
		 	    System.out.println("Friday");
		     }
		     else {
		    	 System.out.println("Saturday");
	}

	}
}