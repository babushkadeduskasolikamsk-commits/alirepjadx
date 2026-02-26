package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.u8 */
/* loaded from: classes5.dex */
public final class C10690u8 extends AbstractC10697v {

    /* renamed from: e */
    public final /* synthetic */ C10580na f32209e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10690u8(C10580na c10580na, InterfaceC10514j8 interfaceC10514j8) {
        super(interfaceC10514j8);
        Objects.requireNonNull(c10580na);
        this.f32209e = c10580na;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10697v
    /* renamed from: a */
    public final void mo36848a() {
        final C10580na c10580naM36873B = this.f32209e.f31753a.m36873B();
        Objects.requireNonNull(c10580naM36873B);
        new Thread(new Runnable() { // from class: com.google.android.gms.measurement.internal.t8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                c10580naM36873B.m37319t0();
            }
        }).start();
    }
}
