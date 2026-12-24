package Set;

public class Employee {

	public class Employee implements Comparable<Employee1> {
		int eid;
		String name;
	
		public Employee1(int sid, String name) {
			super();
			this.eid = eid;
			this.name = name;
		}


		public void setSid(int eid) {
			this.eid = eid;
		}


		public void setName(String name) {
			this.name = name;
		}



		@Override
		public String toString() {
			return "Student1 [eid=" + eid + ", name=" + name + "]";
		}


		@Override
		public int compareTo(Student1 s1) {
			return this.name.compareTo(s1.name);
		}


		@Override
		public int compareTo(Student1 s1) {		
			return Integer.compare(this.sid,s1.sid);
		}



		@Override
		public int compareTo(Student1 s1) {
			return this.sid-s1.sid;
		}
	}

}
