package com.Abstraction;

 interface Print {
	 void printing();
}
 interface Scan{
	 void scanning();	
}
 interface Fax{
void sendMsg();	 
 }
 //main class SmartMachine
public class SmartMachine implements Print,Scan,Fax{
	@Override
	public void sendMsg() {
		System.out.println("fax send msg");
	}
	@Override
	public void scanning() {
		System.out.println("scanning completed");
	}
	@Override
	public void printing() {
	System.out.println("printing compleleted");
}

public static void main(String[]args) {
	SmartMachine sm=new SmartMachine();
	sm.sendMsg();
	sm.scanning();
	sm.printing();
	
}
}