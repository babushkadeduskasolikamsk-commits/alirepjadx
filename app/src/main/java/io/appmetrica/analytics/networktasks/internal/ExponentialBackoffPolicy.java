package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public interface ExponentialBackoffPolicy {
    boolean canBeExecuted(@Nullable RetryPolicyConfig retryPolicyConfig);

    void onAllHostsAttemptsFinished(boolean z11);

    void onHostAttemptFinished(boolean z11);
}
