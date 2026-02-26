package com.p130vk.api.sdk.utils;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.utils.j */
/* loaded from: classes5.dex */
public final class C13373j {

    /* renamed from: a */
    public static final C13373j f39822a = new C13373j();

    /* renamed from: b */
    public static final ReentrantLock f39823b;

    /* renamed from: c */
    public static final Condition f39824c;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f39823b = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "locker.newCondition()");
        f39824c = conditionNewCondition;
    }

    /* renamed from: a */
    public final void m47793a() {
        try {
            ReentrantLock reentrantLock = f39823b;
            reentrantLock.lock();
            try {
                f39824c.await();
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        } catch (InterruptedException unused) {
        }
    }

    /* renamed from: b */
    public final void m47794b() {
        ReentrantLock reentrantLock = f39823b;
        reentrantLock.lock();
        try {
            f39824c.signalAll();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
