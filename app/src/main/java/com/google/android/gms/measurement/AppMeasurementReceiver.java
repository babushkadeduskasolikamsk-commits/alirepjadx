package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.C10576n6;
import com.google.android.gms.measurement.internal.InterfaceC10560m6;

/* loaded from: classes5.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements InterfaceC10560m6 {

    /* renamed from: c */
    public C10576n6 f31389c;

    @Override // com.google.android.gms.measurement.internal.InterfaceC10560m6
    /* renamed from: a */
    public void mo36678a(Context context, Intent intent) {
        WakefulBroadcastReceiver.m10247c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f31389c == null) {
            this.f31389c = new C10576n6(this);
        }
        this.f31389c.m37267a(context, intent);
    }
}
