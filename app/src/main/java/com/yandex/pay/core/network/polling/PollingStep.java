package com.yandex.pay.core.network.polling;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/core/network/polling/PollingStep;", "", "<init>", "(Ljava/lang/String;I)V", "Retry", "Done", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PollingStep {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PollingStep[] $VALUES;
    public static final PollingStep Retry = new PollingStep("Retry", 0);
    public static final PollingStep Done = new PollingStep("Done", 1);

    private static final /* synthetic */ PollingStep[] $values() {
        return new PollingStep[]{Retry, Done};
    }

    static {
        PollingStep[] pollingStepArr$values = $values();
        $VALUES = pollingStepArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pollingStepArr$values);
    }

    private PollingStep(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<PollingStep> getEntries() {
        return $ENTRIES;
    }

    public static PollingStep valueOf(String str) {
        return (PollingStep) Enum.valueOf(PollingStep.class, str);
    }

    public static PollingStep[] values() {
        return (PollingStep[]) $VALUES.clone();
    }
}
