package com.yandex.pay;

import com.yandex.pay.core.utils.annotation.PublicApi;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@kotlin.Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/YPayThemeColorScheme;", "", "<init>", "(Ljava/lang/String;I)V", "SYSTEM", "LIGHT", "DARK", "public-api-pay_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class YPayThemeColorScheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ YPayThemeColorScheme[] $VALUES;
    public static final YPayThemeColorScheme SYSTEM = new YPayThemeColorScheme("SYSTEM", 0);
    public static final YPayThemeColorScheme LIGHT = new YPayThemeColorScheme("LIGHT", 1);
    public static final YPayThemeColorScheme DARK = new YPayThemeColorScheme("DARK", 2);

    private static final /* synthetic */ YPayThemeColorScheme[] $values() {
        return new YPayThemeColorScheme[]{SYSTEM, LIGHT, DARK};
    }

    static {
        YPayThemeColorScheme[] yPayThemeColorSchemeArr$values = $values();
        $VALUES = yPayThemeColorSchemeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(yPayThemeColorSchemeArr$values);
    }

    private YPayThemeColorScheme(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<YPayThemeColorScheme> getEntries() {
        return $ENTRIES;
    }

    public static YPayThemeColorScheme valueOf(String str) {
        return (YPayThemeColorScheme) Enum.valueOf(YPayThemeColorScheme.class, str);
    }

    public static YPayThemeColorScheme[] values() {
        return (YPayThemeColorScheme[]) $VALUES.clone();
    }
}
