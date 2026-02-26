package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* renamed from: com.google.android.gms.internal.auth.n */
/* loaded from: classes5.dex */
public final class C9049n extends ContentObserver {
    public C9049n(Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z11) {
        AbstractC9054o.f28678e.set(true);
    }
}
