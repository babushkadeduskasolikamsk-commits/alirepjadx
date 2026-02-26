package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.i7 */
/* loaded from: classes5.dex */
public final class RunnableC10497i7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f31810a;

    /* renamed from: b */
    public final /* synthetic */ String f31811b;

    /* renamed from: c */
    public final /* synthetic */ String f31812c;

    /* renamed from: d */
    public final /* synthetic */ long f31813d;

    /* renamed from: e */
    public final /* synthetic */ BinderC10466g8 f31814e;

    public RunnableC10497i7(BinderC10466g8 binderC10466g8, String str, String str2, String str3, long j11) {
        this.f31810a = str;
        this.f31811b = str2;
        this.f31812c = str3;
        this.f31813d = j11;
        Objects.requireNonNull(binderC10466g8);
        this.f31814e = binderC10466g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f31810a;
        if (str == null) {
            BinderC10466g8 binderC10466g8 = this.f31814e;
            binderC10466g8.m36950I2().m37044s0(this.f31811b, null);
        } else {
            C10724wa c10724wa = new C10724wa(this.f31812c, str, this.f31813d);
            BinderC10466g8 binderC10466g82 = this.f31814e;
            binderC10466g82.m36950I2().m37044s0(this.f31811b, c10724wa);
        }
    }
}
