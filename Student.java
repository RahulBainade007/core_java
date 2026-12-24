import java.util.*;

public class Student {
    public static void main(String[] args) {
        // Write your code here
        
    }
}
class RechargePlan
{
   protected int planId;
   protected String planName;
   protected double basecost;

   public RechargePlan(int planId , String planName , double basecost)
   {
    this.planId=planId;
    this.planName=planName;
    this.basecost=basecost;
   }
 
   public double getfinalcost()
   {
    return basecost;
   }
}
class TalkTimePlan extends RechargePlan
{

	public TalkTimePlan(int planId, String planName, double basecost) {
		super(planId, planName, basecost);
	}
 
	public double gettalkplan()
	{
		return (basecost*0.05);
	}
	
	
}
class TalkTimePlan2 extends RechargePlan
{

	public TalkTimePlan2(int planId, String planName, double basecost) {
		super(planId, planName, basecost);
	}
 
	public double gettalkplan()
	{
		return (basecost*0.05);
	}
	
	
}

class TalkTimePlan1 extends RechargePlan
{

	public TalkTimePlan1(int planId, String planName, double basecost) {
		super(planId, planName, basecost);
	}
 
	public double gettalkplan()
	{
		return (basecost*0.05);
	}
	
	
}
