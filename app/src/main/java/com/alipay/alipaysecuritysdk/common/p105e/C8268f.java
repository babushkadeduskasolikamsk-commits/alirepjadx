package com.alipay.alipaysecuritysdk.common.p105e;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.alipay.alipaysecuritysdk.common.e.f */
/* loaded from: classes.dex */
public final class C8268f {

    /* renamed from: a */
    private static volatile C8268f f25410a;

    /* renamed from: b */
    private ExecutorService f25411b;

    /* renamed from: c */
    private ExecutorService f25412c;

    private C8268f() {
        this.f25411b = null;
        this.f25412c = null;
        this.f25411b = Executors.newSingleThreadExecutor();
        this.f25412c = Executors.newFixedThreadPool(20);
    }

    /* renamed from: a */
    public static synchronized C8268f m31135a() {
        try {
            if (f25410a == null) {
                f25410a = new C8268f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f25410a;
    }

    /* renamed from: b */
    public final void m31137b(Runnable runnable) {
        this.f25412c.execute(runnable);
    }

    /* renamed from: a */
    public final void m31136a(Runnable runnable) {
        this.f25411b.execute(runnable);
    }
}
