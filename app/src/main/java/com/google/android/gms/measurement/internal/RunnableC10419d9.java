package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.d9 */
/* loaded from: classes5.dex */
public final class RunnableC10419d9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f31561a;

    /* renamed from: b */
    public final /* synthetic */ String f31562b;

    /* renamed from: c */
    public final /* synthetic */ long f31563c;

    /* renamed from: d */
    public final /* synthetic */ Bundle f31564d;

    /* renamed from: e */
    public final /* synthetic */ boolean f31565e;

    /* renamed from: f */
    public final /* synthetic */ boolean f31566f;

    /* renamed from: g */
    public final /* synthetic */ boolean f31567g;

    /* renamed from: h */
    public final /* synthetic */ String f31568h;

    /* renamed from: i */
    public final /* synthetic */ C10580na f31569i;

    public RunnableC10419d9(C10580na c10580na, String str, String str2, long j11, Bundle bundle, boolean z11, boolean z12, boolean z13, String str3) {
        this.f31561a = str;
        this.f31562b = str2;
        this.f31563c = j11;
        this.f31564d = bundle;
        this.f31565e = z11;
        this.f31566f = z12;
        this.f31567g = z13;
        this.f31568h = str3;
        Objects.requireNonNull(c10580na);
        this.f31569i = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f31569i.m37322v(this.f31561a, this.f31562b, this.f31563c, this.f31564d, this.f31565e, this.f31566f, this.f31567g, this.f31568h);
    }
}
