package TreeMap;

public class Employee {
	private int id;
	private String name;
	private int dept;
	public Employee(int id, String name, int i) {
		super();
		this.id = id;
		this.name = name;
		this.dept = i;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getDept() {
		return dept;
	}

	public void setDept(int dept) {
		this.dept = dept;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + "]";
	}
	public int compareTo(Employee o) {
		return this.id-o.id;
	}

}
