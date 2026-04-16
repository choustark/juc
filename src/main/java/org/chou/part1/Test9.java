package org.chou.part1;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Axel
 * @version 1.0
 * @className Test9
 * @description 两阶段终止模式
 * @date 2021/12/19 11:45
 */

@Slf4j(topic = "c.Test9")
public class Test9 {
    public static void main(String[] args) {
        TwoPhaseTerminate phaseTerminate = new TwoPhaseTerminate();
        phaseTerminate.start();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        phaseTerminate.stop();
    }
}

@Slf4j
class TwoPhaseTerminate{
    private Thread monitor;

    public void start(){
        monitor = new Thread(()->{
            while (true){
                if(Thread.currentThread().isInterrupted()){
                    log.debug("线程被打断需要料理后事...");
                    break;
                }
                try {
                    Thread.sleep(1000); // 睡眠是被打断 会清除打断标记
                    // 执行监控记录
                    log.debug("执行监控记录"); // 监控记录时被打断
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    monitor.interrupt();
                }
            }
        },"t1");
        monitor.start();
    }
    public void stop(){
        monitor.interrupt();
    }
}
