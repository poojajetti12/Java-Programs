package HashMapLogical;
import java.util.*;
public class CountFrequency {
	public static void main(String[] args) {
		String s="programming";
		HashMap<Character,Integer> h=new HashMap<>();
		for(char ch:s.toCharArray()) {
			h.put(ch,h.getOrDefault(ch,0)+1);
		}
		System.out.println(h);
	}

}
