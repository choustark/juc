package org.chou.threadpool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @ClassName ThreadPoolUse
 * @Description TODO
 * @Author Axel
 * @Date 2021/7/11 22:36
 * @Version 1.0
 */

public class ThreadPoolUse {
    public static void main(String[] args) {
        ExecutorService threadPool = Executors.newFixedThreadPool(4);
        for (int i = 0; i < 100; i++) {
            int finalI = i;
             threadPool.submit(new Runnable() {
                @Override
                public void run() {
                    System.out.println(finalI);
                }
            });
        }
    }
}
