package Arrays;

public class Primenumber {

	public static void main(String[] args) {
		
	//prime number
			int[] arr= {1,2,3,4,5,6,7};
			for(int i=0;i<arr.length;i++) {
				int count=0;
				for(int j=1;j<=arr[i];j++) {
			if(arr[i]%j==0) 
			{
				count++;
			}
			}
			if(count==2)
			{
				System.out.print(arr[i] + " ");
			}
	}
	}

}
