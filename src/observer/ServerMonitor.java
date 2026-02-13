package observer;

import java.util.ArrayList;
import java.util.List;

public class ServerMonitor implements Subject
{
    private String name;
    private double cpuLoad;
    private double memoryUsage;
    private Status status;
    private List<Observer> observers;

    public enum Status
    {
        ONLINE, OFFLINE, MAINTENANCE
    }

    public ServerMonitor(String name)
    {
        this.name = name;
        this.cpuLoad = 0.0;
        this.memoryUsage = 0.0;
        this.status = Status.ONLINE;
        this.observers = new ArrayList<>();
    }

    public void attach(Observer observer)
    {
        if (observer != null && !observers.contains(observer))
        {
            observers.add(observer);
            System.out.println("Наблюдатель " + observer.getClass().getSimpleName() +
                    " подписан на сервер " + name);
        }
    }

    public void detach(Observer observer)
    {
        if (observer != null && observers.remove(observer))
        {
            System.out.println("Наблюдатель " + observer.getClass().getSimpleName() +
                    " отписан от сервера " + name);
        }
    }

    public void notifyObservers()
    {
        if (observers.isEmpty())
        {
            return;
        }

        System.out.println("\n[ИЗМЕНЕНИЕ] Сервер " + name + " " + getStateDescription());

        List<Observer> observersCopy = new ArrayList<>(observers);

        for (Observer observer : observersCopy)
        {
            observer.update(this);
        }
    }

    private String getStateDescription()
    {
        String description = "";

        if (cpuLoad > 85)
        {
            description = "CPU: " + String.format("%.1f", cpuLoad) + "%";
        }

        if (status == Status.OFFLINE)
        {
            if (description.length() > 0)
            {
                description = description + ", статус: OFFLINE";
            }
            else
            {
                description = "статус: OFFLINE";
            }
        }

        if (description.length() == 0)
        {
            description = "обновление параметров";
        }

        return description;
    }

    public void setCpuLoad(double cpuLoad)
    {
        if (cpuLoad < 0 || cpuLoad > 100)
        {
            System.out.println("Ошибка: CPU нагрузка должна быть от 0 до 100");
            return;
        }
        this.cpuLoad = cpuLoad;
        notifyObservers();
    }

    public void setMemoryUsage(double memoryUsage)
    {
        if (memoryUsage < 0 || memoryUsage > 100)
        {
            System.out.println("Ошибка: Использование памяти должно быть от 0 до 100");
            return;
        }
        this.memoryUsage = memoryUsage;
        notifyObservers();
    }

    public void setStatus(Status status)
    {
        this.status = status;
        notifyObservers();
    }

    public String getName()
    {
        return name;
    }

    public double getCpuLoad()
    {
        return cpuLoad;
    }

    public double getMemoryUsage()
    {
        return memoryUsage;
    }

    public Status getStatus()
    {
        return status;
    }
}