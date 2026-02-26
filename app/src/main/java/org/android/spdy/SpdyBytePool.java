package org.android.spdy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

/* loaded from: classes6.dex */
public class SpdyBytePool {
    private static final int POOL_SIZE = 16;
    private static volatile SpdyBytePool gInstance;
    private static final Object lock = new Object();
    private ArrayList<Deque<SpdyByteArray>> bucks;

    private SpdyBytePool() {
        this.bucks = null;
        this.bucks = new ArrayList<>(16);
        for (int i11 = 0; i11 < 16; i11++) {
            this.bucks.add(null);
        }
    }

    public static SpdyBytePool getInstance() {
        if (gInstance == null) {
            synchronized (lock) {
                try {
                    if (gInstance == null) {
                        gInstance = new SpdyBytePool();
                    }
                } finally {
                }
            }
        }
        return gInstance;
    }

    public SpdyByteArray getSpdyByteArray(int i11) {
        int i12 = (i11 + 4095) & (-4096);
        int i13 = i12 > 0 ? i12 >> 12 : 0;
        SpdyByteArray spdyByteArrayPop = null;
        if (i13 < 16) {
            synchronized (lock) {
                try {
                    Deque<SpdyByteArray> deque = this.bucks.get(i13);
                    if (deque != null && deque.size() > 0) {
                        spdyByteArrayPop = deque.pop();
                    }
                } finally {
                }
            }
        }
        return spdyByteArrayPop == null ? new SpdyByteArray(i12) : spdyByteArrayPop;
    }

    public void recycle(SpdyByteArray spdyByteArray) {
        int i11 = spdyByteArray.length;
        int i12 = i11 > 0 ? i11 >> 12 : 0;
        if (i12 < 16) {
            synchronized (lock) {
                try {
                    Deque<SpdyByteArray> arrayDeque = this.bucks.get(i12);
                    if (arrayDeque == null) {
                        arrayDeque = new ArrayDeque<>(16);
                        this.bucks.set(i12, arrayDeque);
                    }
                    arrayDeque.push(spdyByteArray);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
