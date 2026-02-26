package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.google.android.gms.measurement.internal.C10726wc;
import com.google.android.gms.measurement.internal.InterfaceC10662sc;

@TargetApi(24)
/* loaded from: classes5.dex */
public final class AppMeasurementJobService extends JobService implements InterfaceC10662sc {

    /* renamed from: a */
    public C10726wc f31388a;

    @Override // com.google.android.gms.measurement.internal.InterfaceC10662sc
    /* renamed from: a */
    public final boolean mo36674a(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10662sc
    /* renamed from: b */
    public final void mo36675b(Intent intent) {
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10662sc
    /* renamed from: c */
    public final void mo36676c(JobParameters jobParameters, boolean z11) {
        jobFinished(jobParameters, false);
    }

    /* renamed from: d */
    public final C10726wc m36677d() {
        if (this.f31388a == null) {
            this.f31388a = new C10726wc(this);
        }
        return this.f31388a;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m36677d().m37668a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        m36677d().m37669b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        m36677d();
        C10726wc.m37666i(intent);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        m36677d().m37672e(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m36677d();
        C10726wc.m37667j(intent);
        return true;
    }
}
