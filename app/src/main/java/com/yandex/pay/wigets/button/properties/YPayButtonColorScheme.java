package com.yandex.pay.wigets.button.properties;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/wigets/button/properties/YPayButtonColorScheme;", "", "<init>", "(Ljava/lang/String;I)V", "SYSTEM", "LIGHT", "DARK", "widget-button_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class YPayButtonColorScheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ YPayButtonColorScheme[] $VALUES;
    public static final YPayButtonColorScheme SYSTEM = new YPayButtonColorScheme("SYSTEM", 0);
    public static final YPayButtonColorScheme LIGHT = new YPayButtonColorScheme("LIGHT", 1);
    public static final YPayButtonColorScheme DARK = new YPayButtonColorScheme("DARK", 2);

    private static final /* synthetic */ YPayButtonColorScheme[] $values() {
        return new YPayButtonColorScheme[]{SYSTEM, LIGHT, DARK};
    }

    static {
        YPayButtonColorScheme[] yPayButtonColorSchemeArr$values = $values();
        $VALUES = yPayButtonColorSchemeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(yPayButtonColorSchemeArr$values);
    }

    private YPayButtonColorScheme(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<YPayButtonColorScheme> getEntries() {
        return $ENTRIES;
    }

    public static YPayButtonColorScheme valueOf(String str) {
        return (YPayButtonColorScheme) Enum.valueOf(YPayButtonColorScheme.class, str);
    }

    public static YPayButtonColorScheme[] values() {
        return (YPayButtonColorScheme[]) $VALUES.clone();
    }
}
