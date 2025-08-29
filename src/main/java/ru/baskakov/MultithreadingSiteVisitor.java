package ru.baskakov;

import ru.baskakov.threadsclass.SiteVisitCounter;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class MultithreadingSiteVisitor {
    private SiteVisitCounter siteVisitCounter;
    private LocalDateTime startTime = LocalDateTime.now();
    private List<Thread> threads = new ArrayList<>();

    public MultithreadingSiteVisitor(SiteVisitCounter siteVisitCounter) {
        this.siteVisitCounter = siteVisitCounter;
    }

    public void visitMultithread(int numOfThreads) {
        threads.clear();
        for (int i = 0; i < numOfThreads; i++) {
            Thread thread = new Thread(() -> {
                siteVisitCounter.incrementVisitCounter();
            });
            threads.add(thread);
            thread.start();
        }

    }

    public void waitUntilAllVisited() {
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void getTotalTimeOfHandling() {
        long totalTime = Duration.between(startTime, LocalDateTime.now()).toMillis();
        System.out.println("Total time for handling: " + totalTime + " ms.");
    }
}
