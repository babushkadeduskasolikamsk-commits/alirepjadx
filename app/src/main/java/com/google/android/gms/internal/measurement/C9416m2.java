package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.m2 */
/* loaded from: classes5.dex */
public final class C9416m2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ zzdf f29174e;

    /* renamed from: f */
    public final /* synthetic */ String f29175f;

    /* renamed from: g */
    public final /* synthetic */ String f29176g;

    /* renamed from: h */
    public final /* synthetic */ C9502r3 f29177h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9416m2(C9502r3 c9502r3, zzdf zzdfVar, String str, String str2) {
        super(c9502r3, true);
        this.f29174e = zzdfVar;
        this.f29175f = str;
        this.f29176g = str2;
        Objects.requireNonNull(c9502r3);
        this.f29177h = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29177h.m35495k())).setCurrentScreenByScionActivityInfo(this.f29174e, this.f29175f, this.f29176g, this.f29059a);
    }
}
