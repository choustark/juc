package org.chou.aqs;

/**
 * 计数器
 *
 * @author by Chou
 * @since 2025/6/1 12:58
 */
public class Counter {


    private int count;

    //private AtomicInteger  count1 = new AtomicInteger(0);

    public Counter() {
    }

    public Counter(int count) {
        this.count = count;
    }

    public /*synchronized*/ void increment() {
        count++;
        //count = count1.incrementAndGet();
    }

    public void reset() {
        count = 0;
    }

    public int getCount() {
        return count;
    }


    public void setCount(int count) {
        this.count = count;
    }
}
