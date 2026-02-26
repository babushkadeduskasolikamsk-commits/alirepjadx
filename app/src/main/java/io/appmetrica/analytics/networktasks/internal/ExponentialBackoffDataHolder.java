package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;

/* loaded from: classes6.dex */
public class ExponentialBackoffDataHolder {

    /* renamed from: a */
    private final TimePassedChecker f49088a;

    /* renamed from: b */
    private final TimeProvider f49089b;

    /* renamed from: c */
    private final HostRetryInfoProvider f49090c;

    /* renamed from: d */
    private long f49091d;

    /* renamed from: e */
    private int f49092e;

    public ExponentialBackoffDataHolder(@NonNull HostRetryInfoProvider hostRetryInfoProvider) {
        this(hostRetryInfoProvider, new SystemTimeProvider(), new TimePassedChecker());
    }

    public void reset() {
        this.f49092e = 1;
        this.f49091d = 0L;
        this.f49090c.saveNextSendAttemptNumber(1);
        this.f49090c.saveLastAttemptTimeSeconds(this.f49091d);
    }

    public void updateLastAttemptInfo() {
        long jCurrentTimeSeconds = this.f49089b.currentTimeSeconds();
        this.f49091d = jCurrentTimeSeconds;
        this.f49092e++;
        this.f49090c.saveLastAttemptTimeSeconds(jCurrentTimeSeconds);
        this.f49090c.saveNextSendAttemptNumber(this.f49092e);
    }

    public boolean wasLastAttemptLongAgoEnough(@Nullable RetryPolicyConfig retryPolicyConfig) {
        if (retryPolicyConfig != null) {
            long j11 = this.f49091d;
            if (j11 != 0) {
                TimePassedChecker timePassedChecker = this.f49088a;
                int i11 = ((1 << (this.f49092e - 1)) - 1) * retryPolicyConfig.exponentialMultiplier;
                int i12 = retryPolicyConfig.maxIntervalSeconds;
                if (i11 > i12) {
                    i11 = i12;
                }
                return timePassedChecker.didTimePassSeconds(j11, i11, "last send attempt");
            }
        }
        return true;
    }

    public ExponentialBackoffDataHolder(HostRetryInfoProvider hostRetryInfoProvider, SystemTimeProvider systemTimeProvider, TimePassedChecker timePassedChecker) {
        this.f49090c = hostRetryInfoProvider;
        this.f49089b = systemTimeProvider;
        this.f49088a = timePassedChecker;
        this.f49091d = hostRetryInfoProvider.getLastAttemptTimeSeconds();
        this.f49092e = hostRetryInfoProvider.getNextSendAttemptNumber();
    }
}
