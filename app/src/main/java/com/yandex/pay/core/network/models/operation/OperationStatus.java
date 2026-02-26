package com.yandex.pay.core.network.models.operation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/operation/OperationStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "PENDING", "FINISHED", "FAILED", "SKIPPED", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class OperationStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperationStatus[] $VALUES;
    public static final OperationStatus PENDING = new OperationStatus("PENDING", 0);
    public static final OperationStatus FINISHED = new OperationStatus("FINISHED", 1);
    public static final OperationStatus FAILED = new OperationStatus("FAILED", 2);
    public static final OperationStatus SKIPPED = new OperationStatus("SKIPPED", 3);

    private static final /* synthetic */ OperationStatus[] $values() {
        return new OperationStatus[]{PENDING, FINISHED, FAILED, SKIPPED};
    }

    static {
        OperationStatus[] operationStatusArr$values = $values();
        $VALUES = operationStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(operationStatusArr$values);
        INSTANCE = new Companion(null);
    }

    private OperationStatus(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<OperationStatus> getEntries() {
        return $ENTRIES;
    }

    public static OperationStatus valueOf(String str) {
        return (OperationStatus) Enum.valueOf(OperationStatus.class, str);
    }

    public static OperationStatus[] values() {
        return (OperationStatus[]) $VALUES.clone();
    }
}
