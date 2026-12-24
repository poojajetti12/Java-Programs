package Set;
	import java.util.ArrayList;
	import java.util.Collections;
	import java.util.List;

	public class Student {

		public static void main(String[] args) {
			
			List<Student1> list=new ArrayList<>();
			Student1 s1=new Student1(101,"ram");
			list.add(s1);
			list.add(new Student1(100,"sam"));
			list.add(new Student1(102,"seetha"));
			
			System.out.println(list);
			
			Collections.sort(list);
			System.out.println(list);
			Collections.reverse(list);
			System.out.println(list);
			
			
		}

	}
