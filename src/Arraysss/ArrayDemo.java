package Arraysss;

import java.util.Arrays;
import java.util.List;

public class ArrayDemo {

	public static void main(String[] args) {
		int arr[]= {20,10,25,90};
		Arrays.sort(arr);
//		System.out.println(Arrays.toString(arr));
//		
//		int res=Arrays.binarySearch(arr,10);
//		System.out.println(res);
	
		List<Integer> list= Arrays.asList(20,10,25,90);
		System.out.println(list);
		list.set(0, 900);
		System.out.println(list);
	}
}
