package Methods;

public class StudentResult {
	
	//no parameter no return type
	public void acceptmarks(int[]arr) {
		System.out.println("accpet marks successfully:");
	}
	
	//no parameter with return type
	public int totalmarks(int []arr) {
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		return sum;
	}
	//with parameter with return type
	public int avgmarks(int[]arr) {
		int avg=totalmarks(arr)/arr.length;
		return avg;
	}
	//with parameter with return type
	public char findgrade(int avgmarks) {
		char ch;
		if(avgmarks>80&&avgmarks<100) {
			ch='A';
		}else if(avgmarks>=70&&avgmarks<80) {
			ch='B';
		}else if(avgmarks>=50&&avgmarks<70) {
			ch='C';
		}else if(avgmarks>=36&&avgmarks<50) {
			ch='D';
		}else {
			ch='F';
		}
		return ch;
	}
	//with parameter withhout return type
	public void displayResult(int[]arr) {
		int avgres=avgmarks(arr);
		 char grade=findgrade(avgres);
		 System.out.println("grade:"+grade);
	}
	public static void main(String[] args) {
		int marks[]= {40,70,89,90,60};
		StudentResult std=new StudentResult();
		std.displayResult(marks);
		//totalmarks
		//System.out.println(std.totalmarks(marks));
        //avgmarks
		//System.out.println(std.avgmarks(marks));
		
	}

}
