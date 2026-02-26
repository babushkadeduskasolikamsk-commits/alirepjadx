package com.taobao.android.job.core.helper;

/* loaded from: classes.dex */
public final class ThreadPoolHelpers {
    private ThreadPoolHelpers() {
    }

    public static int ioIntensivePoolSize() {
        return poolSize(0.9d);
    }

    public static int poolSize(double d11) {
        return (int) (Runtime.getRuntime().availableProcessors() / (1.0d - d11));
    }
}
