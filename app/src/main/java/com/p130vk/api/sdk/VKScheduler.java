package com.p130vk.api.sdk;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes5.dex */
public final class VKScheduler {

    /* renamed from: a */
    public static final VKScheduler f39631a = new VKScheduler();

    /* renamed from: b */
    public static final AtomicInteger f39632b = new AtomicInteger();

    /* renamed from: c */
    public static final Lazy f39633c = LazyKt.lazy(new Function0<Handler>() { // from class: com.vk.api.sdk.VKScheduler$handler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });

    /* renamed from: d */
    public static final Lazy f39634d = LazyKt.lazy(VKScheduler$networkExecutor$2.INSTANCE);

    /* renamed from: d */
    public static final void m47509d(Runnable runnable, long j11) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper()) && j11 == 0) {
            runnable.run();
        } else {
            f39631a.m47511b().postDelayed(runnable, j11);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m47510e(Runnable runnable, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        m47509d(runnable, j11);
    }

    /* renamed from: b */
    public final Handler m47511b() {
        return (Handler) f39633c.getValue();
    }

    /* renamed from: c */
    public final ExecutorService m47512c() {
        Object value = f39634d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-networkExecutor>(...)");
        return (ExecutorService) value;
    }
}
