package com.taobao.android.job.core.task;

import androidx.annotation.NonNull;
import com.taobao.android.job.core.helper.TimeHelpers;

/* loaded from: classes.dex */
public class ExecutionSummary {
    public final long endTime;
    public final int executed;
    public boolean isMainThread = false;
    public final long startTime;
    public final int total;

    private ExecutionSummary(int i11, int i12, long j11, long j12) {
        this.total = i11;
        this.executed = i12;
        this.startTime = j11;
        this.endTime = j12;
    }

    public static ExecutionSummary create(int i11, int i12, long j11, long j12) {
        return new ExecutionSummary(i11, i12, j11, j12);
    }

    @NonNull
    public String toString() {
        return "ExecutionSummary{startTime=" + this.startTime + ", endTime=" + this.endTime + ", duration=" + TimeHelpers.between(this.startTime, this.endTime) + ", total=" + this.total + ", executed=" + this.executed + ", isMainThread=" + (this.isMainThread ? 1 : 0) + '}';
    }

    public static ExecutionSummary create(long j11, long j12) {
        return new ExecutionSummary(1, 1, j11, j12);
    }
}
