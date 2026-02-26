package com.taobao.android.job.core.helper;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class TimeHelpers {
    public static long between(long j11, long j12) {
        return TimeUnit.MILLISECONDS.toMillis(j12 - j11);
    }

    public static long duration(long j11) {
        return TimeUnit.MILLISECONDS.toMillis(j11);
    }

    public static long since(long j11) {
        return between(j11, System.currentTimeMillis());
    }
}
