package Exceptionhandling;

public class CarTest 
{
	public static void stop(String Stop) throws CarStoppedException
	{
		if("stop".equalsIgnoreCase(Stop))
		{
			throw new CarStoppedException("Car stopped for some reason");
		}
		else
		{
			IO.print("Car not Stalled");
			return;
		}
	}
	public static void puncture(String puncture) throws CarPunctureException
	{
		if("puncture".equalsIgnoreCase(puncture))
		{
			throw new CarPunctureException("Car is punctured");
		}
		else
		{
			IO.print("Car not punctured");
			return;
		}
		
	}
	public static void carHeat(int heat) throws CarHeatException
	{
		if(heat>50)
		{
           throw new CarHeatException("Car is heated more than 50 degrees Celsius");
		}
		else
		{
			IO.print("Car temperature normal.");
			return;
		}
	}

}
