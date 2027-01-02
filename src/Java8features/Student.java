package Java8features;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Student {
	int sid;
	String sname;
	int marks;
	
	public Student(int sid, String sname, int marks) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.marks = marks;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	

	public static void main(String[]args) {
		Supplier<Student> sup=()->new Student(101,"sam",95);
		Student std=sup.get();
		
		Predicate<Integer>p=(marks)->marks>35;
		Function<Integer,Character>f=(marks)->{
			if(marks>90) {
				return 'A';
				
			}else
				if(marks>75) {
					return 'B';
				}else
					if(marks>65) {
						return 'C';
					}else
						if(marks>35) {
							return 'D';
						}
			return 'F';
		};
		Consumer<Student>c=(s)->{
			System.out.println(s.sid);
			System.out.println(s.sname);
			System.out.println(s.marks);
			System.out.println("Student res:"+p.test(s.marks));
			System.out.println("Student grade:"+f.apply(s.marks));
		};
		c.accept(std);
		
	}

}
