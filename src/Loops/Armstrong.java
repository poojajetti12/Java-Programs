package Loops;
import java.util.Scanner;
public class Armstrong {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("enter the number:");
			int num = sc.nextInt();
			int sum = 0;
			int rem=0;
			int count = 0;
			int original=num;
			while(original>0) {
				count++;
				original=original/10;
				
			}
			original=num;
			while(original>0) {
				rem = original%10;
				int power=1;
				
			for(int i=1;i<=count;i++) {
				power=power*rem;
			}
			sum=sum+power;
			original=original/10;
			}
			if(num==sum) 
			{
				System.out.println("It is armstrong");
			}
			else 
			{
				System.out.println("It is not a armstrong");
			}
		}
	}
