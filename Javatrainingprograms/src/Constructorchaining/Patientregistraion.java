package Constructorchaining;
public class Patientregistraion {
	int pid;
	String pname;
	String pdisease;
	double billacc;
	public Patientregistraion() {
	this(101,"Rahul","fever",2500);
	}
	
public Patientregistraion(int pid,String pname,String pdisease,double billacc) {
	this.pid=pid;
	this.pname=pname;
	this.pdisease=pdisease;
	this.billacc=billacc;
}
public void display() {
	System.out.println("patient registration started:");
	System.out.println("pid:"+pid);
	System.out.println("pname:"+pname);
	System.out.println("pdisease:"+pdisease);
	System.out.println("billacc:"+billacc);
}
	public static void main(String[] args) {
		Patientregistraion pr=new Patientregistraion();
		pr.display();
	}

}
