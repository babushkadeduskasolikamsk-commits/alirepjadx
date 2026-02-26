package com.google.firebase.crashlytics.internal.common;

import android.os.Looper;
import com.google.android.gms.tasks.Task;
import i10.InterfaceC15256c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;

/* renamed from: com.google.firebase.crashlytics.internal.common.u0 */
/* loaded from: classes.dex */
public abstract class AbstractC12024u0 {

    /* renamed from: a */
    public static final ExecutorService f36338a = AbstractC11994f0.m43204c("awaitEvenIfOnMainThread task continuation executor");

    /* renamed from: a */
    public static /* synthetic */ Object m43339a(CountDownLatch countDownLatch, Task task) {
        countDownLatch.countDown();
        return null;
    }

    /* renamed from: b */
    public static Object m43340b(Task task) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        task.mo37725i(f36338a, new InterfaceC15256c() { // from class: com.google.firebase.crashlytics.internal.common.t0
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task2) {
                return AbstractC12024u0.m43339a(countDownLatch, task2);
            }
        });
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS, TimeUnit.MILLISECONDS);
        } else {
            countDownLatch.await(4000L, TimeUnit.MILLISECONDS);
        }
        if (task.mo37733q()) {
            return task.mo37729m();
        }
        if (task.mo37731o()) {
            throw new CancellationException("Task is already canceled");
        }
        if (task.mo37732p()) {
            throw new IllegalStateException(task.mo37728l());
        }
        throw new TimeoutException();
    }

    /* renamed from: c */
    public static boolean m43341c(CountDownLatch countDownLatch, long j11, TimeUnit timeUnit) {
        boolean z11 = false;
        try {
            long nanos = timeUnit.toNanos(j11);
            while (true) {
                try {
                    break;
                } catch (InterruptedException unused) {
                    z11 = true;
                    nanos = (System.nanoTime() + nanos) - System.nanoTime();
                }
            }
            return countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
        } finally {
            if (z11) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
