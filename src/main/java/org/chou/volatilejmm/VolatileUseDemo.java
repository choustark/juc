package org.chou.volatilejmm;

/**
 * @author Axel
 * @version 1.0
 * @className VolatileUseDemo
 * @description volatile 适用于开销较小的读操作，使用volatile的可见性减少上下文切换的开销，
 * 使用synchronized 保证原子性
 * @date 2022/4/14 22:11
 */

public class VolatileUseDemo {

    public static void main(String[] args) {
        Counter counter = new Counter();
        int increment = counter.increment();
    }

    static class Counter{

        private volatile Integer count = 0;

        public Integer getCount(){
           return count;
        }

        public synchronized int increment(){
            return count++;
        }
    }

}
