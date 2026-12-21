package Stringpractice;
import java.util.Scanner;
public class SuStringFrequency {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s="we work to live and live to be happy live";
		String s1="live";
		String [] words=s.split(" ");
		int count=0;
		for(int i=0;i<words.length;i++) {
			if(words[i].equals(s1)) {
				count++;
				
			}
			
		}
		System.out.println(count);
	}

}
