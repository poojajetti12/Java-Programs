package Threads;

public class Mythread extends Thread{
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println(Thread.currentThread().getName()+"="+i);
		}
	}

}

class Mythread1 implements Runnable{
	@Override
	public void run() {
			System.out.println("welcome thread concept");
			System.out.println("current thread is:"+Thread.currentThread().getName());
	}
}
 class ThreadDemo{
	public static void main(String[]args) {
		Mythread1 myt1=new Mythread1();
		Thread t1=new Thread(myt1,"ram");
		t1.start();
//		Mythread t1=new Mythread();
//		Mythread t2=new Mythread();
//		t1.setName("first");
//		t2.setName("second");
//		//current state
//		System.out.println(t1.getState());
//		t1.start();
//		t2.start();
//		//System.out.println(Thread.currentThread().getName());
	}
}
