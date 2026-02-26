package com.yandex.pay.core.network.models.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/api/CurrencyCodeDto;", "", "<init>", "(Ljava/lang/String;I)V", "RUB", "BYN", "USD", "EUR", "KZT", "UAH", "AMD", "GEL", "AZN", "KGS", "GBP", "SEK", "PLN", "INR", "CZK", "CAD", "BRL", "AUD", "UZS", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CurrencyCodeDto {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CurrencyCodeDto[] $VALUES;
    public static final CurrencyCodeDto RUB = new CurrencyCodeDto("RUB", 0);
    public static final CurrencyCodeDto BYN = new CurrencyCodeDto("BYN", 1);
    public static final CurrencyCodeDto USD = new CurrencyCodeDto("USD", 2);
    public static final CurrencyCodeDto EUR = new CurrencyCodeDto("EUR", 3);
    public static final CurrencyCodeDto KZT = new CurrencyCodeDto("KZT", 4);
    public static final CurrencyCodeDto UAH = new CurrencyCodeDto("UAH", 5);
    public static final CurrencyCodeDto AMD = new CurrencyCodeDto("AMD", 6);
    public static final CurrencyCodeDto GEL = new CurrencyCodeDto("GEL", 7);
    public static final CurrencyCodeDto AZN = new CurrencyCodeDto("AZN", 8);
    public static final CurrencyCodeDto KGS = new CurrencyCodeDto("KGS", 9);
    public static final CurrencyCodeDto GBP = new CurrencyCodeDto("GBP", 10);
    public static final CurrencyCodeDto SEK = new CurrencyCodeDto("SEK", 11);
    public static final CurrencyCodeDto PLN = new CurrencyCodeDto("PLN", 12);
    public static final CurrencyCodeDto INR = new CurrencyCodeDto("INR", 13);
    public static final CurrencyCodeDto CZK = new CurrencyCodeDto("CZK", 14);
    public static final CurrencyCodeDto CAD = new CurrencyCodeDto("CAD", 15);
    public static final CurrencyCodeDto BRL = new CurrencyCodeDto("BRL", 16);
    public static final CurrencyCodeDto AUD = new CurrencyCodeDto("AUD", 17);
    public static final CurrencyCodeDto UZS = new CurrencyCodeDto("UZS", 18);

    private static final /* synthetic */ CurrencyCodeDto[] $values() {
        return new CurrencyCodeDto[]{RUB, BYN, USD, EUR, KZT, UAH, AMD, GEL, AZN, KGS, GBP, SEK, PLN, INR, CZK, CAD, BRL, AUD, UZS};
    }

    static {
        CurrencyCodeDto[] currencyCodeDtoArr$values = $values();
        $VALUES = currencyCodeDtoArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(currencyCodeDtoArr$values);
    }

    private CurrencyCodeDto(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<CurrencyCodeDto> getEntries() {
        return $ENTRIES;
    }

    public static CurrencyCodeDto valueOf(String str) {
        return (CurrencyCodeDto) Enum.valueOf(CurrencyCodeDto.class, str);
    }

    public static CurrencyCodeDto[] values() {
        return (CurrencyCodeDto[]) $VALUES.clone();
    }
}
