package FunctionRecursion;

public class Naturalnums1to5 {
	public static void addNum(int n) {
	if(n>5) {
		return ;
	}
	System.out.println(n);
	addNum(n+1);
	}
	public static void main(String[] args) {
		addNum(1);

	}

}
