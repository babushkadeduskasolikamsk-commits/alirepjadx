package com.yandex.pay.wigets.button.properties;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/wigets/button/properties/YPayButtonLocale;", "", "<init>", "(Ljava/lang/String;I)V", "RU", "EN", "SYSTEM", "widget-button_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class YPayButtonLocale {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ YPayButtonLocale[] $VALUES;

    /* renamed from: RU */
    public static final YPayButtonLocale f41126RU = new YPayButtonLocale("RU", 0);

    /* renamed from: EN */
    public static final YPayButtonLocale f41125EN = new YPayButtonLocale("EN", 1);
    public static final YPayButtonLocale SYSTEM = new YPayButtonLocale("SYSTEM", 2);

    private static final /* synthetic */ YPayButtonLocale[] $values() {
        return new YPayButtonLocale[]{f41126RU, f41125EN, SYSTEM};
    }

    static {
        YPayButtonLocale[] yPayButtonLocaleArr$values = $values();
        $VALUES = yPayButtonLocaleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(yPayButtonLocaleArr$values);
    }

    private YPayButtonLocale(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<YPayButtonLocale> getEntries() {
        return $ENTRIES;
    }

    public static YPayButtonLocale valueOf(String str) {
        return (YPayButtonLocale) Enum.valueOf(YPayButtonLocale.class, str);
    }

    public static YPayButtonLocale[] values() {
        return (YPayButtonLocale[]) $VALUES.clone();
    }
}
