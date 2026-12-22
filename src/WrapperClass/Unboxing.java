package WrapperClass;

public class Unboxing {

	public static void main(String[] args) {
		Integer a=1000;
		int b=a;
		int c=a.intValue();
		//System.out.println(c);
        System.out.println(a==b);
        System.out.println(a==c);
	}

}
