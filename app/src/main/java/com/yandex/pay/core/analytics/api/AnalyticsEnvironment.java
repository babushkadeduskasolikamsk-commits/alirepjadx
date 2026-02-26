package com.yandex.pay.core.analytics.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/core/analytics/api/AnalyticsEnvironment;", "", "<init>", "(Ljava/lang/String;I)V", "TESTING", "PRODUCTION", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AnalyticsEnvironment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnalyticsEnvironment[] $VALUES;
    public static final AnalyticsEnvironment TESTING = new AnalyticsEnvironment("TESTING", 0);
    public static final AnalyticsEnvironment PRODUCTION = new AnalyticsEnvironment("PRODUCTION", 1);

    private static final /* synthetic */ AnalyticsEnvironment[] $values() {
        return new AnalyticsEnvironment[]{TESTING, PRODUCTION};
    }

    static {
        AnalyticsEnvironment[] analyticsEnvironmentArr$values = $values();
        $VALUES = analyticsEnvironmentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(analyticsEnvironmentArr$values);
    }

    private AnalyticsEnvironment(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<AnalyticsEnvironment> getEntries() {
        return $ENTRIES;
    }

    public static AnalyticsEnvironment valueOf(String str) {
        return (AnalyticsEnvironment) Enum.valueOf(AnalyticsEnvironment.class, str);
    }

    public static AnalyticsEnvironment[] values() {
        return (AnalyticsEnvironment[]) $VALUES.clone();
    }
}
