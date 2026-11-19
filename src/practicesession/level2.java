package practicesession;
import java.util.Scanner;
public class level2 {

	public static void main(String[] args) {
//	Scanner sc = new Scanner(System.in);
//	System.out.println("enter you 12th marks:");
//	int A = sc.nextInt();
//	System.out.println("enter the entrance exam marks:");
//	int B = sc.nextInt();
//	if(A>=60) 
//	{
//		if(B<=1000) {
//			System.out.println("You get admission:");
//		}
//	else {
//		System.out.println("you are rejected:");
//		
//	
//	}
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Food delivery:");
		int order = sc.nextInt();
		System.out.println("enter the amount");
		if(order>=500) {
			System.out.println("free delivery is available");
			}else {
				System.out.println("free delivery is not available");
			}
				

}
}
	