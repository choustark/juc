package org.chou.scheduled;

import lombok.extern.slf4j.Slf4j;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.LockSupport;

/**
 * @Author Chou
 * @Description TODO
 * @ClassName TimerTest
 * @Date 2023/9/20 22:58
 * @Version 1.0
 **/
@Slf4j
public class TimerTest {
    public static volatile int num = 0;
    public static void main(String[] args) {
        Thread mainThread = Thread.currentThread();
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                while (num<=10){
                    num++;
                    log.info(">>>>>>>" + num);
                }
                LockSupport.unpark(mainThread);
                log.info("num final result >>>> {}",num);
                timer.cancel();

            }
        }, 0,1000);
        LockSupport.park();
        log.info("num result >>>>>>> {}",num);
        log.info("process is ending ......");
    }
}
