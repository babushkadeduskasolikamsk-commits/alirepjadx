package com.google.android.gms.internal.measurement;

import android.content.Intent;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.d3 */
/* loaded from: classes5.dex */
public final class C9265d3 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ Intent f28982e;

    /* renamed from: f */
    public final /* synthetic */ C9502r3 f28983f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9265d3(C9502r3 c9502r3, Intent intent) {
        super(c9502r3, true);
        this.f28982e = intent;
        Objects.requireNonNull(c9502r3);
        this.f28983f = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f28983f.m35495k())).setSgtmDebugInfo(this.f28982e);
    }
}
