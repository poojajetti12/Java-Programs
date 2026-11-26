package FunctionRecursion;

public class Palindrome {
	public static int reverse(int n,int rev) {
		if(n==0) {
			return rev;
		}
		int rem=n%10;
		rev=rev*10+rem;
		return reverse(n/10,rev);
	}
	public static void main(String[] args) {
		int n=12121;
		int result=reverse(n,0);
		if(n==result) {
			System.out.println("it is a palindrome");
		}else {
			System.out.println("it is not a palindrome");
		}

	}

}
