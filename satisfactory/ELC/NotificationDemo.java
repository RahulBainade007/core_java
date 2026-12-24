package satisfactory.ELC;

import satisfactory.BLC.Notification;
import satisfactory.BLC.NotificationFactory;

public class NotificationDemo {
	
	public static void main(String [] args)
	{
	
	NotificationFactory f=new NotificationFactory();
	String notificationType=IO.readln("Enter Notification Type[Email/SMS]: ");
	
	Notification nf=f.getNotification(notificationType);
	
	if(nf !=null)
	{
		nf.sendNotification();
	}
	else
	{
		IO.println("Invalid selection of Notification type");
	}
}
}

