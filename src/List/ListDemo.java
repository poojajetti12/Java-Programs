package List;
import java.util.ArrayList;
import java.util.List;
public class ListDemo {
	public static void main(String[] args) {
		List<Integer> list=new ArrayList();
		//System.out.println(list.size());
        list.add(100);
        list.add(50);
        list.add(75);
        list.add(65);
        list.add(100);
        list.add(null);
        System.out.println(list);
        //get method
        System.out.println(list.get(4));
        
        //set method
        list.set(4, 90);
        System.out.println(list);
		
		//empty method
        System.out.println(list.isEmpty());
        
        //contains method
        System.out.println(list.contains(1000));
        List<Integer> list2=new ArrayList();
        System.out.println(list2);
        
        //addAll method
        list2.addAll(list);
        list2.add(900);
        System.out.println(list2);
        
        //remove method
        list.remove(0);
        System.out.println(list);
		
		//containsAll method
        System.out.println(list2.containsAll(list));
        
        
        //retainAll method
        System.out.println(list.retainAll(list2));
        
        
        list.clear();
        System.out.println(list);   
	}

}
