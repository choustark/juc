package org.chou.aqs;

import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/**
 * @author by Axel
 * @since 2025/5/24 23:25
 */
public class MySync extends AbstractQueuedSynchronizer {
    private static final long serialVersionUID = -2053979830375397559L;

    protected MySync() {
        super();
    }

    @Override
    protected boolean tryAcquire(int arg) {
        return super.tryAcquire(arg);
    }

    @Override
    protected boolean tryRelease(int arg) {
        return super.tryRelease(arg);
    }

    @Override
    protected int tryAcquireShared(int arg) {
        return super.tryAcquireShared(arg);
    }

    @Override
    protected boolean tryReleaseShared(int arg) {
        return super.tryReleaseShared(arg);
    }

    @Override
    protected boolean isHeldExclusively() {
        return super.isHeldExclusively();
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
