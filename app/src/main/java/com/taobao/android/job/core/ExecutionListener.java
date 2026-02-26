package com.taobao.android.job.core;

import com.taobao.android.job.core.task.ExecutionResult;
import com.taobao.android.job.core.task.Task;

/* loaded from: classes.dex */
public interface ExecutionListener<T, R> {
    void onError(Task<T, R> task, ExecutionResult<T, R> executionResult, Throwable th2);

    void onSuccess(Task<T, R> task, ExecutionResult<T, R> executionResult);
}
