package HashMapLogical;
import java.util.*;
public class Studentgrade {
	public static void main(String[] args) {
		List<Student> std=new ArrayList<>();
		std.add(new Student(101,"sam","A+"));
		std.add(new Student(102,"ram","B+"));
		std.add(new Student(103,"Jam","A+"));
		std.add(new Student(104,"Rama","A"));
		std.add(new Student(105,"sumi","F"));
		std.add(new Student(106,"seetha","F"));
		Map<String,List<Student>> map=new HashMap();
		for(Student s:std) {
			String grade=s.getGrade();
			if(map.containsKey(grade)) {
					List<Student>list=map.get(grade);
					list.add(s);
					map.put(grade, list);
			}else {
				List<Student>list=new ArrayList<Student>();
				list.add(s);
				map.put(grade,list);
			}
			
		}
		System.out.println(map);
	}
}
