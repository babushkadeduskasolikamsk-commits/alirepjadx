package com.taobao.android.launcher;

import androidx.annotation.NonNull;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class DAGExecutor extends ThreadPoolExecutor {
    private final Interceptor interceptor;

    public interface Interceptor {
        boolean adjustParam(@NonNull DAGExecutorParam dAGExecutorParam);
    }

    public DAGExecutor(int i11) {
        this(i11, i11);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        if (this.interceptor != null) {
            DAGExecutorParam dAGExecutorParam = new DAGExecutorParam();
            dAGExecutorParam.maxPoolSize = getMaximumPoolSize();
            dAGExecutorParam.priority = thread.getPriority();
            dAGExecutorParam.coreSize = getCorePoolSize();
            if (this.interceptor.adjustParam(dAGExecutorParam)) {
                setCorePoolSize(dAGExecutorParam.coreSize);
                setMaximumPoolSize(dAGExecutorParam.maxPoolSize);
                thread.setPriority(dAGExecutorParam.priority);
            }
        }
        super.beforeExecute(thread, runnable);
    }

    public DAGExecutor(int i11, int i12) {
        this(i11, i12, null);
    }

    public DAGExecutor(int i11, int i12, Interceptor interceptor) {
        this(i11, i12, interceptor, null);
    }

    public DAGExecutor(int i11, int i12, Interceptor interceptor, ThreadFactory threadFactory) {
        super(i11, i12, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque(), threadFactory);
        allowCoreThreadTimeOut(true);
        this.interceptor = interceptor;
    }
}
