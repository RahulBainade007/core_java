package satisfactory.BLC;

public class SMSNotification implements Notification
{
private String notificationType;

SMSNotification(String notificationType)
{
	this.notificationType=notificationType;
}

	@Override
	public void sendNotification() {
		IO.println("Initializing SMS Notification...");
		IO.println("Sending SMS Notification...");
		
	}
}
