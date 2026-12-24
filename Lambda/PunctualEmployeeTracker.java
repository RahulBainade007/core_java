package Lambda;
import java.util.function.Predicate;

public class PunctualEmployeeTracker {

	public static void main(String[] args) {
		
		int NoofEmployee=Integer.parseInt(IO.readln());
		
		Employee emp []=new Employee[NoofEmployee];
		
		for(int i=0;i<NoofEmployee;i++)
		{
		  String name=IO.readln();
		  int punctualityScore=Integer.parseInt(IO.readln());
		  
		  Employee e1=new Employee(name,punctualityScore );
		  emp[i]=e1;
		}
		
		Predicate<Employee> isPunctual = e -> e.punctualityScore() >= 8;
		
		for(Employee e:emp )
		{
			if(isPunctual.test(e))
			{
			  IO.println(e.name());
			}
		}

	}

}
