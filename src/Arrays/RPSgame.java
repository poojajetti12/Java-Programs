package Arrays;
import java.util.Scanner;
public class RPSgame {

	public static void main(String[] args) {
		String arr[]= {"r","p","s"};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the user choice 0 to 2:");
		int us=sc.nextInt();
		if(us<0||us>3) {
        System.out.println("Invaild choice please enter the invaild choice");
        return;
	}
		String uc=arr[us];
	System.out.println("user choice:"+uc);
		
	}
}
