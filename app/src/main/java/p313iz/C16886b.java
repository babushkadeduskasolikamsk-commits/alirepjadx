package p313iz;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import bz.AbstractC3485p;
import com.adjust.sdk.Constants;
import com.alibaba.analytics.core.model.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;
import mz.AbstractC19259a;
import p233fz.AbstractC14656a;
import p348jz.InterfaceC17574d;

/* renamed from: iz.b */
/* loaded from: classes.dex */
public class C16886b implements InterfaceC16905u {

    /* renamed from: a */
    public final Context f49325a;

    /* renamed from: b */
    public final InterfaceC17574d f49326b;

    /* renamed from: c */
    public final SchedulerConfig f49327c;

    public C16886b(Context context, InterfaceC17574d interfaceC17574d, SchedulerConfig schedulerConfig) {
        this.f49325a = context;
        this.f49326b = interfaceC17574d;
        this.f49327c = schedulerConfig;
    }

    @Override // p313iz.InterfaceC16905u
    /* renamed from: a */
    public void mo55892a(AbstractC3485p abstractC3485p, int i11, boolean z11) {
        ComponentName componentName = new ComponentName(this.f49325a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f49325a.getSystemService("jobscheduler");
        int iM55894c = m55894c(abstractC3485p);
        if (!z11 && m55895d(jobScheduler, iM55894c, i11)) {
            AbstractC14656a.m51651b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", abstractC3485p);
            return;
        }
        long jMo57382h1 = this.f49326b.mo57382h1(abstractC3485p);
        JobInfo.Builder builderM33611c = this.f49327c.m33611c(new JobInfo.Builder(iM55894c, componentName), abstractC3485p.mo15408d(), jMo57382h1, i11);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i11);
        persistableBundle.putString("backendName", abstractC3485p.mo15406b());
        persistableBundle.putInt(Log.FIELD_NAME_PRIORITY, AbstractC19259a.m61811a(abstractC3485p.mo15408d()));
        if (abstractC3485p.mo15407c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(abstractC3485p.mo15407c(), 0));
        }
        builderM33611c.setExtras(persistableBundle);
        AbstractC14656a.m51652c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", abstractC3485p, Integer.valueOf(iM55894c), Long.valueOf(this.f49327c.m33613g(abstractC3485p.mo15408d(), jMo57382h1, i11)), Long.valueOf(jMo57382h1), Integer.valueOf(i11));
        jobScheduler.schedule(builderM33611c.build());
    }

    @Override // p313iz.InterfaceC16905u
    /* renamed from: b */
    public void mo55893b(AbstractC3485p abstractC3485p, int i11) {
        mo55892a(abstractC3485p, i11, false);
    }

    /* renamed from: c */
    public int m55894c(AbstractC3485p abstractC3485p) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f49325a.getPackageName().getBytes(Charset.forName(Constants.ENCODING)));
        adler32.update(abstractC3485p.mo15406b().getBytes(Charset.forName(Constants.ENCODING)));
        adler32.update(ByteBuffer.allocate(4).putInt(AbstractC19259a.m61811a(abstractC3485p.mo15408d())).array());
        if (abstractC3485p.mo15407c() != null) {
            adler32.update(abstractC3485p.mo15407c());
        }
        return (int) adler32.getValue();
    }

    /* renamed from: d */
    public final boolean m55895d(JobScheduler jobScheduler, int i11, int i12) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i13 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i11) {
                if (i13 >= i12) {
                    return true;
                }
            }
        }
        return false;
    }
}
