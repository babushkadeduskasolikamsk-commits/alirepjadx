package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.n8 */
/* loaded from: classes5.dex */
public final class C9439n8 extends ContentObserver {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9439n8(C9473p8 c9473p8, Handler handler) {
        super(null);
        Objects.requireNonNull(c9473p8);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z11) {
        AbstractC9288e9.m34892c();
    }
}
