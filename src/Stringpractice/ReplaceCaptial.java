package Stringpractice;
import java.util.Scanner;
public class ReplaceCaptial {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		String s1="jAvADeVeloPer";
		s1=s1.replaceAll("[A-Z]","");
		System.out.println(s1);
	}

}
