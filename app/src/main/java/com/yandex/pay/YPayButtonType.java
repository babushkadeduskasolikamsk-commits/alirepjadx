package com.yandex.pay;

import com.yandex.pay.core.utils.annotation.PublicApi;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@kotlin.Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/YPayButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "PAY", "CHECKOUT", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class YPayButtonType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ YPayButtonType[] $VALUES;
    public static final YPayButtonType PAY = new YPayButtonType("PAY", 0);

    @Deprecated(message = "Will be removed soon. Use payment-url scheme. https://pay.yandex.ru/ru/docs/custom/android-sdk/url-flow")
    public static final YPayButtonType CHECKOUT = new YPayButtonType("CHECKOUT", 1);

    private static final /* synthetic */ YPayButtonType[] $values() {
        return new YPayButtonType[]{PAY, CHECKOUT};
    }

    static {
        YPayButtonType[] yPayButtonTypeArr$values = $values();
        $VALUES = yPayButtonTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(yPayButtonTypeArr$values);
    }

    private YPayButtonType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<YPayButtonType> getEntries() {
        return $ENTRIES;
    }

    public static YPayButtonType valueOf(String str) {
        return (YPayButtonType) Enum.valueOf(YPayButtonType.class, str);
    }

    public static YPayButtonType[] values() {
        return (YPayButtonType[]) $VALUES.clone();
    }
}
