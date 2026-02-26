package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.gk */
/* loaded from: classes6.dex */
public final class C16288gk {

    /* renamed from: a */
    public final C16517q f47775a;

    /* renamed from: b */
    public final C16573s5 f47776b;

    /* renamed from: c */
    public final C16213dk f47777c;

    /* renamed from: d */
    public final C16263fk f47778d;

    /* renamed from: e */
    public final C16567s f47779e;

    /* renamed from: f */
    public final C16417m f47780f;

    public C16288gk(C16517q c16517q, ICommonExecutor iCommonExecutor, C16417m c16417m) {
        this(c16517q, c16417m, new C16573s5(iCommonExecutor), new C16567s());
    }

    public C16288gk(C16517q c16517q, C16417m c16417m, C16573s5 c16573s5, C16567s c16567s) {
        this.f47775a = c16517q;
        this.f47780f = c16417m;
        this.f47776b = c16573s5;
        this.f47779e = c16567s;
        this.f47777c = new C16213dk(this);
        this.f47778d = new C16263fk(this);
    }
}
