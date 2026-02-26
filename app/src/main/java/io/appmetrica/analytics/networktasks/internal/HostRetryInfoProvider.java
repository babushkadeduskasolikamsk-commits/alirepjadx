package io.appmetrica.analytics.networktasks.internal;

/* loaded from: classes6.dex */
public interface HostRetryInfoProvider {
    long getLastAttemptTimeSeconds();

    int getNextSendAttemptNumber();

    void saveLastAttemptTimeSeconds(long j11);

    void saveNextSendAttemptNumber(int i11);
}
