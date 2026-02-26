package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.g8 */
/* loaded from: classes5.dex */
public final class C9321g8 extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ C9355i8 f29064a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9321g8(C9355i8 c9355i8, Handler handler) {
        super(null);
        Objects.requireNonNull(c9355i8);
        this.f29064a = c9355i8;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z11) {
        this.f29064a.m35033d();
    }
}
