package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.k0 */
/* loaded from: classes.dex */
public final class ExecutorC2684k0 implements Executor {

    /* renamed from: a */
    public final Executor f9815a;

    /* renamed from: b */
    public final ArrayDeque f9816b;

    /* renamed from: c */
    public Runnable f9817c;

    /* renamed from: d */
    public final Object f9818d;

    public ExecutorC2684k0(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f9815a = executor;
        this.f9816b = new ArrayDeque();
        this.f9818d = new Object();
    }

    /* renamed from: b */
    public static final void m12906b(Runnable runnable, ExecutorC2684k0 executorC2684k0) {
        try {
            runnable.run();
        } finally {
            executorC2684k0.m12907d();
        }
    }

    /* renamed from: d */
    public final void m12907d() {
        synchronized (this.f9818d) {
            try {
                Object objPoll = this.f9816b.poll();
                Runnable runnable = (Runnable) objPoll;
                this.f9817c = runnable;
                if (objPoll != null) {
                    this.f9815a.execute(runnable);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        synchronized (this.f9818d) {
            try {
                this.f9816b.offer(new Runnable() { // from class: androidx.room.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ExecutorC2684k0.m12906b(command, this);
                    }
                });
                if (this.f9817c == null) {
                    m12907d();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
