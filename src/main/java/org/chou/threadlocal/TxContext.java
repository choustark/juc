package org.chou.threadlocal;

import lombok.Data;

/**
 * @author Axel
 * @version 1.0
 * @className TxContext
 * @description TODO
 * @date 2022/4/16 22:11
 */

@Data
public class TxContext {

    public TxContext(String txId, String txCode) {
        this.txId = txId;
        this.txCode = txCode;
    }

    public TxContext() {
    }

    private String txId;
    private String txCode;

    @Override
    public String toString() {
        return "TxContext{" +
                "txId='" + txId + '\'' +
                ", txCode='" + txCode + '\'' +
                '}';
    }
}
