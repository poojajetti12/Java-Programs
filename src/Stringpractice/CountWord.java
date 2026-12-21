package Stringpractice;
import java.util.Scanner;
public class CountWord {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string:");
		String s=sc.nextLine();
		String [] words=s.split("\\s+");
		int count=0;
		for(int i=0;i<words.length;i++) {
			if(words[i].equals("I")||
			words[i].equals("am")||
			words[i].equals("a")||
			words[i].equals("java")||
			words[i].equals("developer")){
				   count++; 
			   }
		}
		System.out.println(count);
	}

}
