package Stringpractice;
import java.util.Scanner;
public class RemoveSmallLetter {
	public static void main(String[]args) {
		String s="jAvADeVeloPer";
		s=s.replaceAll("[a-z]","");
		System.out.println(s);
	}

}
