package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ec */
/* loaded from: classes5.dex */
public final class RunnableC10438ec implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ServiceConnectionC10502ic f31648a;

    public RunnableC10438ec(ServiceConnectionC10502ic serviceConnectionC10502ic) {
        Objects.requireNonNull(serviceConnectionC10502ic);
        this.f31648a = serviceConnectionC10502ic;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f31648a.f31825c;
        C10433e7 c10433e7 = c10598oc.f31753a;
        Context contextMo36890d = c10433e7.mo36890d();
        c10433e7.mo36889c();
        c10598oc.m37353K(new ComponentName(contextMo36890d, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
