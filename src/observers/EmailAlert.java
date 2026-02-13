package observers;

import observer.Observer;
import observer.ServerMonitor;

public class EmailAlert implements Observer
{
    private String adminEmail;

    public EmailAlert(String adminEmail)
    {
        this.adminEmail = adminEmail;
    }

    public void update(ServerMonitor server)
    {
        if (server.getCpuLoad() > 85)
        {
            System.out.println("Email to " + adminEmail + ": Server " +
                    server.getName() + " CPU overload: " +
                    String.format("%.1f", server.getCpuLoad()) + "%");
        }
    }
}