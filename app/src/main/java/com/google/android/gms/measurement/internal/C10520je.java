package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.C9556u6;
import java.util.Map;

/* renamed from: com.google.android.gms.measurement.internal.je */
/* loaded from: classes5.dex */
public final class C10520je {

    /* renamed from: a */
    public final long f31856a;

    /* renamed from: b */
    public final C9556u6 f31857b;

    /* renamed from: c */
    public final String f31858c;

    /* renamed from: d */
    public final Map f31859d;

    /* renamed from: e */
    public final zzlr f31860e;

    /* renamed from: f */
    public final long f31861f;

    /* renamed from: g */
    public final long f31862g;

    /* renamed from: h */
    public final long f31863h;

    /* renamed from: i */
    public final int f31864i;

    public /* synthetic */ C10520je(long j11, C9556u6 c9556u6, String str, Map map, zzlr zzlrVar, long j12, long j13, long j14, int i11, byte[] bArr) {
        this.f31856a = j11;
        this.f31857b = c9556u6;
        this.f31858c = str;
        this.f31859d = map;
        this.f31860e = zzlrVar;
        this.f31861f = j12;
        this.f31862g = j13;
        this.f31863h = j14;
        this.f31864i = i11;
    }

    /* renamed from: a */
    public final C10663sd m37121a() {
        return new C10663sd(this.f31858c, this.f31859d, this.f31860e, null);
    }

    /* renamed from: b */
    public final zzol m37122b() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f31859d.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        long j11 = this.f31856a;
        C9556u6 c9556u6 = this.f31857b;
        String str = this.f31858c;
        zzlr zzlrVar = this.f31860e;
        return new zzol(j11, c9556u6.m35036b(), str, bundle, zzlrVar.zza(), this.f31862g, "");
    }

    /* renamed from: c */
    public final long m37123c() {
        return this.f31856a;
    }

    /* renamed from: d */
    public final C9556u6 m37124d() {
        return this.f31857b;
    }

    /* renamed from: e */
    public final String m37125e() {
        return this.f31858c;
    }

    /* renamed from: f */
    public final zzlr m37126f() {
        return this.f31860e;
    }

    /* renamed from: g */
    public final long m37127g() {
        return this.f31861f;
    }

    /* renamed from: h */
    public final long m37128h() {
        return this.f31863h;
    }

    /* renamed from: i */
    public final int m37129i() {
        return this.f31864i;
    }
}
