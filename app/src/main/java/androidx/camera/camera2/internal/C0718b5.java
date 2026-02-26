package androidx.camera.camera2.internal;

import androidx.camera.core.AbstractC0967c1;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.camera.camera2.internal.b5 */
/* loaded from: classes3.dex */
public final class C0718b5 {

    /* renamed from: a */
    public final Executor f2669a;

    /* renamed from: b */
    public final AtomicInteger f2670b;

    public C0718b5(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f2669a = executor;
        this.f2670b = new AtomicInteger(0);
    }

    /* renamed from: d */
    public static final void m2734d(C0718b5 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int iDecrementAndGet = this$0.f2670b.decrementAndGet();
        if (iDecrementAndGet >= 0) {
            AbstractC0967c1.m3806a("VideoUsageControl", "decrementUsage: mVideoUsage = " + iDecrementAndGet);
            return;
        }
        AbstractC0967c1.m3817l("VideoUsageControl", "decrementUsage: mVideoUsage = " + iDecrementAndGet + ", which is less than 0!");
    }

    /* renamed from: g */
    public static final void m2735g(C0718b5 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AbstractC0967c1.m3806a("VideoUsageControl", "incrementUsage: mVideoUsage = " + this$0.f2670b.incrementAndGet());
    }

    /* renamed from: c */
    public final void m2736c() {
        this.f2669a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.z4
            @Override // java.lang.Runnable
            public final void run() {
                C0718b5.m2734d(this.f3281a);
            }
        });
    }

    /* renamed from: e */
    public final int m2737e() {
        return this.f2670b.get();
    }

    /* renamed from: f */
    public final void m2738f() {
        this.f2669a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.a5
            @Override // java.lang.Runnable
            public final void run() {
                C0718b5.m2735g(this.f2665a);
            }
        });
    }

    /* renamed from: h */
    public final void m2739h() {
        this.f2670b.set(0);
        AbstractC0967c1.m3806a("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }
}
