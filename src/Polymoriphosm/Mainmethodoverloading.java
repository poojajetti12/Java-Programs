package Polymoriphosm;

public class Mainmethodoverloading {
	public static void main() {
		System.out.println("no args main method");
	}
	public static void  main(int a,int b) {
		System.out.println("it is user defined method taking paramter");
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		System.out.println("it is a predefined method");
		main();
		main(10,20);
	}

}
