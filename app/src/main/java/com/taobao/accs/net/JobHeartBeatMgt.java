package com.taobao.accs.net;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.taobao.accs.internal.AccsJobService;

/* loaded from: classes5.dex */
public class JobHeartBeatMgt extends HeartbeatManager {
    public static final int DEAMON_JOB_ID = 2051;
    public static final int HB_JOB_ID = 2050;
    private static final long INTERVAL = 1200000;

    public JobHeartBeatMgt(Context context) {
        super(context);
    }

    public static void setPeriodic(Context context) {
        ((JobScheduler) context.getSystemService("jobscheduler")).schedule(new JobInfo.Builder(DEAMON_JOB_ID, new ComponentName(context.getPackageName(), AccsJobService.class.getName())).setPeriodic(INTERVAL).setRequiredNetworkType(1).build());
    }

    @Override // com.taobao.accs.net.HeartbeatManager
    public void setInner(int i11) {
        long j11 = i11 * 1000;
        ((JobScheduler) this.mContext.getSystemService("jobscheduler")).schedule(new JobInfo.Builder(HB_JOB_ID, new ComponentName(this.mContext.getPackageName(), AccsJobService.class.getName())).setMinimumLatency(j11).setOverrideDeadline(j11).setRequiredNetworkType(1).build());
    }
}
