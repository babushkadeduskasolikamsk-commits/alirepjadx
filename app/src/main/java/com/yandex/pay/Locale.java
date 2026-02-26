package com.yandex.pay;

import com.yandex.pay.core.utils.annotation.PublicApi;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@kotlin.Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/Locale;", "", "<init>", "(Ljava/lang/String;I)V", "SYSTEM", "RU", "EN", "public-api-pay_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class Locale {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Locale[] $VALUES;
    public static final Locale SYSTEM = new Locale("SYSTEM", 0);

    /* renamed from: RU */
    public static final Locale f40109RU = new Locale("RU", 1);

    /* renamed from: EN */
    public static final Locale f40108EN = new Locale("EN", 2);

    private static final /* synthetic */ Locale[] $values() {
        return new Locale[]{SYSTEM, f40109RU, f40108EN};
    }

    static {
        Locale[] localeArr$values = $values();
        $VALUES = localeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(localeArr$values);
    }

    private Locale(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<Locale> getEntries() {
        return $ENTRIES;
    }

    public static Locale valueOf(String str) {
        return (Locale) Enum.valueOf(Locale.class, str);
    }

    public static Locale[] values() {
        return (Locale[]) $VALUES.clone();
    }
}
