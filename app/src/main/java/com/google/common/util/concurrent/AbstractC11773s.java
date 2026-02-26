package com.google.common.util.concurrent;

import java.util.concurrent.locks.LockSupport;

/* renamed from: com.google.common.util.concurrent.s */
/* loaded from: classes5.dex */
public abstract class AbstractC11773s {
    /* renamed from: a */
    public static void m41929a(Object obj, long j11) {
        LockSupport.parkNanos(obj, Math.min(j11, 2147483647999999999L));
    }
}
