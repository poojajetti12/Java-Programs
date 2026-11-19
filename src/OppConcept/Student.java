package OppConcept;

public class Student {
	int s_id;
	String sname;
	Float marks;

	public static void main(String[] args) {
		Student s1=new Student();
        Student s2=new Student();
        s1.s_id=100;
        s1.sname="pooja";
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s1.sname);//pooja
        System.out.println(s1.sname);//pooja
        System.out.println(s2.sname);//null
        
        
        
	}

}
