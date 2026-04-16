package org.chou.part1;

import java.util.concurrent.TimeUnit;

/**
 * @author Axel
 * @version 1.0
 * @className ShareResource
 * @description 多线程下共享资源问题
 * @date 2022/3/23 22:52
 */

public class ShareResource {
    public static void main(String[] args) {
        Share s = new Share();
        for (int j = 0; j < 1000; j++) {
            new Thread(() -> {
                for (int i = 0; i < 10; i++) {
                    s.add();
                }
            }).start();
        }
        try { TimeUnit.MILLISECONDS.sleep(200); } catch (InterruptedException e) { e.printStackTrace(); }
        System.out.println(s.i);
    }
}
