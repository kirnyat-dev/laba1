package observers;

import observer.Observer;
import observer.ServerMonitor;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PerformanceRecorder implements Observer
{
    private String filePath;
    private boolean fileInitialized = false;

    public PerformanceRecorder(String filePath)
    {
        this.filePath = filePath;
        initFile();
    }

    private void initFile()
    {
        try
        {
            Path path = Paths.get(filePath);
            Path parentDir = path.getParent();

            if (parentDir != null)
            {
                Files.createDirectories(parentDir);
            }

            if (!Files.exists(path))
            {
                PrintWriter writer = new PrintWriter(Files.newBufferedWriter(path));
                writer.println("Timestamp,ServerName,CPU,Memory,Status");
                writer.close();
            }

            fileInitialized = true;
            System.out.println("PerformanceRecorder инициализирован. Файл: " + filePath);
        }
        catch (IOException e)
        {
            System.out.println("Ошибка инициализации PerformanceRecorder: " + e.getMessage());
        }
    }

    public void update(ServerMonitor server)
    {
        if (!fileInitialized)
        {
            return;
        }

        writeToFile(server);
    }

    private void writeToFile(ServerMonitor server)
    {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        String timestamp = now.format(formatter);

        String line = timestamp + "," +
                server.getName() + "," +
                String.format("%.1f", server.getCpuLoad()) + "," +
                String.format("%.1f", server.getMemoryUsage()) + "," +
                server.getStatus() + "\n";

        try
        {
            FileWriter fw = new FileWriter(filePath, true);
            PrintWriter out = new PrintWriter(fw);
            out.print(line);
            out.close();
            fw.close();
        }
        catch (IOException e)
        {
            System.out.println("Ошибка записи в файл метрик: " + e.getMessage());
        }
    }
}