package practice;

public class Employeemain {

	public static void main(String[] args) {
		
		 String employeeId1=IO.readln();
		 String employeeName1=IO.readln();
		 double salary1=Double.parseDouble(IO.readln());
		 
		 String employeeId2=IO.readln();
		 String employeeName2=IO.readln();
		 double salary2=Double.parseDouble(IO.readln());
		 
		 Employee e1=new Employee(employeeId1,employeeName1,salary1);
		 Employee e2=new Employee(employeeId2,employeeName2,salary2);
		 
		 
		 if(e1.equals(e2))
		 {
			 IO.println("Employee is same"); 
			 
		 }
		 else
		 {
			 IO.println("Employee is not  same");
		 }
	}

}
