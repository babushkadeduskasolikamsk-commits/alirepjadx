package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.C10726wc;
import com.google.android.gms.measurement.internal.InterfaceC10662sc;

/* loaded from: classes5.dex */
public final class AppMeasurementService extends Service implements InterfaceC10662sc {

    /* renamed from: a */
    public C10726wc f31390a;

    /* renamed from: d */
    private final C10726wc m36679d() {
        if (this.f31390a == null) {
            this.f31390a = new C10726wc(this);
        }
        return this.f31390a;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10662sc
    /* renamed from: a */
    public final boolean mo36674a(int i11) {
        return stopSelfResult(i11);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10662sc
    /* renamed from: b */
    public final void mo36675b(Intent intent) {
        WakefulBroadcastReceiver.m10246b(intent);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10662sc
    /* renamed from: c */
    public final void mo36676c(JobParameters jobParameters, boolean z11) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return m36679d().m37671d(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m36679d().m37668a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        m36679d().m37669b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        m36679d();
        C10726wc.m37666i(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        m36679d().m37670c(intent, i11, i12);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m36679d();
        C10726wc.m37667j(intent);
        return true;
    }
}
