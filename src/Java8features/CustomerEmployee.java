package Java8features;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CustomerEmployee {

	public static void main(String[] args) {
		ArrayList<Employee>al= new ArrayList<Employee>();
		al.add(new Employee(103,"jam"));
		al.add(new Employee(101,"ram"));
		al.add(new Employee(104,"seetha"));
		al.add(new Employee(102,"sam"));
		System.out.println(al);
		Comparator<Employee> emp=(e1,e2)->(e1.empid<e2.empid)?-1:(e1.empid>e2.empid)?1:0;
		Collections.sort(al,emp);
		System.out.println(al);
		
	}

	
}
