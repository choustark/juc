package org.chou.wn;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.LockSupport;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @author Axel
 * @version 1.0
 * @className Wait_Notify
 * @description 线程间的等待与唤醒机制
 * @date 2022/5/1 22:03
 */

@Slf4j(topic = "Wait_Notify")
public class Wait_Notify {
    static Object monitor = new Object();
    static ReentrantLock lock = new ReentrantLock();
    static Condition condition = lock.newCondition();

    public static void main(String[] args) {
        // Wn();
        //lockUnlock();
        Thread t1 = new Thread(() -> {
            System.out.println("线程" + Thread.currentThread().getName() + "开始执行业务逻辑");
            // 让t2先唤醒，线程t1 在等待
            try {
                TimeUnit.SECONDS.sleep(4);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            LockSupport.park();
            System.out.println("线程" + Thread.currentThread().getName() + "线程被挂起后执行业务逻辑");
        }, "t1");
        t1.start();

        try { TimeUnit.MILLISECONDS.sleep(200); } catch (InterruptedException e) { e.printStackTrace(); }
        new Thread(()->{
            System.out.println("线程"+Thread.currentThread().getName()+"执行业务逻辑并唤醒线程t1");
            // 在线程2中唤醒
            LockSupport.unpark(t1);
            System.out.println("线程"+Thread.currentThread().getName()+"结束...");

        },"t2").start();

    }


    private static void lockUnlock() {
        new Thread(() -> {
            lock.lock();
            try {
                System.out.println("线程1为满足业务条件调用 wait(),进入等待状态....");
                condition.await();
                System.out.println("线程1被唤醒执行业务逻辑......");
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock.unlock();
            }

        }, "t1").start();

        new Thread(() -> {
            lock.lock();
            try {
                try {
                    TimeUnit.SECONDS.sleep(2);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("线程2执行业务逻辑准备数据,唤醒其他线程....");
                condition.signal();
            } catch (Exception e) {
                log.error(e.getMessage());
            } finally {
                lock.unlock();
            }

        }).start();
    }


    private static void Wn() {
        new Thread(() -> {
            synchronized (monitor) {
                System.out.println("线程1为满足业务条件调用 wait(),进入等待状态....");
                try {
                    monitor.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("线程1被唤醒执行业务逻辑......");
            }
        }, "t1").start();
        try {
            TimeUnit.MILLISECONDS.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        new Thread(() -> {
            synchronized (monitor) {
                try {
                    TimeUnit.SECONDS.sleep(3);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("线程2执行业务逻辑准备数据,唤醒其他线程....");
                monitor.notify();
            }
        }, "t2").start();
    }

}
