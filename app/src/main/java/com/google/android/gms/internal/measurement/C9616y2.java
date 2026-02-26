package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.y2 */
/* loaded from: classes.dex */
public final class C9616y2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ String f29460e;

    /* renamed from: f */
    public final /* synthetic */ String f29461f;

    /* renamed from: g */
    public final /* synthetic */ boolean f29462g;

    /* renamed from: h */
    public final /* synthetic */ BinderC9500r1 f29463h;

    /* renamed from: i */
    public final /* synthetic */ C9502r3 f29464i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9616y2(C9502r3 c9502r3, String str, String str2, boolean z11, BinderC9500r1 binderC9500r1) {
        super(c9502r3, true);
        this.f29460e = str;
        this.f29461f = str2;
        this.f29462g = z11;
        this.f29463h = binderC9500r1;
        Objects.requireNonNull(c9502r3);
        this.f29464i = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29464i.m35495k())).getUserProperties(this.f29460e, this.f29461f, this.f29462g, this.f29463h);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: b */
    public final void mo34742b() {
        this.f29463h.mo35477a(null);
    }
}
