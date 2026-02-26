package com.yandex.pay;

import com.yandex.pay.core.utils.annotation.PublicApi;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@kotlin.Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m57991d2 = {"Lcom/yandex/pay/CurrencyCode;", "", "<init>", "(Ljava/lang/String;I)V", "RUB", "BYN", "USD", "EUR", "KZT", "UAH", "AMD", "GEL", "AZN", "KGS", "GBP", "SEK", "PLN", "INR", "CZK", "CAD", "BRL", "AUD", "UZS", "public-api-pay_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CurrencyCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CurrencyCode[] $VALUES;
    public static final CurrencyCode RUB = new CurrencyCode("RUB", 0);
    public static final CurrencyCode BYN = new CurrencyCode("BYN", 1);
    public static final CurrencyCode USD = new CurrencyCode("USD", 2);
    public static final CurrencyCode EUR = new CurrencyCode("EUR", 3);
    public static final CurrencyCode KZT = new CurrencyCode("KZT", 4);
    public static final CurrencyCode UAH = new CurrencyCode("UAH", 5);
    public static final CurrencyCode AMD = new CurrencyCode("AMD", 6);
    public static final CurrencyCode GEL = new CurrencyCode("GEL", 7);
    public static final CurrencyCode AZN = new CurrencyCode("AZN", 8);
    public static final CurrencyCode KGS = new CurrencyCode("KGS", 9);
    public static final CurrencyCode GBP = new CurrencyCode("GBP", 10);
    public static final CurrencyCode SEK = new CurrencyCode("SEK", 11);
    public static final CurrencyCode PLN = new CurrencyCode("PLN", 12);
    public static final CurrencyCode INR = new CurrencyCode("INR", 13);
    public static final CurrencyCode CZK = new CurrencyCode("CZK", 14);
    public static final CurrencyCode CAD = new CurrencyCode("CAD", 15);
    public static final CurrencyCode BRL = new CurrencyCode("BRL", 16);
    public static final CurrencyCode AUD = new CurrencyCode("AUD", 17);
    public static final CurrencyCode UZS = new CurrencyCode("UZS", 18);

    private static final /* synthetic */ CurrencyCode[] $values() {
        return new CurrencyCode[]{RUB, BYN, USD, EUR, KZT, UAH, AMD, GEL, AZN, KGS, GBP, SEK, PLN, INR, CZK, CAD, BRL, AUD, UZS};
    }

    static {
        CurrencyCode[] currencyCodeArr$values = $values();
        $VALUES = currencyCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(currencyCodeArr$values);
    }

    private CurrencyCode(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<CurrencyCode> getEntries() {
        return $ENTRIES;
    }

    public static CurrencyCode valueOf(String str) {
        return (CurrencyCode) Enum.valueOf(CurrencyCode.class, str);
    }

    public static CurrencyCode[] values() {
        return (CurrencyCode[]) $VALUES.clone();
    }
}
