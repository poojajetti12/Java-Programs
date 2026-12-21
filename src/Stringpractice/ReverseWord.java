package Stringpractice;
import java.util.Scanner;
public class ReverseWord {
	public static void reverseString(String s) {
		Scanner sc = new Scanner(System.in);
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);	
			}
		System.out.println(rev);
		}
		
	
public static void main(String[]args) {
	String s1="I love java";
	reverseString(s1);
	
}

}