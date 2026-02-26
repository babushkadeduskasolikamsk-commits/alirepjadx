package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.E0 */
/* loaded from: classes6.dex */
public final class C15585E0 {

    /* renamed from: a */
    public final ICommonExecutor f46036a;

    /* renamed from: b */
    public final C16568s0 f46037b;

    /* renamed from: c */
    public final C16382ke f46038c;

    /* renamed from: d */
    public final C16457ne f46039d;

    public C15585E0(ICommonExecutor iCommonExecutor, C16568s0 c16568s0, C16382ke c16382ke, C16457ne c16457ne) {
        this.f46036a = iCommonExecutor;
        this.f46037b = c16568s0;
        this.f46038c = c16382ke;
        this.f46039d = c16457ne;
    }

    /* renamed from: a */
    public static final InterfaceC15520Ba m53760a(C15585E0 c15585e0) {
        c15585e0.f46037b.getClass();
        C16543r0 c16543r0 = C16543r0.f48449f;
        Intrinsics.checkNotNull(c16543r0);
        C16080Yb c16080YbMo55421h = c16543r0.m55300i().mo55421h();
        Intrinsics.checkNotNull(c16080YbMo55421h);
        return c16080YbMo55421h.f47137a;
    }

    public C15585E0(ICommonExecutor iCommonExecutor) {
        this(iCommonExecutor, new C16568s0());
    }

    public C15585E0(ICommonExecutor iCommonExecutor, C16568s0 c16568s0) {
        this(iCommonExecutor, c16568s0, new C16382ke(c16568s0), new C16457ne());
    }
}
