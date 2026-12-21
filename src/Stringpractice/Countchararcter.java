package Stringpractice;

public class Countchararcter {
	
	public static void main(String[] args) {
		java.util.Scanner sc=new java.util.Scanner(System.in);
		System.out.println("enter the String:");
		String s=sc.nextLine();
		int count=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='E'||s.charAt(i)=='e') {
			count++;	
		}
		
	}
		System.out.println(count);
	
	}
}