package io.appmetrica.analytics.coreutils.internal.services.frequency;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¨\u0006\u0010"}, m57991d2 = {"Lio/appmetrica/analytics/coreutils/internal/services/frequency/EventFrequencyOverWindowLimitDetector;", "", "", ExperimentGroupDO.COLUMN_KEY, "", "detect", "", "window", "", "limitPerWindow", "", "updateParameters", "Lio/appmetrica/analytics/coreutils/internal/services/frequency/EventFrequencyStorage;", "storage", "<init>", "(JILio/appmetrica/analytics/coreutils/internal/services/frequency/EventFrequencyStorage;)V", "core-utils_release"}, m57992k = 1, m57993mv = {1, 6, 0})
/* loaded from: classes5.dex */
public final class EventFrequencyOverWindowLimitDetector {

    /* renamed from: a */
    private long f45769a;

    /* renamed from: b */
    private int f45770b;

    /* renamed from: c */
    private final EventFrequencyStorage f45771c;

    /* renamed from: d */
    private final SystemTimeProvider f45772d = new SystemTimeProvider();

    public EventFrequencyOverWindowLimitDetector(long j11, int i11, @NotNull EventFrequencyStorage eventFrequencyStorage) {
        this.f45769a = j11;
        this.f45770b = i11;
        this.f45771c = eventFrequencyStorage;
    }

    public final boolean detect(@NotNull String key) {
        long jLongValue;
        long jUptimeMillis = this.f45772d.uptimeMillis();
        EventFrequencyStorage eventFrequencyStorage = this.f45771c;
        Long windowStart = eventFrequencyStorage.getWindowStart(key);
        if (windowStart == null) {
            eventFrequencyStorage.putWindowStart(key, jUptimeMillis);
            jLongValue = jUptimeMillis;
        } else {
            jLongValue = windowStart.longValue();
        }
        long j11 = jUptimeMillis - jLongValue;
        if (j11 < 0 || j11 > this.f45769a) {
            this.f45771c.putWindowStart(key, jUptimeMillis);
            this.f45771c.putWindowOccurrencesCount(key, 1);
            return false;
        }
        Integer windowOccurrencesCount = this.f45771c.getWindowOccurrencesCount(key);
        int iIntValue = (windowOccurrencesCount != null ? windowOccurrencesCount.intValue() : 0) + 1;
        this.f45771c.putWindowOccurrencesCount(key, iIntValue);
        return iIntValue > this.f45770b;
    }

    public final synchronized void updateParameters(long window, int limitPerWindow) {
        this.f45769a = window;
        this.f45770b = limitPerWindow;
    }
}
