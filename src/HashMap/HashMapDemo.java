package HashMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
public class HashMapDemo {

	private static Entry<Integer, String> entry;

	public static void main(String[] args) {
		HashMap<Integer,String>hm=new HashMap<Integer,String>();
		
		hm.put(101, "sam");
		hm.put(100, "ram");
		hm.put(115, "geetha");
		hm.put(102, "jam");
		hm.put(102, "geetha");
		hm.put(104, null);
		
		//System.out.println(hm.containsKey100));
		System.out.println(hm.containsValue(null));//false
		//hm.remove(100);
		
		Set<Integer>keys=hm.keySet();//115,100,101,102
//		System.out.println(keys);
//		Collection<String> values=hm.values();//geetha,ram.sam,geetha
//		System.out.println(values);
//		
//		System.out.println(hm.get(101));//sam
//		
		
		for(Integer key:keys) {
			System.out.println(key+":"+hm.get(key));
		}
		
		for(Map.Entry<Integer,String> entry:hm.entrySet()) {
			System.out.println(entry);
			System.out.println(entry.getKey()+":"+entry.getValue());
	}
		for(Integer key:keys) {
			if(key%2==0) {
				System.out.println(key+":"+hm.get(key));
			}
		}
	}
}
