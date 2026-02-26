package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes5.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, @Nullable Throwable th2) {
        super(str, th2);
    }

    @NonNull
    /* renamed from: of */
    public static IllegalStateException m37716of(@NonNull Task task) {
        if (!task.mo37732p()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excMo37728l = task.mo37728l();
        return new DuplicateTaskCompletionException("Complete with: ".concat(excMo37728l != null ? "failure" : task.mo37733q() ? "result ".concat(String.valueOf(task.mo37729m())) : task.mo37731o() ? "cancellation" : "unknown issue"), excMo37728l);
    }
}
