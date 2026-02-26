package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.c8 */
/* loaded from: classes5.dex */
public final class C9253c8 extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ C9270d8 f28962a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9253c8(C9270d8 c9270d8, Handler handler) {
        super(null);
        Objects.requireNonNull(c9270d8);
        this.f28962a = c9270d8;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z11) {
        this.f28962a.m34869b().set(true);
    }
}
