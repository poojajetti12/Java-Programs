package Arrays;

public class Positivenumbertoend {

	public static void main(String[] args) {
		int[] arr= {-1,12,13,0,-19,15,-10};
		int j=0;
		for(int i =0;i<arr.length;i++) {
			if(arr[i]<0){
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j++;	
			}
		}
		for(int ele:arr) {
			if(ele!=0) {
			System.out.print(ele+" ");

	}
	}

}
}
