package com.yandex.pay.core.network.models.paymentsheet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/paymentsheet/PaymentMethodType;", "", "<init>", "(Ljava/lang/String;I)V", "CARD", "SPLIT", "SBP", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PaymentMethodType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentMethodType[] $VALUES;
    public static final PaymentMethodType CARD = new PaymentMethodType("CARD", 0);
    public static final PaymentMethodType SPLIT = new PaymentMethodType("SPLIT", 1);
    public static final PaymentMethodType SBP = new PaymentMethodType("SBP", 2);

    private static final /* synthetic */ PaymentMethodType[] $values() {
        return new PaymentMethodType[]{CARD, SPLIT, SBP};
    }

    static {
        PaymentMethodType[] paymentMethodTypeArr$values = $values();
        $VALUES = paymentMethodTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentMethodTypeArr$values);
    }

    private PaymentMethodType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<PaymentMethodType> getEntries() {
        return $ENTRIES;
    }

    public static PaymentMethodType valueOf(String str) {
        return (PaymentMethodType) Enum.valueOf(PaymentMethodType.class, str);
    }

    public static PaymentMethodType[] values() {
        return (PaymentMethodType[]) $VALUES.clone();
    }
}
