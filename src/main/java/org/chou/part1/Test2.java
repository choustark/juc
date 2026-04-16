package org.chou.part1;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/**
 * @ClassName Test2
 * @Description TODO
 * @Author Axel
 * @Date 2021/9/5 23:08
 * @Version 1.0
 */

@Slf4j
public class Test2 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        FutureTask<Integer> task = new FutureTask<>(new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                log.debug("running...");
                Thread.sleep(2000);
                return 100;
            }
        });
        Thread t1 = new Thread(task, "t1");
        t1.start();

        //阻塞主线程知道t1 线程运行完
        Integer result = task.get();
        log.debug("{}",result);
    }

}
