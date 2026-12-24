package multithreding;

public class EvenThread extends Thread
{
public void run()
{
	for(int i=1;i<=100;i++)
	{
		if(i%2==0)
		{
			IO.println(i+" by "+Thread.currentThread().getName()+" ");
		}
//		else
//		{
//			IO.println(i+" by "+Thread.currentThread().getName()+" ");
//		}
		
	}
	IO.println("======================");
}
}
