package org.chou.features;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/**
 * @author Axel
 * @version 1.0
 * @className FutureTaskDemo
 * @description TODO
 * @date 2022/7/2 11:23
 */
@Slf4j
public class FutureTaskDemo {
    public static void main(String[] args) {

        FutureTask<Integer> task = new FutureTask<>(new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                log.info("stat task 1");
                TimeUnit.SECONDS.sleep(2);
                return 1;
            }
        });
        task.run();


        FutureTask<Integer> task1 = new FutureTask<>(new Runnable() {
            @Override
            public void run(){
                try {
                    log.info("start task 2");
                    TimeUnit.SECONDS.sleep(3);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, 1);
        task1.run();
        try {
            Integer integer = null;
            while (task.isDone()){
                Integer integer2 = task1.get();
                Integer integer1 = task.get();
                integer = integer1 + integer2;
                break;
            }
            log.info("final result is {}",integer);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
    }
}
