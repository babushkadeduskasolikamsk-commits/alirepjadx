package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.f3 */
/* loaded from: classes5.dex */
public final class C9299f3 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ Long f29035e;

    /* renamed from: f */
    public final /* synthetic */ String f29036f;

    /* renamed from: g */
    public final /* synthetic */ String f29037g;

    /* renamed from: h */
    public final /* synthetic */ Bundle f29038h;

    /* renamed from: i */
    public final /* synthetic */ boolean f29039i;

    /* renamed from: j */
    public final /* synthetic */ boolean f29040j;

    /* renamed from: k */
    public final /* synthetic */ C9502r3 f29041k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9299f3(C9502r3 c9502r3, Long l11, String str, String str2, Bundle bundle, boolean z11, boolean z12) {
        super(c9502r3, true);
        this.f29035e = l11;
        this.f29036f = str;
        this.f29037g = str2;
        this.f29038h = bundle;
        this.f29039i = z11;
        this.f29040j = z12;
        Objects.requireNonNull(c9502r3);
        this.f29041k = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        Long l11 = this.f29035e;
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29041k.m35495k())).logEvent(this.f29036f, this.f29037g, this.f29038h, this.f29039i, this.f29040j, l11 == null ? this.f29059a : l11.longValue());
    }
}
