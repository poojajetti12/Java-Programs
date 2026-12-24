package Arrays;

public class Moviebooking2D {

	public static void main(String[] args) {
		//movie ticket booking
		int[][] arr= {{1,0,1,1},{1,1,0,1},{0,1,1,1}
	};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if(arr[i][j]==0) {
					System.out.print("Booked"+" ");
				}else {
					System.out.print("Available"+" ");
				}
			}System.out.println();
		}
	}

}
