package Orchestrator;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class Scheduler {
    private int SchedulerThreads = 1;
    ScheduledExecutorService ScheduledExector = Executors.newScheduledThreadPool(SchedulerThreads);

    public Scheduler(int schedulerThreads) {
        SchedulerThreads = schedulerThreads;
    }

    // Schedule file reading tasks
    // Scheduling should happen every 5 seconds
}
