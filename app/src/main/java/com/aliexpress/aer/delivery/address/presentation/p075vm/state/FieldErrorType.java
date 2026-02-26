package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/presentation/vm/state/FieldErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "NO_PROVINCE", "NO_CITY", "NO_HOUSE", "NO_ZIP_CODE", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class FieldErrorType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FieldErrorType[] $VALUES;
    public static final FieldErrorType NO_PROVINCE = new FieldErrorType("NO_PROVINCE", 0);
    public static final FieldErrorType NO_CITY = new FieldErrorType("NO_CITY", 1);
    public static final FieldErrorType NO_HOUSE = new FieldErrorType("NO_HOUSE", 2);
    public static final FieldErrorType NO_ZIP_CODE = new FieldErrorType("NO_ZIP_CODE", 3);

    private static final /* synthetic */ FieldErrorType[] $values() {
        return new FieldErrorType[]{NO_PROVINCE, NO_CITY, NO_HOUSE, NO_ZIP_CODE};
    }

    static {
        FieldErrorType[] fieldErrorTypeArr$values = $values();
        $VALUES = fieldErrorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(fieldErrorTypeArr$values);
    }

    private FieldErrorType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<FieldErrorType> getEntries() {
        return $ENTRIES;
    }

    public static FieldErrorType valueOf(String str) {
        return (FieldErrorType) Enum.valueOf(FieldErrorType.class, str);
    }

    public static FieldErrorType[] values() {
        return (FieldErrorType[]) $VALUES.clone();
    }
}
