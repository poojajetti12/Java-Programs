package Stringpractice;
import java.util.Scanner;
public class RemovingDigits {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s="ja123vaDEveloper";
		s=s.replaceAll("[0-7]","");
		System.out.println(s);
	}

}
