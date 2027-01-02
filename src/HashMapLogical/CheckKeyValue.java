package HashMapLogical;
	import java.util.*;
	public class CheckKeyValue {
	    public static void main(String[] args) {

	        HashMap<Integer, String> map = new HashMap<>();
	        // Adding values to the map
	        map.put(101, "Java");
	        map.put(102, "Python");
	        map.put(103, "SQL");
	        map.put(104, "HTML");
	        map.put(105, "CSS");
	        // Display the map
	        System.out.println("Map Elements: " + map);
	        // Check whether a key exists
	        int key = 102;
	        if (map.containsKey(key)) {
	            System.out.println("Key " + key + " exists in the map");
	        } else {
	            System.out.println("Key " + key + " does not exist in the map");
	        }
	        // Check whether a value exists
	        String value = "Python";
	        if (map.containsValue(value)) {
	            System.out.println("Value " + value + " exists in the map");
	        } else {
	            System.out.println("Value " + value + " does not exist in the map");
	        }
	    }
	}
