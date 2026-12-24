package multithreding01;

public class votinglistcon  extends RuntimeException
{
    
	private String name;
	private votinglist votinglist;
	
	public votinglistcon(String string, int i, String string2) 
	{
	  this.name=name;
	  this.votinglist=votinglist;
	}

	public  synchronized void conformation()
	{
		try
		{
			if(votinglist.isEligible())
			{
				IO.println(" Name : "+votinglist.name+"Age"+votinglist.age+"is Add into voter list ");
			}
			else
			{
				throw new RuntimeException("You are not Eligible to add in Voter list:");
			}
		}
		catch(RuntimeException e)
		{
	    IO.println("You are not Eligible to add in Voter list:");
		}
	}
}
