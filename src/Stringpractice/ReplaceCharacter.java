package Stringpractice;
import java.util.Scanner; 
public class ReplaceCharacter {
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the String:");
		String s=sc.nextLine();
		String s1="java development";
			System.out.println(s1.replace('e', 'a'));
		}
	}
