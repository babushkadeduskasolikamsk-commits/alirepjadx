package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.appmetrica.analytics.impl.f */
/* loaded from: classes6.dex */
public final class C16242f {

    /* renamed from: g */
    public static final long f47629g = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: h */
    public static final String f47630h = "WatchDog-" + ThreadFactoryC16181cd.f47471a.incrementAndGet();

    /* renamed from: a */
    public final CopyOnWriteArrayList f47631a;

    /* renamed from: b */
    public final int f47632b;

    /* renamed from: c */
    public final Handler f47633c;

    /* renamed from: d */
    public final C16217e f47634d;

    /* renamed from: e */
    public final AtomicBoolean f47635e;

    /* renamed from: f */
    public final RunnableC16167c f47636f;

    public C16242f(C15984Ub c15984Ub, Integer num) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f47631a = copyOnWriteArrayList;
        this.f47633c = new Handler(Looper.getMainLooper());
        this.f47634d = new C16217e(this);
        this.f47635e = new AtomicBoolean();
        this.f47636f = new RunnableC16167c(this);
        copyOnWriteArrayList.add(c15984Ub);
        this.f47632b = m54778a(num);
    }

    /* renamed from: a */
    public static int m54778a(Integer num) {
        if (num != null && num.intValue() >= 5) {
            return num.intValue();
        }
        return 5;
    }
}
