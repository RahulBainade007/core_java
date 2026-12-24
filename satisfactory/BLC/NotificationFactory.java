package satisfactory.BLC;

public class NotificationFactory 
{
	public Notification getNotification(String notificationType)
	{
		switch(notificationType.toLowerCase())
		{
		case "email": return new EmailNotification(notificationType);
		case "sms" :return new SMSNotification(notificationType);
		default:return null;
		}
		
	}

}
