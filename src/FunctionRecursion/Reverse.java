package FunctionRecursion;

public class Reverse {
	public static int reverse(int n,int rev) {
		if(n==0) {
			return rev;
		}
	   rev=(rev*10)+(n%10);
	   return reverse(n/10,rev);
	}
	public static void main(String[] args) {
		int n=1234;
		int result=reverse(n,0);
		System.out.println("reverse is:"+result);
	}

}
