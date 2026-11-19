package Arrays;
import java.util.Arrays;
public class ArraysPractice {

			public static void main(String[] args) {
//				int[] arr = {10,20,30,70};
//				System.out.println(arr.length)

				//Using for loop
//				int[] arr = {10,5,8,9,3};
//				for(int i=0;i<arr.length;i++) {
//				System.out.println(arr[i] +" ");
//			}
//				//using for each
//		    for(int ele:arr) {
//			System.out.print(ele+" ");
		//}

		//using for loop condition
		//Scanner sc = new Scanner(System.in);
		//System.out.println("enter the size:");
		//int size=sc.nextInt();
		//int[] arr1=new int[size];
		////inserting elements
		//for(int i=0;i<arr1.length;i++) {
//			System.out.println("enter elements" +i);
//			arr1[i]=sc.nextInt();
		//}
		////display elements
		//for(int i=0;i<arr1.length;i++) {
//			System.out.println(arr1[i]+" ");
		//}

		//printing for each loop condition
		//int[] arr= {10,30,60,50,80};
		//for(int ele:arr) {
//			System.out.print(ele+" ");
		//	
		//}
				
//			write a java program to display array elements in reverse order
//			int[] arr= {10,30,60,50,80};
//			for(int i=arr.length-1;i>=0;i--) {
//				System.out.print(arr[i]+" ");
//			}
		//Sum of array elements
//				int[] arr= {10,30,60,50,80};
//				int sum = 0;
//				for(int i= 0;i<arr.length;i++) {
//					sum=sum+arr[i];
//				}
//				System.out.print("sum of array elements are"+sum);
				
				
		//greatest  of all numbers
//				Scanner sc = new Scanner(System.in);
//				System.out.print("Enter the size:");
//				int n = sc.nextInt();
//				System.out.print("enter the elements");
//				int[] arr= new int[n];
//				int high=arr[0];
//				for(int i=0;i<arr.length;i++) {
//					arr[i]=sc.nextInt();
//					if(arr[i]>high) {
//						high=arr[i];
//					}
//					
//				}System.out.print(high);
				
		//smallest of all elements		
				
		//Ascending order
//				int[] arr= {60,80,40,100,10,9};
//				Arrays.sort(arr);
//				for(int i:arr) {
//					System.out.print(i+" ");
//				
		//}

//				//descending order
//				int[] arr= {60,80,40,100,10,9};
//				Arrays.sort(arr);
//				for(int i=arr.length-1;i>=0;i--){
//					System.out.print(arr[i]+" ");
//						}
				
		//write a java program to display give elements from given array(duplicate)
//				int[] arr= {3,6,1,2,3,9,4,4,7,6,10};
//				for(int i=0;i<arr.length;i++) {
//					for(int j=i+1;j<arr.length-1;j++) {
//						if(arr[i]==arr[j]) {
//							System.out.print(arr[i]+" ");
//						}
//					}
//				}/
				
		//write a java program on even or odd number
//				int[] arr= {3,4,5,7,8,};
//				for(int i=0;i<arr.length;i++) {
//					if(arr[i]%2==0) {
//						
//					System.out.println(arr[i]+ "even is ");
//					}
//				else
//				{
//					
//					System.out.println(arr[i]+ " odd is " );
//				}
//				}
				
		//prime number
//				int[] arr= {1,2,3,4,5,6,7};
//				for(int i=0;i<arr.length;i++) {
//					int count=0;
//					for(int j=1;j<=arr[i];j++) {
//				if(arr[i]%j==0) 
//				{
//					count++;
//				}
//				}
//				if(count==2)
//				{
//					System.out.print(arr[i] + " ");
//				}
		//}
				
				
		//Maximum number
//				int arr[] = {2,5,7,10,1};
//				int max=0;
//				for(int i=0;i<arr.length;i++) {
//					if(arr[i]>max) {
//						max=arr[i];
//					}
//				}
//				System.out.println(max);
				
//				int arr[] = {2,5,7,10,1};
//			    int max=arr[0];
//			    int secmax=arr[0];
//				for(int i=1;i<arr.length;i++) {
//				if(arr[i]>max) {
//					secmax=max;
//					max=arr[i];
//				}
//				}
//				System.out.println(max);
//				System.out.println(secmax);
				
				//(OR)
//				int arr[]= {2,5,7,10,1};
//				int max=arr[0];
//				int secmax=arr[1];
//				
//				for(int i=1;i<arr.length;i++) {
//					if(arr[i]>max) {
//						secmax=max;
//						max=arr[i];
//					}
//					else if(arr[i]<max&&arr[i]>secmax)
//					{
//						secmax=arr[i];
//					}
//						
//					}
//					System.out.println(secmax);
//					
						

		//First and last Element
//				Scanner in = new Scanner(System.in);
//				int n = in.nextInt();
//				int arr[]=new int[n];
//				for(int i=0;i<n;i++)
//				{
//					arr[i]=in.nextInt();
//					if(i==0||i==n-1)
//					{
//						System.out.print(arr[i]+" ");
//					}
				}
//				int sum=0;
//				for(int i=0;i<arr.length;i++)
//				{
//					sum=sum+arr[i];
//				}
//				double average=(double)sum/arr.length;
//				System.out.println("Sum is:"+sum);
//				System.out.println("Average is:"+average);
				//Sum of ele at even position in array
//				int sum=0;
//				for(int i=0;i<arr.length;i++)
//				{
//					if(i%2==0)
//					{
//						sum=sum+arr[i];
//					}
//				}
//				System.out.println(sum);
				//Reverse array
//				for(int i=n-1;i>=0;i--)
//				{
//					System.out.print(arr[i]+" ");
//				}

				//to move all zeros at end(to pointer ways)
//		int []arr= {3,5,0,2,3,0};
//		int j=0;
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i]!=0) {
//				arr[j]=arr[i];
//				j++;	
//			}
//		
//		while(j<arr.length) {
//			arr[j]=0;
//			j++;
//		}
//		}
//        for(int i=0;i<arr.length;i++) {
//        	System.out.println(Arrays.toString(arr[i]) +" ");
//	
//}
        }
        



