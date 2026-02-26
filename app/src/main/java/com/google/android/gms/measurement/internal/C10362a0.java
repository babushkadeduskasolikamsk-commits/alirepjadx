package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.measurement.internal.a0 */
/* loaded from: classes.dex */
public final class C10362a0 {

    /* renamed from: a */
    public final String f31396a;

    /* renamed from: b */
    public final String f31397b;

    /* renamed from: c */
    public final long f31398c;

    /* renamed from: d */
    public final long f31399d;

    /* renamed from: e */
    public final long f31400e;

    /* renamed from: f */
    public final long f31401f;

    /* renamed from: g */
    public final long f31402g;

    /* renamed from: h */
    public final Long f31403h;

    /* renamed from: i */
    public final Long f31404i;

    /* renamed from: j */
    public final Long f31405j;

    /* renamed from: k */
    public final Boolean f31406k;

    public C10362a0(String str, String str2, long j11, long j12, long j13, long j14, long j15, Long l11, Long l12, Long l13, Boolean bool) {
        AbstractC13910m.m49329f(str);
        AbstractC13910m.m49329f(str2);
        AbstractC13910m.m49324a(j11 >= 0);
        AbstractC13910m.m49324a(j12 >= 0);
        AbstractC13910m.m49324a(j13 >= 0);
        AbstractC13910m.m49324a(j15 >= 0);
        this.f31396a = str;
        this.f31397b = str2;
        this.f31398c = j11;
        this.f31399d = j12;
        this.f31400e = j13;
        this.f31401f = j14;
        this.f31402g = j15;
        this.f31403h = l11;
        this.f31404i = l12;
        this.f31405j = l13;
        this.f31406k = bool;
    }

    /* renamed from: a */
    public final C10362a0 m36682a(long j11) {
        return new C10362a0(this.f31396a, this.f31397b, this.f31398c, this.f31399d, this.f31400e, j11, this.f31402g, this.f31403h, this.f31404i, this.f31405j, this.f31406k);
    }

    /* renamed from: b */
    public final C10362a0 m36683b(long j11, long j12) {
        return new C10362a0(this.f31396a, this.f31397b, this.f31398c, this.f31399d, this.f31400e, this.f31401f, j11, Long.valueOf(j12), this.f31404i, this.f31405j, this.f31406k);
    }

    /* renamed from: c */
    public final C10362a0 m36684c(Long l11, Long l12, Boolean bool) {
        return new C10362a0(this.f31396a, this.f31397b, this.f31398c, this.f31399d, this.f31400e, this.f31401f, this.f31402g, this.f31403h, l11, l12, bool);
    }
}
