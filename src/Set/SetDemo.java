package Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class SetDemo {

	public static void main(String[] args) {
		Set<Integer> hs=new HashSet();
		hs.add(10);
		hs.add(60);
		hs.add(45);
		hs.add(74);
		hs.add(74);
		hs.add(45);
		//hs.add(null);
		
		System.out.println(hs.size());
		System.out.println(hs);
		
		List<Integer>list=new ArrayList<Integer>(hs);
		System.out.println(list);
		Collections.sort(list);
		System.out.println(list);
		
		System.out.println(Collections.max(hs));
	}

}
