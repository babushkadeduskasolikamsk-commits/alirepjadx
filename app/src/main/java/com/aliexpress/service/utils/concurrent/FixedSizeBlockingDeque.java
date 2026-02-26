package com.aliexpress.service.utils.concurrent;

import com.aliexpress.service.utils.AbstractC8194m;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes4.dex */
public class FixedSizeBlockingDeque<E> extends LinkedBlockingDeque<E> {
    public static final String SEPERATOR_1 = ";";
    public static final String SEPERATOR_2 = ",";
    private final int capacity;
    private String seperator;

    public FixedSizeBlockingDeque(int i11) {
        this(i11, SEPERATOR_1);
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
    public boolean offer(E e11) {
        if (size() >= this.capacity) {
            poll();
        }
        return super.offer(e11);
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque(this);
        while (true) {
            Object objPollLast = linkedBlockingDeque.pollLast();
            if (objPollLast == null) {
                break;
            }
            sb2.append(this.seperator + objPollLast.toString());
        }
        String string = sb2.toString();
        return (AbstractC8194m.m30886g(string) && string.startsWith(this.seperator)) ? string.substring(1) : string;
    }

    public FixedSizeBlockingDeque(int i11, String str) {
        super(i11);
        this.capacity = i11;
        this.seperator = str;
    }
}
