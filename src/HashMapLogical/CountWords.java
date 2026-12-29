package HashMapLogical;
import java.util.*;
public class CountWords {

	public static void main(String[] args) {
		String s="java python program java python da dsa da";
		HashMap<String,Integer> h= new HashMap<>();
		String[]words=s.split(" ");
		for(String words1:words) {
			h.put(words1,h.getOrDefault(words1, 0)+1);	
		}
		System.out.println(h);
	}

}
