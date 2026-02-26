package com.google.android.gms.internal.common;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.google.android.gms.internal.common.l */
/* loaded from: classes5.dex */
public class HandlerC9125l extends Handler {

    /* renamed from: a */
    public final Looper f28799a;

    public HandlerC9125l(Looper looper) {
        super(looper);
        this.f28799a = Looper.getMainLooper();
    }

    public HandlerC9125l(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f28799a = Looper.getMainLooper();
    }
}
