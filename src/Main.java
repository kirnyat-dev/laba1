import observer.ServerMonitor;
import observers.EmailAlert;
import observers.SMSAlert;
import observers.DashboardLogger;
import observers.PerformanceRecorder;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("==================================================");
        System.out.println("Запуск системы мониторинга CloudMonitor Inc.");
        System.out.println("==================================================");

        ServerMonitor webServer = new ServerMonitor("web-server-01");

        EmailAlert emailAlert = new EmailAlert("admin@company.com");
        SMSAlert smsAlert = new SMSAlert("+7-999-123-45-67");
        DashboardLogger dashboardLogger = new DashboardLogger();
        PerformanceRecorder performanceRecorder = new PerformanceRecorder("logs/metrics.csv");

        System.out.println("\nПодписка наблюдателей:");
        System.out.println("--------------------------------------------------");
        webServer.attach(emailAlert);
        webServer.attach(smsAlert);
        webServer.attach(dashboardLogger);
        webServer.attach(performanceRecorder);

        System.out.println("\nДемонстрация работы системы мониторинга:");
        System.out.println("==================================================");

        System.out.println("\nСценарий 1: Высокая нагрузка CPU");
        System.out.println("--------------------------------------------------");
        webServer.setCpuLoad(92.0);
        webServer.setMemoryUsage(45.0);

        System.out.println("\nСценарий 2: Сервер перешел в статус OFFLINE");
        System.out.println("--------------------------------------------------");
        webServer.setStatus(ServerMonitor.Status.OFFLINE);

        System.out.println("\nСценарий 3: Отписка EmailAlert");
        System.out.println("--------------------------------------------------");
        webServer.detach(emailAlert);

        System.out.println("\nСценарий 4: Критическая нагрузка CPU (EmailAlert отписан)");
        System.out.println("--------------------------------------------------");
        webServer.setCpuLoad(98.5);

        System.out.println("\nСценарий 5: Переход в режим обслуживания");
        System.out.println("--------------------------------------------------");
        webServer.setStatus(ServerMonitor.Status.MAINTENANCE);

        System.out.println("\nСценарий 6: Восстановление работы");
        System.out.println("--------------------------------------------------");
        webServer.setStatus(ServerMonitor.Status.ONLINE);
        webServer.setCpuLoad(45.0);
        webServer.setMemoryUsage(30.0);

        System.out.println("\nСценарий 7: Повторная подписка EmailAlert");
        System.out.println("--------------------------------------------------");
        webServer.attach(emailAlert);
        webServer.setCpuLoad(88.0);

        System.out.println("\n==================================================");
        System.out.println("Демонстрация завершена. Проверьте файл logs/metrics.csv");
        System.out.println("==================================================");
    }
}