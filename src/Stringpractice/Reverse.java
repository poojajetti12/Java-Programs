package Stringpractice;

public class Reverse {
	public static void reverseString(String s) {
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
		}
		System.out.println(rev);
	}
	
	public static void main(String[]args) {
		String s1="java";
		reverseString(s1);
	}

}
