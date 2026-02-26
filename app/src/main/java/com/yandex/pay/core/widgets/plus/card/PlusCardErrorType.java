package com.yandex.pay.core.widgets.plus.card;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/plus/card/PlusCardErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "ERROR_SYNCING_CARD", "OTHER", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PlusCardErrorType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlusCardErrorType[] $VALUES;
    public static final PlusCardErrorType ERROR_SYNCING_CARD = new PlusCardErrorType("ERROR_SYNCING_CARD", 0);
    public static final PlusCardErrorType OTHER = new PlusCardErrorType("OTHER", 1);

    private static final /* synthetic */ PlusCardErrorType[] $values() {
        return new PlusCardErrorType[]{ERROR_SYNCING_CARD, OTHER};
    }

    static {
        PlusCardErrorType[] plusCardErrorTypeArr$values = $values();
        $VALUES = plusCardErrorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(plusCardErrorTypeArr$values);
    }

    private PlusCardErrorType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<PlusCardErrorType> getEntries() {
        return $ENTRIES;
    }

    public static PlusCardErrorType valueOf(String str) {
        return (PlusCardErrorType) Enum.valueOf(PlusCardErrorType.class, str);
    }

    public static PlusCardErrorType[] values() {
        return (PlusCardErrorType[]) $VALUES.clone();
    }
}
