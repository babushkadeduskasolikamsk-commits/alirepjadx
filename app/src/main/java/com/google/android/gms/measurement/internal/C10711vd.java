package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.vd */
/* loaded from: classes5.dex */
public final class C10711vd implements InterfaceC10719w5 {

    /* renamed from: a */
    public final /* synthetic */ String f32262a;

    /* renamed from: b */
    public final /* synthetic */ List f32263b;

    /* renamed from: c */
    public final /* synthetic */ C10472ge f32264c;

    public C10711vd(C10472ge c10472ge, String str, List list) {
        this.f32262a = str;
        this.f32263b = list;
        Objects.requireNonNull(c10472ge);
        this.f32264c = c10472ge;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10719w5
    /* renamed from: a */
    public final void mo36938a(String str, int i11, Throwable th2, byte[] bArr, Map map) {
        this.f32264c.m37056z(true, i11, th2, bArr, this.f32262a, this.f32263b);
    }
}
