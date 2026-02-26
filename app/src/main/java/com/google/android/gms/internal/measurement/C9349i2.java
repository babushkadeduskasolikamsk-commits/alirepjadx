package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;
import q00.BinderC20341b;

/* renamed from: com.google.android.gms.internal.measurement.i2 */
/* loaded from: classes5.dex */
public final class C9349i2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ String f29097e;

    /* renamed from: f */
    public final /* synthetic */ String f29098f;

    /* renamed from: g */
    public final /* synthetic */ Object f29099g;

    /* renamed from: h */
    public final /* synthetic */ boolean f29100h;

    /* renamed from: i */
    public final /* synthetic */ C9502r3 f29101i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9349i2(C9502r3 c9502r3, String str, String str2, Object obj, boolean z11) {
        super(c9502r3, true);
        this.f29097e = str;
        this.f29098f = str2;
        this.f29099g = obj;
        this.f29100h = z11;
        Objects.requireNonNull(c9502r3);
        this.f29101i = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29101i.m35495k())).setUserProperty(this.f29097e, this.f29098f, BinderC20341b.m65073D2(this.f29099g), this.f29100h, this.f29059a);
    }
}
