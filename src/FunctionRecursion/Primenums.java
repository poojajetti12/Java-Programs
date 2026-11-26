package FunctionRecursion;

public class Primenums {
	public static boolean prime(int n,int i) {
		if(n<=1) {
			return false;	
		}
		if(n==i) {
			return true;
		}
		if(n%i==0) {
			return false;
		}
		return prime(n,i+1);
	}

	public static void main(String[] args) {
    if(prime(5,1)) {
    	System.out.println("it is a prime");
    }
    else {
    	System.out.println("it is not a prime");
    }
	}

}
