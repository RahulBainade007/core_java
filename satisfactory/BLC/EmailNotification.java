package satisfactory.BLC;

public class EmailNotification implements Notification
{
private String notificationType;

	EmailNotification(String notificationType)
	{
		this.notificationType=notificationType;
	}

	@Override
	public void sendNotification() {
		IO.println("Initializing Email Notification...");
		IO.println("Sending Email Notification...");
		
		
		
	}

}
