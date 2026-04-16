package org.chou.wn;

import java.util.concurrent.TimeUnit;

/**
 * @author Axel
 * @version 1.0
 * @className ReplacePrint
 * @description 多线程条件下同步模式交替输出
 * @date 2022/5/29 11:54
 */

public class ReplacePrint {
    public static void main(String[] args) {
        AsyncReplacePrint asyncReplacePrint = new AsyncReplacePrint(1, 5);
        new Thread(() -> {
            asyncReplacePrint.print("a", 1, 2);
        }, "t1").start();
        new Thread(() -> {
            asyncReplacePrint.print("b", 2, 3);
        }, "t2").start();
        new Thread(() -> {
            asyncReplacePrint.print("c", 3, 1);
        }, "t3").start();

        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}

class AsyncReplacePrint {
    // 标识那个线程输出
    public int flag;
    // abc 一组数据输出数据格式
    public int loopCount;

    public AsyncReplacePrint(int flag, int loopCount) {
        this.flag = flag;
        this.loopCount = loopCount;
    }

    /**
     * 多线程环境中使用wait()/notify() 交替打印 abc
     * @param printStr  需要打印的字符
     * @param waitFlag  需要等待的线程标识
     * @param nextFlag   下一个需要打印的线程标识
     */
    public void print(String printStr, int waitFlag, int nextFlag) {
        for (int i = 0; i < loopCount; i++) {
            synchronized (this) {
                while (this.flag != waitFlag) {
                    try {
                        this.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                System.out.println(printStr);
                flag = nextFlag;
                this.notifyAll();
            }
        }
    }


}
