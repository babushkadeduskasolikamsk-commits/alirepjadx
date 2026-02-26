package com.aliexpress.aer.delivery.address.presentation.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/presentation/model/LocationChangeReason;", "", "<init>", "(Ljava/lang/String;I)V", "GESTURES", "APPLICATION", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class LocationChangeReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LocationChangeReason[] $VALUES;
    public static final LocationChangeReason GESTURES = new LocationChangeReason("GESTURES", 0);
    public static final LocationChangeReason APPLICATION = new LocationChangeReason("APPLICATION", 1);

    private static final /* synthetic */ LocationChangeReason[] $values() {
        return new LocationChangeReason[]{GESTURES, APPLICATION};
    }

    static {
        LocationChangeReason[] locationChangeReasonArr$values = $values();
        $VALUES = locationChangeReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(locationChangeReasonArr$values);
    }

    private LocationChangeReason(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<LocationChangeReason> getEntries() {
        return $ENTRIES;
    }

    public static LocationChangeReason valueOf(String str) {
        return (LocationChangeReason) Enum.valueOf(LocationChangeReason.class, str);
    }

    public static LocationChangeReason[] values() {
        return (LocationChangeReason[]) $VALUES.clone();
    }
}
