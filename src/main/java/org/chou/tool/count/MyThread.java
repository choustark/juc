package org.chou.tool.count;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.CountDownLatch;

/**
 * @author by Axel
 * @since 2024/6/4 下午9:50
 */
@Slf4j
public class MyThread extends Thread{

    private CountDownLatch countDownLatch;

    public MyThread(String name,CountDownLatch countDownLatch) {
        super(name);
        this.countDownLatch = countDownLatch;
    }

    public void run() {
        log.info(String.format("%s begin doSomething...", Thread.currentThread().getName()));
        try {
            Thread.sleep(1000);
        }catch (Exception e) {
            e.printStackTrace();
        }
        log.info(String.format("%s finished doSomething...", Thread.currentThread().getName()));
        countDownLatch.countDown();
    }
}
