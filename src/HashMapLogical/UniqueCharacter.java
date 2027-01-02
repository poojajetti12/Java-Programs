package HashMapLogical;

import java.util.HashMap;

public class UniqueCharacter {
	public static void main(String[] args) {
		String s="SUCCESS";
		HashMap<Character,Integer> h=new HashMap<>();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
//			if(h.containsKey(ch)) {
//				h.put(ch,h.get(ch)+1);	
//			}else {
//				h.put(ch, 1);
//			}
			h.put(ch,h.getOrDefault(ch, 0)+1);
		}
		for(char ch:h.keySet()) {
			if(h.get(ch)==1) {
				System.out.println(ch);
	}
}
	}
}

