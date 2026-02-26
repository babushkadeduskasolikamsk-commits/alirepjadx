package com.aliexpress.service.utils.concurrent;

import com.aliexpress.service.utils.AbstractC8194m;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public class FixedSizeBlockingQueue<E> extends LinkedBlockingQueue<E> {
    private final int capacity;

    public FixedSizeBlockingQueue(int i11) {
        super(i11);
        this.capacity = i11;
    }

    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(E e11) {
        if (size() > this.capacity) {
            poll();
        }
        return super.offer(e11);
    }

    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(this);
        while (true) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                break;
            }
            sb2.append("," + objPoll.toString());
        }
        String string = sb2.toString();
        return (AbstractC8194m.m30886g(string) && string.startsWith(",")) ? string.substring(1) : string;
    }
}
