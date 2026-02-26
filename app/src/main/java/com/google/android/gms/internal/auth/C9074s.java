package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* renamed from: com.google.android.gms.internal.auth.s */
/* loaded from: classes5.dex */
public final class C9074s extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ C9079t f28714a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9074s(C9079t c9079t, Handler handler) {
        super(null);
        this.f28714a = c9079t;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z11) {
        this.f28714a.m34564e();
    }
}
