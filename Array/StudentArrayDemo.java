package Array;

public class StudentArrayDemo {

	public static void main(String[] args) {
	
		Studentt student[]=new Studentt[3];
		
		student[0]= new Studentt(101,"ravi",89.6);
		student[1]=new Studentt(102,"rahul",92.0);
		student[2]=new Studentt(103,"raj",85.6);
		
		for(Studentt s:student)
		{
			IO.print(s);
			IO.println();
		}
		

	}

}
class Studentt
{
	private int id;
	private String name;
	private double marks;
	public Studentt(int id, String name, double marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}
	
}