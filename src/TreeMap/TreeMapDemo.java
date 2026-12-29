package TreeMap;
import java.util.HashMap;
import java.util.TreeMap;
public class TreeMapDemo{
	public static void main(String[]args) {
//       TreeMap<Integer,String>hm=new TreeMap<Integer,String>();
//		hm.put(101, "sam");
//		hm.put(100, "ram");
//		hm.put(115, "geetha");
//		hm.put(102, "geetha");
//		hm.put(null, "rakesh");//nullpointerexception
//		System.out.println(hm);
//		
		
//		HashMap<Integer,String>hm1=new HashMap<Integer,String>(hm);
//		System.out.println(hm1);
//		
		TreeMap<Employee,Integer>tm=new TreeMap<Employee,Integer>();
		tm.put(new Employee(1,"ram",101),101);
		tm.put(new Employee(5,"sam",102),102);
		tm.put(new Employee(3,"jam",101),101);
	}
}