package org.chou.tool.count;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.CountDownLatch;

/**
 * 测试类
 *
 * @author by Axel
 * @since 2024/6/4 下午9:31
 */
@Slf4j(topic = "CountDownLatchTest")
public class CountDownLatchTest {
    public static void main(String[] args) {
        CountDownLatch countDownLatch = new CountDownLatch(2);
        MyThread t1 = new MyThread("t1", countDownLatch);
        MyThread t2 = new MyThread("t2", countDownLatch);
        t1.start();
        t2.start();
        log.info("Waiting for t1 thread and t2 thread to finish");
        try {
            countDownLatch.await();
        } catch (Exception e) {
            e.printStackTrace();
        }
        log.info(String.format("%s continue", Thread.currentThread().getName()));
    }

}
