package Stringpractice;

import java.util.Scanner;

public class countvowels {
 public static void main(String[]args) {
	 Scanner sc=new Scanner(System.in);
	 System.out.println("enter the string");
	 String s=sc.nextLine();
     String vowels="aeiouAEIOU";
    int count=0;
   for(int i=0;i<s.length();i++) {
	 char ch=s.charAt(i);
	 if(vowels.indexOf(ch) != -1) {
		 count++;
	 }
	 
 }
 System.out.println(count);

}
}