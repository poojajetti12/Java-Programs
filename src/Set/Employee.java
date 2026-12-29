
package Set;
public class Employee implements Comparable<Employee> {

    int eid;
    String name;

    public Employee(int eid, String name) {
        this.eid = eid;
        this.name = name;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee [eid=" + eid + ", name=" + name + "]";
    }

    @Override
    public int compareTo(Employee e1) {
        return Integer.compare(this.eid, e1.eid);
    }
}
