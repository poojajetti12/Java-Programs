package Stringpractice;
import java.util.Scanner;
public class RemovingVowels {
	public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
      String s="ja123vaDEveloper";
      s=s.replaceAll("[aeiouAEIOU]","");
      System.out.println(s);
	}

}
