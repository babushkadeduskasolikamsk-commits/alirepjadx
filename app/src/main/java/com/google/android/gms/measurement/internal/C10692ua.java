package com.google.android.gms.measurement.internal;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.Build;
import android.os.PersistableBundle;
import com.google.android.gms.internal.measurement.zzin;
import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.measurement.internal.ua */
/* loaded from: classes.dex */
public final class C10692ua extends AbstractC10367a5 {

    /* renamed from: c */
    public JobScheduler f32214c;

    public C10692ua(C10433e7 c10433e7) {
        super(c10433e7);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10367a5
    /* renamed from: m */
    public final boolean mo36689m() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10367a5
    /* renamed from: n */
    public final void mo36690n() {
        this.f32214c = (JobScheduler) this.f31753a.mo36890d().getSystemService("jobscheduler");
    }

    /* renamed from: o */
    public final void m37591o(long j11) {
        m36686j();
        mo36698h();
        JobScheduler jobScheduler = this.f32214c;
        if (jobScheduler != null && jobScheduler.getPendingJob(m37592p()) != null) {
            this.f31753a.mo36887a().m37588w().m37556a("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        zzin zzinVarM37593q = m37593q();
        if (zzinVarM37593q != zzin.CLIENT_UPLOAD_ELIGIBLE) {
            this.f31753a.mo36887a().m37588w().m37557b("[sgtm] Not eligible for Scion upload", zzinVarM37593q.name());
            return;
        }
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.mo36887a().m37588w().m37557b("[sgtm] Scheduling Scion upload, millis", Long.valueOf(j11));
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        c10433e7.mo36887a().m37588w().m37557b("[sgtm] Scion upload job scheduled with result", ((JobScheduler) AbstractC13910m.m49335l(this.f32214c)).schedule(new JobInfo.Builder(m37592p(), new ComponentName(c10433e7.mo36890d(), "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j11).setOverrideDeadline(j11 + j11).setExtras(persistableBundle).build()) == 1 ? "SUCCESS" : "FAILURE");
    }

    /* renamed from: p */
    public final int m37592p() {
        return "measurement-client".concat(String.valueOf(this.f31753a.mo36890d().getPackageName())).hashCode();
    }

    /* renamed from: q */
    public final zzin m37593q() {
        m36686j();
        mo36698h();
        if (this.f32214c == null) {
            return zzin.MISSING_JOB_SCHEDULER;
        }
        C10433e7 c10433e7 = this.f31753a;
        if (!c10433e7.m36904w().m37150P()) {
            return zzin.NOT_ENABLED_IN_MANIFEST;
        }
        C10433e7 c10433e72 = this.f31753a;
        return c10433e72.m36883L().m37073u() >= 119000 ? !C10616pe.m37395F(c10433e7.mo36890d(), "com.google.android.gms.measurement.AppMeasurementJobService") ? zzin.MEASUREMENT_SERVICE_NOT_ENABLED : Build.VERSION.SDK_INT >= 24 ? !c10433e72.m36881J().m37390y() ? zzin.NON_PLAY_MODE : zzin.CLIENT_UPLOAD_ELIGIBLE : zzin.ANDROID_TOO_OLD : zzin.SDK_TOO_OLD;
    }
}
