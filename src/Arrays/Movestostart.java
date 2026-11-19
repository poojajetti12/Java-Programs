package Arrays;

public class Movestostart {
	public static void main(String[] args) {
		int[] arr= {3,5,0,2,3,0};
		int j=arr.length-1;
		for(int i =arr.length-1;i>=0;i--) {
			if(arr[i]!=0){
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j--;	
			}
		}
		for(int ele:arr) {
			System.out.print(ele+" ");

	}
}
}

