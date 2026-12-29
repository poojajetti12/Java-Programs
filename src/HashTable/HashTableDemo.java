package HashTable;

import java.util.Hashtable;

public class HashTableDemo {

	public static void main(String[] args) {
		Hashtable<Integer,String> table=new Hashtable<Integer,String>();
		table.put(101, null);
		System.out.println(table);
	}

}
