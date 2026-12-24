package List;
import java.util.ArrayList;
import java.util.Iterator;
public class Vector {

	public static void main(String[] args) {
		ArrayList<String> lists=new ArrayList();
		lists.add("java");
		lists.add("sql");
		lists.add("python");
		lists.add("da");
		lists.add("javascrpit");
		System.out.println(lists);	
		
		
//		ArrayList<Integer> list1=new ArrayList();
//		list1.add(20);
//		list1.add(25);
//		list1.add(30);
//		list1.add(40);
//		
//		lists.remove("sql");
//		list1.remove(Integer.valueOf(30));
//		
//		System.out.println(lists);
//		System.out.println(list1);
		
		Iterator<String> it=lists.iterator();
		while(it.hasNext()) {
				//System.out.println(it.next());
				if(it.next().startsWith("j")) {
					it.remove();
					System.out.println(it.next());
				}
		}

	}

}
