package HashMapLogical;
import java.util.*;
public class CountFrequency {
	public static void main(String[] args) {
		//String s="programming";
	//	HashMap<Character,Integer> h=new HashMap<>();
//		for(char ch:s.toCharArray()) {
//			h.put(ch,h.getOrDefault(ch,0)+1);
//		}
//		System.out.println(h);
	String s="java";
		HashMap<Character,Integer> h=new HashMap<>();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
//			if(h.containsKey(ch)) {
//				h.put(ch,h.get(ch)+1);
//			}else {
//				h.put(ch, 1);
//				
//			}
			h.put(ch,h.getOrDefault(ch, 0)+1);
		}
		System.out.print(h);
		
		
	}

}
