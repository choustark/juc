package org.chou.tool.count;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/**
 * CountDownLatch减计数 是一次性的，主要方法是await() 释放锁，
 * 等待其他线程完成任务后由其他线程使用countDown() 唤醒继续执行
 * @author by Axel
 * @since 2024/6/4 下午10:22
 */
@Slf4j(topic = "CountDownLatchTest01")
public class CountDownLatchTest01 {
    volatile List<Integer> list= new ArrayList<>();

    public int getSize(){
        return list.size();
    }

    public void add(int i){
        list.add(i);
    }

    public static void main(String[] args) {
        CountDownLatchTest01 test = new CountDownLatchTest01();
        CountDownLatch countDownLatch = new CountDownLatch(1);

        new Thread(() -> {
            log.info("thread t2 start...");
            if (test.getSize() !=5 ){
                try {
                    // 释放锁会让线程2去往容器中添加数据
                    countDownLatch.await();
                    log.info("thread t2 end...");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        },"t2").start();

        new Thread(() -> {
            log.info("thread t1 start...");
            for (int i = 0; i < 9; i++) {
                test.add(i);
                log.info("thread t1 add number：{}",i);
                if (test.getSize() == 5 ){
                    // 唤醒线程1
                    log.info("countDownLatch.await() is notify");
                    countDownLatch.countDown();
                }
            }
            log.info("thread t1 end...");
        },"t1").start();
    }
}
