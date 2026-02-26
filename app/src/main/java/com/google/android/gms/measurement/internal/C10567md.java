package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;
import com.google.android.gms.internal.measurement.AbstractC9381k1;
import com.google.android.gms.internal.measurement.AbstractC9398l1;

/* renamed from: com.google.android.gms.measurement.internal.md */
/* loaded from: classes5.dex */
public final class C10567md extends AbstractC10647rd {

    /* renamed from: d */
    public final AlarmManager f31942d;

    /* renamed from: e */
    public AbstractC10697v f31943e;

    /* renamed from: f */
    public Integer f31944f;

    public C10567md(C10472ge c10472ge) {
        super(c10472ge);
        this.f31942d = (AlarmManager) this.f31753a.mo36890d().getSystemService("alarm");
    }

    /* renamed from: p */
    private final void m37253p() {
        JobScheduler jobScheduler = (JobScheduler) this.f31753a.mo36890d().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(m37254q());
        }
    }

    /* renamed from: q */
    private final int m37254q() {
        if (this.f31944f == null) {
            this.f31944f = Integer.valueOf("measurement".concat(String.valueOf(this.f31753a.mo36890d().getPackageName())).hashCode());
        }
        return this.f31944f.intValue();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10647rd
    /* renamed from: l */
    public final boolean mo36860l() {
        AlarmManager alarmManager = this.f31942d;
        if (alarmManager != null) {
            alarmManager.cancel(m37258r());
        }
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        m37253p();
        return false;
    }

    /* renamed from: m */
    public final void m37255m(long j11) {
        m37471j();
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.mo36889c();
        Context contextMo36890d = c10433e7.mo36890d();
        if (!C10616pe.m37400j0(contextMo36890d)) {
            c10433e7.mo36887a().m37587v().m37556a("Receiver not registered/enabled");
        }
        if (!C10616pe.m37394E(contextMo36890d, false)) {
            c10433e7.mo36887a().m37587v().m37556a("Service not registered/enabled");
        }
        m37256n();
        c10433e7.mo36887a().m37588w().m37557b("Scheduling upload, millis", Long.valueOf(j11));
        long jElapsedRealtime = c10433e7.mo36891e().elapsedRealtime() + j11;
        c10433e7.m36904w();
        if (j11 < Math.max(0L, ((Long) AbstractC10734x4.f32344M.m37656b(null)).longValue()) && !m37257o().m37595c()) {
            m37257o().m37594b(j11);
        }
        c10433e7.mo36889c();
        if (Build.VERSION.SDK_INT < 24) {
            AlarmManager alarmManager = this.f31942d;
            if (alarmManager != null) {
                c10433e7.m36904w();
                alarmManager.setInexactRepeating(2, jElapsedRealtime, Math.max(((Long) AbstractC10734x4.f32334H.m37656b(null)).longValue(), j11), m37258r());
                return;
            }
            return;
        }
        Context contextMo36890d2 = c10433e7.mo36890d();
        ComponentName componentName = new ComponentName(contextMo36890d2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iM37254q = m37254q();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        AbstractC9398l1.m35134a(contextMo36890d2, new JobInfo.Builder(iM37254q, componentName).setMinimumLatency(j11).setOverrideDeadline(j11 + j11).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }

    /* renamed from: n */
    public final void m37256n() {
        m37471j();
        this.f31753a.mo36887a().m37588w().m37556a("Unscheduling upload");
        AlarmManager alarmManager = this.f31942d;
        if (alarmManager != null) {
            alarmManager.cancel(m37258r());
        }
        m37257o().m37596d();
        if (Build.VERSION.SDK_INT >= 24) {
            m37253p();
        }
    }

    /* renamed from: o */
    public final AbstractC10697v m37257o() {
        if (this.f31943e == null) {
            this.f31943e = new C10551ld(this, this.f31991b.m37018f0());
        }
        return this.f31943e;
    }

    /* renamed from: r */
    public final PendingIntent m37258r() {
        Context contextMo36890d = this.f31753a.mo36890d();
        return PendingIntent.getBroadcast(contextMo36890d, 0, new Intent().setClassName(contextMo36890d, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), AbstractC9381k1.f29138a);
    }
}
