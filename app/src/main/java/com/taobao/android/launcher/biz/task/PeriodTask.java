package com.taobao.android.launcher.biz.task;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC2994l;
import androidx.work.C2926e;
import androidx.work.C2998p;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.taobao.android.job.core.base.Log;
import com.taobao.android.job.core.task.Task;
import com.taobao.android.launcher.common.api.params.LaunchParamProvider;
import java.util.concurrent.TimeUnit;
import p764y.C23082f;

/* loaded from: classes5.dex */
public abstract class PeriodTask extends Task<String, Void> implements PeriodRunnable {
    private static final String KEY_CLASS_NAME = "key_class_name";
    private static final String KEY_TAG = "key_tag";

    public static class InnerWorker extends Worker {
        public InnerWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
            super(context, workerParameters);
        }

        @Override // androidx.work.Worker
        @NonNull
        public AbstractC2994l.a doWork() throws InterruptedException {
            C2926e inputData = getInputData();
            String strM13783k = inputData.m13783k(PeriodTask.KEY_CLASS_NAME);
            String strM13783k2 = inputData.m13783k(PeriodTask.KEY_TAG);
            if (strM13783k == null || strM13783k2 == null) {
                return AbstractC2994l.a.FAILURE;
            }
            Log.m46619e("TWorkManager", "%s#doWork#start", strM13783k2);
            Helpers.sleep(C23082f.UPDATE_MAX_AGE);
            Log.m46619e("TWorkManager", "%s#doWork#do", strM13783k2);
            try {
                ((PeriodRunnable) Class.forName(strM13783k).getConstructor(String.class).newInstance(strM13783k2)).run(getApplicationContext(), LaunchParamProvider.getInstance().getParamFactory().getParams(strM13783k2));
                return AbstractC2994l.a.SUCCESS;
            } catch (Throwable unused) {
                return AbstractC2994l.a.FAILURE;
            }
        }
    }

    private PeriodTask() {
    }

    public Constraints buildConstraints() {
        return null;
    }

    public abstract long getRepeatInterval();

    public abstract TimeUnit getRepeatIntervalTimeUnit();

    public PeriodTask(String str) {
        setId(str);
    }

    @Override // com.taobao.android.job.core.task.Task
    public Void execute() throws Throwable {
        C2926e c2926eM13785a = new C2926e.a().m13791g(KEY_CLASS_NAME, getClass().getName()).m13791g(KEY_TAG, getId()).m13785a();
        C2998p.a aVar = new C2998p.a(InnerWorker.class, getRepeatInterval(), getRepeatIntervalTimeUnit());
        aVar.m14081k(c2926eM13785a);
        Constraints constraintsBuildConstraints = buildConstraints();
        if (constraintsBuildConstraints != null) {
            aVar.m14078h(ConstraintsAdapter.toWorkx(constraintsBuildConstraints));
        }
        WorkManager.m13715g().mo13721d(getId(), ExistingPeriodicWorkPolicy.KEEP, (C2998p) aVar.m14073a());
        return null;
    }
}
