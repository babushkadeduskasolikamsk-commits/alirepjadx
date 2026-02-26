package com.taobao.android.job.core.task;

/* loaded from: classes.dex */
public final class ExecutionResult<T, R> {
    private static final String EMPTY = "";

    /* renamed from: id */
    private final T f38546id;
    private final String message;
    private final R result;
    private int status;
    private final ExecutionSummary summary;

    public ExecutionResult(T t11, R r11, int i11, ExecutionSummary executionSummary) {
        this(t11, r11, i11, "", executionSummary);
    }

    public static <T, R> ExecutionResult<T, R> failed(T t11, R r11, String str) {
        return new ExecutionResult<>(t11, r11, 0, str, ExecutionSummary.create(-1L, -1L));
    }

    public static <T, R> ExecutionResult<T, R> success(T t11, R r11, long j11, long j12) {
        return new ExecutionResult<>(t11, r11, 2, "", ExecutionSummary.create(j11, j12));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ExecutionResult.class != obj.getClass()) {
            return false;
        }
        ExecutionResult executionResult = (ExecutionResult) obj;
        T t11 = this.f38546id;
        if (t11 == null) {
            if (executionResult.f38546id != null) {
                return false;
            }
        } else if (!t11.equals(executionResult.f38546id)) {
            return false;
        }
        return true;
    }

    public T getId() {
        return this.f38546id;
    }

    public String getMessage() {
        return this.message;
    }

    public R getResult() {
        return this.result;
    }

    public int getStatus() {
        return this.status;
    }

    public ExecutionSummary getSummary() {
        return this.summary;
    }

    public int hashCode() {
        T t11 = this.f38546id;
        return 31 + (t11 == null ? 0 : t11.hashCode());
    }

    public boolean isFailed() {
        return this.status == 0;
    }

    public boolean isSkipped() {
        return 1 == this.status;
    }

    public boolean isSuccess() {
        return 2 == this.status;
    }

    public void skipped() {
        this.status = 1;
    }

    public String toString() {
        return "ExecutionResult [id=" + this.f38546id + ", result=" + this.result + ", status=" + this.status + ", message=" + this.message + "]";
    }

    private ExecutionResult(T t11, R r11, int i11, String str, ExecutionSummary executionSummary) {
        this.f38546id = t11;
        this.result = r11;
        this.status = i11;
        this.message = str;
        this.summary = executionSummary;
    }

    public void failed() {
        this.status = 0;
    }
}
