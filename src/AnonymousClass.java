import java.util.Comparator;
import java.util.TreeSet;

import Set.Employee;

interface Payment{
		void pay();
	}

public class AnonymousClass {
	
	public static void main(String[] args) {
		Payment p=new Payment(){
			@Override
			public void pay() {
				System.out.println("payment success");
				
			}
		};
		p.pay();
        Runnable rn=new Runnable() {
        @Override
        public void  run() {
        	System.out.println("run method");
        }
	
};
TreeSet<Employee> tr=new TreeSet(new Comparator<Employee>() {

	@Override
	public int compare(Employee o1, Employee o2) {
		// TODO Auto-generated method stub
		return 0;
	}
});
	}
}
