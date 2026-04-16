package org.chou.casdemo;

import java.util.concurrent.CountDownLatch;

/**
 * @ClassName CasStudy
 * @Description cas 问题探究
 * @Author Axel
 * @Date 2021/7/10 20:14
 * @Version 1.0
 */

public class CasStudy {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(100);
        CalCount calCount = new CalCount();
        for (int i = 0; i <100 ; i++) {
            new Thread(()->{
                for (int j = 0; j < 100; j++) {
                    calCount.incr();
                }
                latch.countDown();
            }).start();
        }
        latch.await();
        System.out.printf("总数是：%d\n", calCount.count);
    }
}

class  CalCount{
    public int count = 0;
    public synchronized int incr(){
        return count ++;
    }
}


