package com.yandex.pay.core.widgets.payments.contracts;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"com/yandex/pay/core/widgets/payments/contracts/NewSbpTokenContract$AccessoryState", "", "Lcom/yandex/pay/core/widgets/payments/contracts/NewSbpTokenContract$AccessoryState;", "<init>", "(Ljava/lang/String;I)V", "SELECTED", "UNSELECTED", "LOCKED", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class NewSbpTokenContract$AccessoryState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NewSbpTokenContract$AccessoryState[] $VALUES;
    public static final NewSbpTokenContract$AccessoryState SELECTED = new NewSbpTokenContract$AccessoryState("SELECTED", 0);
    public static final NewSbpTokenContract$AccessoryState UNSELECTED = new NewSbpTokenContract$AccessoryState("UNSELECTED", 1);
    public static final NewSbpTokenContract$AccessoryState LOCKED = new NewSbpTokenContract$AccessoryState("LOCKED", 2);

    private static final /* synthetic */ NewSbpTokenContract$AccessoryState[] $values() {
        return new NewSbpTokenContract$AccessoryState[]{SELECTED, UNSELECTED, LOCKED};
    }

    static {
        NewSbpTokenContract$AccessoryState[] newSbpTokenContract$AccessoryStateArr$values = $values();
        $VALUES = newSbpTokenContract$AccessoryStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(newSbpTokenContract$AccessoryStateArr$values);
    }

    private NewSbpTokenContract$AccessoryState(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<NewSbpTokenContract$AccessoryState> getEntries() {
        return $ENTRIES;
    }

    public static NewSbpTokenContract$AccessoryState valueOf(String str) {
        return (NewSbpTokenContract$AccessoryState) Enum.valueOf(NewSbpTokenContract$AccessoryState.class, str);
    }

    public static NewSbpTokenContract$AccessoryState[] values() {
        return (NewSbpTokenContract$AccessoryState[]) $VALUES.clone();
    }
}
