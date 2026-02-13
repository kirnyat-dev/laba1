package observers;

import observer.Observer;
import observer.ServerMonitor;

public class SMSAlert implements Observer
{
    private String phoneNumber;

    public SMSAlert(String phoneNumber)
    {
        this.phoneNumber = phoneNumber;
    }

    public void update(ServerMonitor server)
    {
        if (server.getStatus() == ServerMonitor.Status.OFFLINE)
        {
            System.out.println("SMS to " + phoneNumber + ": Server " +
                    server.getName() + " is DOWN!");
        }
    }
}