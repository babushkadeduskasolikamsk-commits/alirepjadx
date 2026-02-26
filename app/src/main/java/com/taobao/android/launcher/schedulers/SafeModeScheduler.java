package com.taobao.android.launcher.schedulers;

import com.taobao.android.job.core.DAGSchedulerConfig;
import com.taobao.android.job.core.DAGStage;
import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.job.core.helper.ThreadPoolHelpers;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.launcher.DAGExecutors;
import com.taobao.android.launcher.DefaultOnDemandReceiver;
import com.taobao.android.launcher.LaunchScheduler;
import com.taobao.android.launcher.StageRunnable;
import com.taobao.android.launcher.common.api.OnDemandReceiver;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.config.Configuration;
import com.taobao.android.launcher.report.ExecutionReporter;

/* loaded from: classes5.dex */
public class SafeModeScheduler extends LaunchScheduler {
    private static final int POOL_SIZE = ThreadPoolHelpers.poolSize(0.0d);

    public static class Lazy {
        private static final OnDemandReceiver receiver = new DefaultOnDemandReceiver();

        private Lazy() {
        }
    }

    public SafeModeScheduler(Configuration configuration, ILaunchRuntime iLaunchRuntime) {
        super(configuration, iLaunchRuntime);
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public OnDemandReceiver asReceiver() {
        return Lazy.receiver;
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public DAGSchedulerConfig<String, Void> createConfig() {
        int i11 = POOL_SIZE;
        return new DAGSchedulerConfig<>(DAGExecutors.create("launcher", i11, i11, 5));
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public DAGSchedulerConfig<String, Void> createDemandConfig() {
        return null;
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public void schedule() {
        DAGStage<String, Void> dAGStageCreateStage = createStage("s-a");
        this.generator.genSafeModeAttach(DAGTaskChain.from(dAGStageCreateStage));
        schedule(dAGStageCreateStage, new StageRunnable<String, Void>() { // from class: com.taobao.android.launcher.schedulers.SafeModeScheduler.1
            @Override // com.taobao.android.launcher.StageRunnable
            public void onComplete(DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
                ExecutionReporter.reportDAGStage(SafeModeScheduler.this.getContext(), dAGStage, executionSummary);
            }
        });
    }
}
