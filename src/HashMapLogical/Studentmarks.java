package HashMapLogical;
import java.util.*;

public class Studentmarks {
		    public static void main(String[] args) {
		        Map<String, Integer> map = new HashMap<>();
		        map.put("Pooja", 85);
		        map.put("Ram", 90);
		        map.put("Sita", 78);
		        map.put("Ravi", 88);
		        map.put("Kiran", 95);
		        System.out.println("Student Details:");
		        for (Map.Entry<String,Integer> entry : map.entrySet()) {
		          System.out.println(entry.getKey() + " : " + entry.getValue());
		        }
		        String name = "Ravi";
		        if (map.containsKey(name)) {
		            System.out.println("Marks of " + name + " : " + map.get(name));
		        } else {
		            System.out.println("Student not found");
		        }
		    }
		

	}
