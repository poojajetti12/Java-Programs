package TasksEPI;


//parent class method
public class Doctor {
	int did;
	String dname;
	String specialization;
	public Doctor(int did,String dname,String specialization) {
		this.did=did;
		this.dname=dname;
		this.specialization=specialization;
	}
	
	//getter method
	public int getdid() {
		return did;
	}
	public String getdname() {
		return dname;
	}
	public String getspecialization() {
		return specialization;
	}
	
	//setter method
	public void setdid(int did) {
		this.did=did;
	}
		public void setdname(String dname) {
			this.dname=dname;
		}
		public void setspecialization(String specializtion) {
			this.specialization=specialization;
		}
		
		//display method
		public void display() {
			System.out.println("did:"+did);
			System.out.println("dname:"+dname);
			System.out.println("specialization:"+specialization);
		}
		
		//sub class of doctor
	class Surgeon extends Doctor{
		private String surgerytype;
		private int yearsofexp;
		public Surgeon(int did,String dname,String specialization,String surgerytype,int yearsofexp) {
			super(did,dname,specialization);
			this.surgerytype=surgerytype;
			this.yearsofexp=yearsofexp;
		}
	}
	
	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("surgerytype:"+surgerytype);
		System.out.println("yearsofexp:"+yearsofexp);	
	}
	//main class dtor
	public 
	public static void main(String[] args) {
		Surgeon s=new Surgeon(101,"Ravi","General Surgery","Heart Surgery",12 );
		@Override
		s.displayDetails();
		

	}

}
