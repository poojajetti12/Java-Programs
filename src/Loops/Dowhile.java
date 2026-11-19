package Loops;
import java.util.Scanner;
public class Dowhile {
	
	//sum of digits	
		public static void main(String[] args) {
//			int i =1,sum=0;
//			do {
//				sum=sum+i;
//				i++;
//			}while(i<=10);
//			System.out.println(sum+" ");

			
			
	//Factorial numbers
//			Scanner sc=new Scanner(System.in);
//			System.out.println("Enter the number:");
//			int n = sc.nextInt();
//			int i=1,fact=1;
//			do {
//				fact=fact*i;
//				i++;
//			}while(i<=n);
//			System.out.println(fact);
			
	//Prime number
//			Scanner sc = new Scanner(System.in);
//			System.out.println("enter the number:");
//			int n = sc.nextInt();
//			int count = 0;
//			int i =1;
//			do {
//				if(n%i==0) {
//				count++;
//			}
//				i++;
//			}while(i <= n) ;
//				if(count==2) {
//				System.out.println("it is  a prime ");
//			}
//			else {
//				System.out.println("it is not a prime ");
//			}
			
	//palindrome number
			Scanner sc = new Scanner(System.in);
			System.out.println("enter a number:");
			int n = sc.nextInt();
			int rev = 0; 
			int temp = n;
			do {
				int rem = temp%10;
				rev = rev*10+rem;
				temp = temp/10;
				
			}while(temp>0);
			if(rev == n) {
				System.out.println("it is a palindrome");
			}else {
				System.out.println("it is not a palinadrome");
			}
	}
	}

