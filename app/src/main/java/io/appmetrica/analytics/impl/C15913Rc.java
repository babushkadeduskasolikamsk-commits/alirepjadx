package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.Rc */
/* loaded from: classes6.dex */
public final class C15913Rc {

    /* renamed from: a */
    public final ICommonExecutor f46780a;

    /* renamed from: b */
    public final C16568s0 f46781b;

    /* renamed from: c */
    public final C15794Mc f46782c;

    /* renamed from: d */
    public final C16057Xc f46783d;

    public C15913Rc(ICommonExecutor iCommonExecutor, C16568s0 c16568s0, C15794Mc c15794Mc, C16057Xc c16057Xc) {
        this.f46780a = iCommonExecutor;
        this.f46781b = c16568s0;
        this.f46782c = c15794Mc;
        this.f46783d = c16057Xc;
    }

    public C15913Rc(ICommonExecutor iCommonExecutor, C16568s0 c16568s0) {
        this(iCommonExecutor, c16568s0, new C15794Mc(c16568s0), new C16057Xc());
    }
}
