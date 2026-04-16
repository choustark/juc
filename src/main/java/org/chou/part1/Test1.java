package org.chou.part1;

import lombok.extern.slf4j.Slf4j;

/**
 * @ClassName Test1
 * @Description TODO
 * @Author Axel
 * @Date 2021/5/23 19:25
 * @Version 1.0
 */
@Slf4j
public class Test1 {
    public static void main(String[] args) {
        ThreadStartAndRunDemo demo = new ThreadStartAndRunDemo();
        demo.start();

    }
}

@Slf4j
class ThreadStartAndRunDemo extends Thread{

    @Override
    public void run() {
        log.debug(this.getState().name());
        super.run();
        log.debug("do something");
    }
}
