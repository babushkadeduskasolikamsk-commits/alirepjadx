package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.internal.mlkit_common.AbstractExecutorServiceC9936u;
import d00.AbstractC13910m;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.mlkit.common.sdkinternal.h */
/* loaded from: classes.dex */
public class C12463h extends AbstractExecutorServiceC9936u {

    /* renamed from: b */
    public static final ThreadLocal f37443b = new ThreadLocal();

    /* renamed from: a */
    public final ThreadPoolExecutor f37444a;

    public C12463h() {
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.google.mlkit.common.sdkinternal.q
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return threadFactoryDefaultThreadFactory.newThread(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        C12463h.m44896e(runnable);
                    }
                });
            }
        });
        this.f37444a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* renamed from: e */
    public static /* synthetic */ void m44896e(Runnable runnable) {
        f37443b.set(new ArrayDeque());
        runnable.run();
    }

    /* renamed from: f */
    public static void m44897f(Deque deque, Runnable runnable) {
        AbstractC13910m.m49335l(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9750h
    /* renamed from: a */
    public final /* synthetic */ Object mo36343a() {
        return this.f37444a;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractExecutorServiceC9936u
    /* renamed from: b */
    public final ExecutorService mo36408b() {
        return this.f37444a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        Deque deque = (Deque) f37443b.get();
        if (deque == null || deque.size() > 1) {
            this.f37444a.execute(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.r
                @Override // java.lang.Runnable
                public final void run() {
                    C12463h.m44897f((Deque) C12463h.f37443b.get(), runnable);
                }
            });
        } else {
            m44897f(deque, runnable);
        }
    }
}
