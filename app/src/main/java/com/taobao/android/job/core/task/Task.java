package com.taobao.android.job.core.task;

/* loaded from: classes.dex */
public abstract class Task<T, R> {

    /* renamed from: id */
    private T f38547id;
    private boolean considerExecutionError = true;
    private boolean shouldRunImmediately = false;

    public abstract R execute();

    public T getId() {
        return this.f38547id;
    }

    public boolean intercept(ExecutionResults<T, R> executionResults) {
        return true;
    }

    public void setConsiderExecutionError(boolean z11) {
        this.considerExecutionError = z11;
    }

    public void setId(T t11) {
        this.f38547id = t11;
    }

    public boolean shouldConsiderExecutionError() {
        return this.considerExecutionError;
    }

    public void shouldRunImmediately(boolean z11) {
        this.shouldRunImmediately = z11;
    }

    public boolean shouldRunImmediately() {
        return this.shouldRunImmediately;
    }
}
