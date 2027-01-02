package HashMapLogical;
import java.util.*;

public class GroupAnagrams {

    public static void main(String[] args) {

        String[] arr = { "tea","eat ","ate", "bat", "tab"};
   //     HashMap<String, ArrayList<String>> map = new HashMap<>();
//
//        for (String s : arr) {
//            char[] ch = s.toCharArray();
//            Arrays.sort(ch);
//            String key = new String(ch);
//            if (!map.containsKey(key)) {
//                map.put(key, new ArrayList<>());
//            }
//            map.get(key).add(s);
//        }
//        System.out.println(map.values());
        
        
       // method2
        HashMap<String,List<String>> hm=new HashMap<>();
        for(String str:arr) {
        	char[]ch=str.toCharArray();
        	Arrays.sort(ch);
        	String str1=new String(ch);
        	if(hm.containsKey(str1)) {
        		List<String>list=hm.get(str1);
        		list.add(str);
        		hm.put(str1, list);
        	}else {
        		List<String>list=new ArrayList<String>();
        		list.add(str);
        		hm.put(str1, list);
        	}
        	
        }
        System.out.println(hm.values());
        
    }
}

