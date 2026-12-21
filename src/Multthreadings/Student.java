package Multthreadings;

public class Student extends Thread{
	public void run() {
		for(int i=1;i<4;i++) {
			System.out.println(Thread.currentThread().getName()+" "+i);
			Thread.yield();
			try {
				Thread.sleep(1000);
			}catch(InterruptedException e){
				System.out.println("if the eception is not completing the task");
				e.printStackTrace();
			}
		}
	}


public static void main(String[]args) throws InterruptedException{
	Student s1=new Student();
	s1.setName("ramesh");
	
	Student s2= new  Student();
	s2.setName("suresh");
	
	s1.setPriority(10);
	s2.setPriority(3);
	System.out.println(s1.getName()+": "+s1.getPriority());
	System.out.println(s2.getName()+": "+s2.getPriority());
	
	
	s1.start();
	s2.join();
	s1.interrupt();
	s2.start();
	
	
}
}
