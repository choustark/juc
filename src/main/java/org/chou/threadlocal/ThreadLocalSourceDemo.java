package org.chou.threadlocal;

import java.util.UUID;

/**
 * @author Axel
 * @version 1.0
 * @className ThreadLocalSourceDemo
 * @description TODO
 * @date 2022/4/16 22:10
 */

/*@Slf4j*/
public class ThreadLocalSourceDemo {

    private static final ThreadLocal<TxContext> local = ThreadLocal.withInitial(TxContext::new);

    public static void main(String[] args) {
        TxContext tx1 = new TxContext(UUID.randomUUID().toString().replace("-",""),"lll");
        local.set(tx1);

        TxContext txContext = new TxContext(UUID.randomUUID().toString().replace("-", ""), "kkk");
        local.set(txContext);
    }

}
