package com.adjust.sdk;

/* loaded from: classes.dex */
public enum BackoffStrategy {
    LONG_WAIT(1, 120000, 86400000, 0.5d, 1.0d),
    SHORT_WAIT(1, 200, 3600000, 0.5d, 1.0d),
    TEST_WAIT(1, 200, 1000, 0.5d, 1.0d),
    NO_WAIT(100, 1, 1000, 1.0d, 1.0d);

    double maxRange;
    long maxWait;
    long milliSecondMultiplier;
    double minRange;
    int minRetries;

    BackoffStrategy(int i11, long j11, long j12, double d11, double d12) {
        this.minRetries = i11;
        this.milliSecondMultiplier = j11;
        this.maxWait = j12;
        this.minRange = d11;
        this.maxRange = d12;
    }
}
