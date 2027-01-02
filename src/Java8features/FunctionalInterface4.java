package Java8features;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterface4 {

	public static void main(String[] args) {
		
		//Predicate
		Predicate<Integer>p1=(n)->n%2==0;
		System.out.println(p1.test(10));
		
		Predicate<String>p2=(s)->s.length()==5;
		System.out.println(p2.test("java"));
		
		//Consumer
		Consumer<String> c1=(name)->System.out.println("welcome"+name);
		c1.accept("java");
		
		//Find the length given string
		Consumer<String>c2=(s1)->System.out.println(s1.length());
		c2.accept("java");
		
		//Function 
		Function<String,Integer>fun=s2->s2.length();
		System.out.println(fun.apply("java"));
		
		//Suppler
		Supplier<Double>sup=()->Math.random();
		System.out.println(sup.get());
		
		//Count the even number in array
		int[]arr= {1,2,3,4,5,6};
		Predicate<Integer>p=(s)->arr.length==5;
		System.out.println(p.test(3));

	}

}
