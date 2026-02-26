package com.google.android.gms.internal.measurement;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.g3 */
/* loaded from: classes5.dex */
public abstract class AbstractRunnableC9316g3 implements Runnable {

    /* renamed from: a */
    public final long f29059a;

    /* renamed from: b */
    public final long f29060b;

    /* renamed from: c */
    public final boolean f29061c;

    /* renamed from: d */
    public final /* synthetic */ C9502r3 f29062d;

    public AbstractRunnableC9316g3(C9502r3 c9502r3, boolean z11) {
        Objects.requireNonNull(c9502r3);
        this.f29062d = c9502r3;
        this.f29059a = c9502r3.f29298b.currentTimeMillis();
        this.f29060b = c9502r3.f29298b.elapsedRealtime();
        this.f29061c = z11;
    }

    /* renamed from: a */
    public abstract void mo34741a();

    /* renamed from: b */
    public void mo34742b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f29062d.m35494j()) {
            mo34742b();
            return;
        }
        try {
            mo34741a();
        } catch (Exception e11) {
            this.f29062d.m35492h(e11, false, this.f29061c);
            mo34742b();
        }
    }
}
