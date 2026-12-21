package Stringpractice;
public class Palindrome {
    public static void reverseString(String s) {
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            rev = rev + s.charAt(i);
        }
        System.out.println("Reverse String: " + rev);
        if (s.equalsIgnoreCase(rev)) {
            System.out.println("Palindrome");
        } 
        else {
            System.out.println("Not Palindrome");
        }
    }
    public static void main(String[] args) {
        String palindromeString = "madam";
        reverseString(palindromeString);
    }
}
