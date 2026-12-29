package HashMapLogical;
import java.util.*;
public class DuplicateElements {
	public static void main(String[] args) {
		int arr[]= {10,20,30,10,40,20,50};
		HashMap<Integer,Integer>h=new HashMap<>();
		for(int num:arr) {
			h.put(num,h.getOrDefault(num,0)+1);
		}
		for(int key:h.keySet()) {
			if(h.get(key)>1) {
				System.out.println(key);
			}
		}
	}

}
