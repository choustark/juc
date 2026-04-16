package org.chou.tool.cyclic;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

/**
 * @author by Axel
 * @since 2024/6/4 下午11:27
 */

@Slf4j(topic = "myThread01")
public class MyThread extends Thread{

    private CyclicBarrier cyclicBarrier;

    public MyThread(String name,CyclicBarrier cyclicBarrier) {
        super(name);
        this.cyclicBarrier = cyclicBarrier;
    }


    public void run() {
        log.info(String.format("%s is going to await",Thread.currentThread().getName()));
        try {
            cyclicBarrier.await();
            log.info(String.format("%s continue",Thread.currentThread().getName()));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }


}
