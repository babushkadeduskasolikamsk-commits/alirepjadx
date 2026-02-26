package com.aliexpress.aer.delivery.address.presentation.p075vm;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"com/aliexpress/aer/delivery/address/presentation/vm/AddressReceiver$State", "", "Lcom/aliexpress/aer/delivery/address/presentation/vm/AddressReceiver$State;", "<init>", "(Ljava/lang/String;I)V", "IDLE", "IN_PROGRESS", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AddressReceiver$State {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AddressReceiver$State[] $VALUES;
    public static final AddressReceiver$State IDLE = new AddressReceiver$State("IDLE", 0);
    public static final AddressReceiver$State IN_PROGRESS = new AddressReceiver$State("IN_PROGRESS", 1);

    private static final /* synthetic */ AddressReceiver$State[] $values() {
        return new AddressReceiver$State[]{IDLE, IN_PROGRESS};
    }

    static {
        AddressReceiver$State[] addressReceiver$StateArr$values = $values();
        $VALUES = addressReceiver$StateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(addressReceiver$StateArr$values);
    }

    private AddressReceiver$State(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<AddressReceiver$State> getEntries() {
        return $ENTRIES;
    }

    public static AddressReceiver$State valueOf(String str) {
        return (AddressReceiver$State) Enum.valueOf(AddressReceiver$State.class, str);
    }

    public static AddressReceiver$State[] values() {
        return (AddressReceiver$State[]) $VALUES.clone();
    }
}
