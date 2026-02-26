package com.google.android.gms.measurement.internal;

import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.wd */
/* loaded from: classes5.dex */
public final class C10727wd implements InterfaceC10719w5 {

    /* renamed from: a */
    public final /* synthetic */ String f32300a;

    /* renamed from: b */
    public final /* synthetic */ C10520je f32301b;

    /* renamed from: c */
    public final /* synthetic */ C10472ge f32302c;

    public C10727wd(C10472ge c10472ge, String str, C10520je c10520je) {
        this.f32300a = str;
        this.f32301b = c10520je;
        Objects.requireNonNull(c10472ge);
        this.f32302c = c10472ge;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10719w5
    /* renamed from: a */
    public final void mo36938a(String str, int i11, Throwable th2, byte[] bArr, Map map) {
        this.f32302c.m37049v(this.f32300a, i11, th2, bArr, this.f32301b);
    }
}
