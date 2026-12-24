package Set;
	import java.util.ArrayList;
	import java.util.Collections;
	import java.util.List;

	public class Listclass {

		public static void main(String[] args) {
			
			List<Employee1> list=new ArrayList<>();
			Employee1 s1=new Employee1(101,"ram");
			list.add(s1);
			list.add(new Employee1(100,"sam"));
			list.add(new Employee1(102,"seetha"));
			
			System.out.println(list);
			
			//Collections.sort(list);
			System.out.println(list);
			Collections.reverse(list);
			System.out.println(list);
			
			
		}

	}

