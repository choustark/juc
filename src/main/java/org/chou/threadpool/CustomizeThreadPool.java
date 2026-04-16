package org.chou.threadpool;

import java.util.concurrent.*;

/**
 * @ClassName CustomizeThreadPool
 * @Description TODO
 * @Author Axel
 * @Date 2021/7/10 10:58
 * @Version 1.0
 */

public class CustomizeThreadPool {



    public static void main(String[] args) {
        int corePoolSize = 10;
        int maximumPoolSize = 10;
        long keepAliveTime =1;
        TimeUnit unit = TimeUnit.SECONDS;
        BlockingQueue<Runnable> workQueue = new ArrayBlockingQueue<>(100);
        ThreadFactory threadFactory = Executors.defaultThreadFactory();
        RejectedExecutionHandler handler = new ThreadPoolExecutor.AbortPolicy();
        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(corePoolSize,maximumPoolSize,
                keepAliveTime,unit,workQueue,threadFactory,handler);
        poolExecutor.execute(()->{
            for (int i = 0; i < 10; i++) {
                System.out.println(Thread.currentThread().getName());
            }
            System.out.println(workQueue.size());
        });
        poolExecutor.execute(()->{
            for (int i = 0; i < 100; i++) {
                System.out.println(Thread.currentThread().getName());
            }
        });
        poolExecutor.shutdown();
    }
}
