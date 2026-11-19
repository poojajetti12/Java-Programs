package Loops;
import java.util.Scanner;
public class WhileLoop {

			public static void main(String[] args) {
//				int i = 1;
//				 while(i<=10) {
//					 System.out.println(i);
//					 i++;
//				 }

				//mutlilpication of tables
//				int i = 1;
//				int num = 10;
//				while(i<=10) {
//					System.out.println(num*i);
//					i++;
//				}
//				
//		         int i = 1;
//		         int num = 2;
//		         while(i<=10) {
//		        	 System.out.println(num+" * " +i+ " = "+num*i);
//		        	 i++;
//		         }
				
//			even and odd	
//				int num = 1;
//				while(num<=10) {
//					if(num%2==0) {
//					System.out.println(num+" ");
//					}	
//					num++;
//					
//				}
//				 num = 1;
//				whil+e(num<=10) {
//					if(num%2!=0) {
//						System.out.println(num+" ");
//					}
//					num++;
//				}
				
				
		//Sum of natural numbers
//				Scanner sc = new Scanner(System.in);
//				System.out.println("enter the number:");
//				int num = sc.nextInt();
//				int i = 0;
//				int sum =0;
//				while(i<=num) {
//					sum=sum+i;
//					i++;
//				}
//					System.out.println("sum is:"+sum);
//					
		//Factorial numbers
//				int fact = 1;
//				int n = 5;
//				int i = 1;
//				while(i<=n) {
//				fact = fact*i;
//				i++;
//				}
//				System.out.println(fact);
				
				
		//Reverse number
//				int rev = 0;
//				int num = 12;
//				while(num>0)
//				{
//				int rem=num%10;
//					rev=rev*10+rem;
//					num=num/10;
//				}
//				System.out.println(rev);
				
		//Palindrome number
//				Scanner sc = new Scanner(System.in);
//				System.out.println("enter the number:");
//				int n = sc.nextInt();
//				int rev = 0;
//				int temp = n;
//				while(temp>0){
//					int rem=temp%10;
//					rev=rev*10+rem;
//					temp=temp/10;
//				}
//				if(rev==n) {
//				System.out.println("it is a palindrome");
//				}else {
//					System.out.println("it is not a palindrome");
//				}
			//prime numbers
				Scanner sc = new Scanner(System.in);
				System.out.println("enter the number:");
				int n = sc.nextInt();
				int count = 0;
				int i = 1;
				while(i<=n) {
					if(n%i==0) {
						count++;
					}
					i++;
				}if(count==2) {
					System.out.println("it is a prime");
				}
				else
				{
					System.out.println("it is not a prime");
				}
				
		}
	}

