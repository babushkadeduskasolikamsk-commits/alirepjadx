package com.taobao.accs.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;

@TargetApi(21)
/* loaded from: classes5.dex */
public class AccsJobService extends JobService {
    private static final String TAG = "AccsJobService";

    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        ALog.m46593d(TAG, "onStartJob", new Object[0]);
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.internal.AccsJobService.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String packageName = AccsJobService.this.getPackageName();
                    Intent intent = new Intent();
                    intent.setPackage(packageName);
                    intent.setAction(Constants.ACTION_COMMAND);
                    intent.putExtra("command", 201);
                    intent.setClassName(packageName, AdapterUtilityImpl.channelService);
                    IntentDispatch.dispatchIntent(AccsJobService.this, intent, false);
                    AccsJobService.this.jobFinished(jobParameters, false);
                } catch (Throwable th2) {
                    ALog.m46594e(AccsJobService.TAG, "onStartJob", th2, new Object[0]);
                }
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        try {
            Intent intent = new Intent();
            intent.setPackage(getPackageName());
            intent.setAction(Constants.ACTION_COMMAND);
            intent.putExtra("command", 201);
            intent.setClassName(getPackageName(), AdapterUtilityImpl.channelService);
            IntentDispatch.dispatchIntent(this, intent, false);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "onStopJob", th2, new Object[0]);
        }
        return false;
    }
}
