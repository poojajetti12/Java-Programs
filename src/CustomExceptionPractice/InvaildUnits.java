package CustomExceptionPractice;

public class InvaildUnits {
  static void checkunits(int units)throws Validunits{
 if(units<0) {
	 throw new Validunits("if the electrcity units are negative");
 }else {
	 
	 double bill=units*8;
	 System.out.println("electricity units:"+units);
	 System.out.println("Total electricity bill:Rs."+bill);
 }
}
 public static void main(String[]args) {
	 try {
		 checkunits(100);
	 }
	 catch(Validunits e) {
		 System.out.println(e.getMessage());
 }
 }
}

