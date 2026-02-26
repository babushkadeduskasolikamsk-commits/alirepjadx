package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.HashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.i9 */
/* loaded from: classes6.dex */
public final class C16327i9 {

    /* renamed from: a */
    public final C16582se f47891a;

    /* renamed from: b */
    public final C16741yn f47892b;

    /* renamed from: c */
    public final C16064Xj f47893c;

    /* renamed from: d */
    public final C15764L6 f47894d;

    /* renamed from: e */
    public final C15568D8 f47895e;

    /* renamed from: f */
    public final C15873Pj f47896f;

    /* renamed from: g */
    public final C16218e0 f47897g;

    /* renamed from: h */
    public final C15862P8 f47898h;

    /* renamed from: i */
    public final C16398l5 f47899i;

    /* renamed from: j */
    public final TimeProvider f47900j;

    /* renamed from: k */
    public final int f47901k;

    /* renamed from: l */
    public long f47902l;

    /* renamed from: m */
    public int f47903m;

    public C16327i9(C16582se c16582se, C16741yn c16741yn, C16064Xj c16064Xj, C15764L6 c15764l6, C16218e0 c16218e0, C15568D8 c15568d8, C15873Pj c15873Pj, int i11, C16398l5 c16398l5, C15862P8 c15862p8, SystemTimeProvider systemTimeProvider) {
        this.f47891a = c16582se;
        this.f47892b = c16741yn;
        this.f47893c = c16064Xj;
        this.f47894d = c15764l6;
        this.f47897g = c16218e0;
        this.f47895e = c15568d8;
        this.f47896f = c15873Pj;
        this.f47901k = i11;
        this.f47898h = c15862p8;
        this.f47900j = systemTimeProvider;
        this.f47899i = c16398l5;
        this.f47902l = c16582se.m55387h();
        this.f47903m = c16582se.m55386g();
    }

    /* renamed from: a */
    public final void m54955a(C15954T5 c15954t5, C16112Zj c16112Zj) {
        Map map = c15954t5.f46882p;
        C15873Pj c15873Pj = this.f47896f;
        c15873Pj.getClass();
        map.putAll(new HashMap(c15873Pj.f46690b));
        c15954t5.mo54271c(this.f47891a.m55390i());
        c15954t5.f46881o = Integer.valueOf(this.f47892b.m55599b());
        C16193d0 c16193d0M54723a = this.f47897g.m54723a();
        C15568D8 c15568d8 = this.f47895e;
        c15568d8.getClass();
        InterfaceC15543C8 interfaceC15543C8 = (InterfaceC15543C8) c15568d8.f45998b.m55208a(EnumC15935Sa.m54226a(c15954t5.f46870d));
        C15764L6 c15764l6 = this.f47894d;
        C16676w8 c16676w8Mo53704a = interfaceC15543C8.mo53704a(c15954t5);
        int i11 = c15954t5.f46870d;
        C15862P8 c15862p8 = this.f47898h;
        C16325i7 c16325i7 = new C16325i7(c15764l6.f46436g, c16112Zj, i11, c15862p8, c16676w8Mo53704a, (C15798Mg) c15764l6.f46437h.f47963l.m55468a(), c16193d0M54723a);
        Long lValueOf = Long.valueOf(c16112Zj.f47263a);
        EnumC16163bk enumC16163bk = c16112Zj.f47266d;
        Long lValueOf2 = Long.valueOf(c16112Zj.f47264b);
        EnumC15935Sa enumC15935SaM54226a = EnumC15935Sa.m54226a(c16325i7.f47887h.f46870d);
        long jOptLong = 0;
        if (!AbstractC16577s9.f48549f.contains(EnumC15935Sa.m54226a(i11))) {
            C16741yn c16741yn = c15862p8.f46658b;
            synchronized (c16741yn) {
                jOptLong = c16741yn.f48915a.m55623a().optLong("global_number", 0L);
            }
            c15862p8.f46658b.m55601b(1 + jOptLong);
        }
        c15764l6.m53978a(c15764l6.f46441l.fromModel(new C16250f7(lValueOf, enumC16163bk, lValueOf2, enumC15935SaM54226a, Long.valueOf(jOptLong), Long.valueOf(c16112Zj.f47265c), c16325i7.m54949a())));
        this.f47899i.f48082a.m54296g();
    }
}
