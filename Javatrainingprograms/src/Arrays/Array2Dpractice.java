package Arrays;
import java.util.Arrays;
public class Array2Dpractice {

	public static void main(String[] args) {
//		int[][] arr=new int[3][2];
//		arr[0][0]=10;
//		arr[0][1]=20;
//		
//		arr[1][0]=30;
//		arr[1][1]=40;
//		
//		arr[2][0]=50;
//		arr[2][1]=60;
//		
//		System.out.print(arr[0][0]+" ");
//		System.out.print(arr[1][1]);
		
		
		
//using for loop
//		int[][] arr= {{10,20,30},{60,50,40},
//				};
//		for(int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr[i].length;j++) {
//				System.out.print(arr[i][j]+" ");			
//				}
//			System.out.println( );
//		}
		
//Student marks
//		for(int i=0;i<arr.length;i++) {
//sum of arrays
//		int[][] arr= {{10,20},{30,40},{50,60},{70,80}
//		};
//		for(int i=0;i<arr.length;i++) {
//			int sum =0;
//			for(int j=0;j<arr[i].length;j++) {
//				sum=sum+arr[i][j];
//				
//			}
//			System.out.println("row" +(i+1)+ "sum:"+sum);
//		}
//		
		
//movie ticket booking
//		int[][] arr= {{1,0,1,1},{1,1,0,1},{0,1,1,1}
//	};
//		for(int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr[i].length;j++) {
//				if(arr[i][j]==0) {
//					System.out.print("Booked"+" ");
//				}else {
//					System.out.print("Available"+" ");
//				}
//			}System.out.println();
//		}
		
//jagged array		
		int[][] arr= {{10,20},{30,40,50},{60,70,80,90}
		};
			for(int i=0;i<arr.length;i++) {
				for(int j=0;j<arr[i].length;j++) {
					System.out.print(arr[i][j]+" ");
					}System.out.println();
				}  
			}		
		
}