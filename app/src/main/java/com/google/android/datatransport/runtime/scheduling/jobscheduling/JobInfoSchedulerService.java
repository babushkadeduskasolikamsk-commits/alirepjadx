package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import bz.AbstractC3485p;
import bz.C3490u;
import com.alibaba.analytics.core.model.Log;
import mz.AbstractC19259a;

@RequiresApi
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i11 = jobParameters.getExtras().getInt(Log.FIELD_NAME_PRIORITY);
        int i12 = jobParameters.getExtras().getInt("attemptNumber");
        C3490u.m15452f(getApplicationContext());
        AbstractC3485p.a aVarMo15412d = AbstractC3485p.m15440a().mo15410b(string).mo15412d(AbstractC19259a.m61812b(i11));
        if (string2 != null) {
            aVarMo15412d.mo15411c(Base64.decode(string2, 0));
        }
        C3490u.m15450c().m15454e().m55908m(aVarMo15412d.mo15409a(), i12, new Runnable() { // from class: iz.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f49328a.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
