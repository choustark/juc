package org.chou.tool.cyclic;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

/**
 * CyclicBarrier加计数
 * 对于CyclicBarrier，假设有一家公司要全体员工进行团建活动，活动内容为翻越三个障碍物，
 * 每一个人翻越障碍物所用的时间是不一样的。但是公司要求所有人在翻越当前障碍物之后再开始翻越下一个障碍物，
 * 也就是所有人翻越第一个障碍物之后，才开始翻越第二个，以此类推。类比地，每一个员工都是一个“其他线程”。
 * 当所有人都翻越的所有的障碍物之后，程序才结束。而主线程可能早就结束了，这里我们不用管主线程。
 *
 * @author by Axel
 * @since 2024/6/4 下午10:43
 */
@Slf4j(topic = "cyclicBarrierTest")
public class CyclicBarrierTest {

    public static void main(String[] args) throws BrokenBarrierException, InterruptedException {
        CyclicBarrier cyclicBarrier = new CyclicBarrier(3, new Thread() {
            public void run() {
                log.info(String.format("%s is going to await------",Thread.currentThread().getName()));
            }
        });
        MyThread t1 = new MyThread("t1", cyclicBarrier);
        MyThread t2 = new MyThread("t2", cyclicBarrier);
        t1.start();
        t2.start();
        log.info(String.format("%s going to wait------",Thread.currentThread().getName()));
        cyclicBarrier.await();
        log.info(String.format("%s continue------",Thread.currentThread().getName()));
    }
}
