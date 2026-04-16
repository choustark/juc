package org.chou.features;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.*;

/**
 * @author Axel
 * @version 1.0
 * @className FutureTaskDemo2
 * @description TODO
 * @date 2022/7/2 17:58
 */

@Slf4j
public class FutureTaskDemo2 {
    private static BlockingQueue<Runnable> list = new LinkedBlockingDeque<>(1);
    private static final ThreadPoolExecutor executor = new ThreadPoolExecutor(1,1,200, TimeUnit.MILLISECONDS,list,Executors.defaultThreadFactory());

    public static void main(String[] args) {
        Future<Integer> future = executor.submit(new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                return 1;
            }
        });
        try {
            Integer integer = future.get();
            log.info(" future integer result {}",integer);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        Future<Integer> future1 = executor.submit(new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                TimeUnit.SECONDS.sleep(1);
                return 2;
            }
        });
        try {
            Integer integer = future1.get();
            TimeUnit.SECONDS.sleep(1);
            log.info(" future1 integer result {}",integer);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }


        executor.shutdown();
    }
}
