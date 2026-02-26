package com.aliexpress.service.utils.concurrent;

import com.aliexpress.service.utils.AbstractC8194m;
import java.util.Comparator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* loaded from: classes4.dex */
public class FixedSizePriorityBlockingQueue<E> extends PriorityBlockingQueue<E> {
    private final int capacity;

    public FixedSizePriorityBlockingQueue(int i11) {
        this(i11, null);
    }

    @Override // java.util.concurrent.PriorityBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(E e11) {
        if (size() > this.capacity) {
            poll();
        }
        return super.offer(e11);
    }

    @Override // java.util.concurrent.PriorityBlockingQueue, java.util.AbstractCollection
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

    public FixedSizePriorityBlockingQueue(int i11, Comparator<? super E> comparator) {
        super(i11, comparator);
        this.capacity = i11;
    }
}
