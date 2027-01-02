package Java8features;
import java.sql.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
public class Predefinedfunction {

	public static void main(String[] args) {
		Predicate<Integer>p= n->n%2==0;
		System.out.println(p.test(35));
		System.out.println(p.test(30));
		System.out.println(p.test(32));
		
		String[] names= {"sam","jam","seetha","ram"};
		Predicate<String>p1=name->name.length()>8;
		for(String str:names) {
			if(p1.test(str)) {
				System.out.println(str);
			}
		}
		//and or negete
		Predicate<Integer> p2=n->n>10;
		Predicate<Integer>p3=n->n%2==0;
		System.out.println(p2.and(p3).test(20));
		System.out.println(p2.or(p3).test(2));
		System.out.println(p2.negate().test(2));
		
		//Function :input,output--->produce result
		Function<Integer,Integer> f1=val->val*val;
		System.out.println(f1.apply(2));
		System.out.println(f1.apply(22));
		System.out.println(f1.apply(24));
		
		//String----->Integer
		Function<String,Integer>f2=st->st.length();
		System.out.println(f2.apply("sam"));
		System.out.println(f2.apply("ram"));
		System.out.println(f2.apply("jam"));
		Function<String,Integer>f3=r->Integer.parseInt(r);
		System.out.println(f3.apply("890"));
		System.out.println(f3.apply("123"));
		
		//String--->String
		Function<String,String>f4=sr->sr.toUpperCase();
		System.out.println(f4.apply("sleeping"));
		System.out.println(f4.apply("chatting"));
		
		//Consumer--->not return anything
		Consumer<String> c1=c->System.out.println(c);
		c1.accept("welcome to india");
		c1.accept("welcome to india");
		Consumer<String> c2=emp->System.out.println("name is:"+emp);
		Supplier<Date>s1=()->new Date(0);
		System.out.println(s1.get());
		
		//otp
		Supplier<String>s2=()->{
			String otp=" ";
			for(int i=0;i<6;i++) {
				otp=otp+(int)(Math.random()*10);
				
			}
			return otp;
			
		};
		System.out.println(s2.get());		
	}

}
