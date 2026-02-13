package observers;

import observer.Observer;
import observer.ServerMonitor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DashboardLogger implements Observer
{
    public void update(ServerMonitor server)
    {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
        String timestamp = now.format(formatter);

        String json = "{\"timestamp\":\"" + timestamp +
                "\",\"name\":\"" + server.getName() +
                "\",\"cpu\":" + String.format("%.1f", server.getCpuLoad()) +
                ",\"memory\":" + String.format("%.1f", server.getMemoryUsage()) +
                ",\"status\":\"" + server.getStatus() + "\"}";

        System.out.println("Dashboard: " + json);
    }
}