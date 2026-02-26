package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;
import q00.BinderC20341b;

/* renamed from: com.google.android.gms.internal.measurement.z2 */
/* loaded from: classes5.dex */
public final class C9632z2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ String f29479e;

    /* renamed from: f */
    public final /* synthetic */ Object f29480f;

    /* renamed from: g */
    public final /* synthetic */ C9502r3 f29481g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9632z2(C9502r3 c9502r3, boolean z11, int i11, String str, Object obj, Object obj2, Object obj3) {
        super(c9502r3, false);
        this.f29479e = str;
        this.f29480f = obj;
        Objects.requireNonNull(c9502r3);
        this.f29481g = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29481g.m35495k())).logHealthData(5, this.f29479e, BinderC20341b.m65073D2(this.f29480f), BinderC20341b.m65073D2(null), BinderC20341b.m65073D2(null));
    }
}
