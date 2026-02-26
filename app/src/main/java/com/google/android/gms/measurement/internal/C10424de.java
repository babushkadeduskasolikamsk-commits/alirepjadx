package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.de */
/* loaded from: classes5.dex */
public final class C10424de {

    /* renamed from: a */
    public final String f31581a;

    /* renamed from: b */
    public long f31582b;

    public /* synthetic */ C10424de(C10472ge c10472ge, String str, byte[] bArr) {
        this(c10472ge, str);
    }

    public C10424de(C10472ge c10472ge, String str) {
        Objects.requireNonNull(c10472ge);
        this.f31581a = str;
        this.f31582b = c10472ge.mo36891e().elapsedRealtime();
    }

    public /* synthetic */ C10424de(C10472ge c10472ge, byte[] bArr) {
        this(c10472ge, c10472ge.m36999N0().m37435l0());
    }
}
