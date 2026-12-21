package Stringpractice;
import java.util.Scanner;
public class Largestword {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
         String s="java developer";
         int Large=-1;
         String[]arr=s.split(" ");
         for(int i=0;i<arr.length;i++) {
        	 if(arr[i].length()>Large) {
        		s=arr[i];
        	 }
         }
         System.out.println(s);
	}

}
