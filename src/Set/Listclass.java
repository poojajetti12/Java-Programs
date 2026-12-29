
package Set;

import java.util.TreeSet;

public class Listclass {

    public static void main(String[] args) {

        TreeSet<Employee> emp = new TreeSet<>();

        emp.add(new Employee(103, "Ravi"));
        emp.add(new Employee(101, "Pooja"));
        emp.add(new Employee(102, "Ram"));

        for (Employee e : emp) {
            System.out.println(e);
        }
    }
}
