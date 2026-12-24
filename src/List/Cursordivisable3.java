package List;
import java.util.ArrayList;
import java.util.Iterator;
public class Cursordivisable3 {

	public static void main(String[] args) {
		ArrayList<Integer> list1=new ArrayList();
		list1.add(10);
		list1.add(9);
		list1.add(15);
		list1.add(18);
		list1.add(25);
		list1.add(21);
		list1.add(100);
		list1.add(100);
		list1.add(100);
		list1.remove(Integer.valueOf(100));
		list1.remove(Integer.valueOf(10));
		list1.remove(Integer.valueOf(25));
		System.out.println(list1);
		
		
		Iterator<Integer> it=list1.iterator();
		while(it.hasNext()) {
				//System.out.println(it.next());
				//if(it.next().remove(100)) {
					it.remove();
					System.out.println(it.next());
				}
		}

	}


