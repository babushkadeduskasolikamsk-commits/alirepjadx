package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;

/* renamed from: io.appmetrica.analytics.impl.G2 */
/* loaded from: classes6.dex */
public final class RunnableC15637G2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f46133a;

    /* renamed from: b */
    public final /* synthetic */ Intent f46134b;

    /* renamed from: c */
    public final /* synthetic */ C15662H2 f46135c;

    public RunnableC15637G2(C15662H2 c15662h2, Context context, Intent intent) {
        this.f46135c = c15662h2;
        this.f46133a = context;
        this.f46134b = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46135c.f46181a.consume(this.f46133a, this.f46134b);
    }
}
