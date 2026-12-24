package Lambda;
import java.util.function.Predicate;


public class ActiveUserTracker {

	public static void main(String[] args) {
		
		int noOfUser=Integer.parseInt(IO.readln());
		
		User u[]=new User[noOfUser];
		
		for(int i=0;i<noOfUser;i++)
		{
			String name=IO.readln();
			int steps=Integer.parseInt(IO.readln());
			
			User user=new User(name,steps);
			u[i]=user;
		}
		
		Predicate<User> pi=obj->obj.steps()>10000;
		
		for(User e: u)
		{
			if(pi.test(e))
			{
				IO.println(e.name());
			}
		}
		
		
	}

}
