package ru.baskakov;

import ru.baskakov.threadsclass.*;

public class Main {
    private static final int NUMBER_OF_THREADS = 100;

    public static void main(String[] args) {
        MultithreadingSiteVisitor volatileVisitor = new MultithreadingSiteVisitor(new VolatileCounter());
        MultithreadingSiteVisitor unsynchronizedVisitor = new MultithreadingSiteVisitor(new UnsynchronizedCounter());
        MultithreadingSiteVisitor synchronizedBlockVisitor = new MultithreadingSiteVisitor(new SynchronizedBlockCounter());
        MultithreadingSiteVisitor retentionalLockVisitor = new MultithreadingSiteVisitor(new ReentrantLockCounter());
        MultithreadingSiteVisitor atomicIntegerVisitor = new MultithreadingSiteVisitor(new AtomicIntegerCounter());

        volatileVisitor.visitMultithread(NUMBER_OF_THREADS);
        volatileVisitor.waitUntilAllVisited();
        System.out.println("VolatileCounter finished");
        volatileVisitor.getTotalTimeOfHandling();

        unsynchronizedVisitor.visitMultithread(NUMBER_OF_THREADS);
        unsynchronizedVisitor.waitUntilAllVisited();
        System.out.println("UnsynchronizedCounter finished");
        unsynchronizedVisitor.getTotalTimeOfHandling();

        synchronizedBlockVisitor.visitMultithread(NUMBER_OF_THREADS);
        synchronizedBlockVisitor.waitUntilAllVisited();
        System.out.println("SynchronizedBlockCounter finished");
        synchronizedBlockVisitor.getTotalTimeOfHandling();

        retentionalLockVisitor.visitMultithread(NUMBER_OF_THREADS);
        retentionalLockVisitor.waitUntilAllVisited();
        System.out.println("RetentionalLockCounter finished");
        retentionalLockVisitor.getTotalTimeOfHandling();

        atomicIntegerVisitor.visitMultithread(NUMBER_OF_THREADS);
        atomicIntegerVisitor.waitUntilAllVisited();
        System.out.println("AtomicIntegerCounter finished");
        atomicIntegerVisitor.getTotalTimeOfHandling();
    }
}