package com.yandex.pay.core.network.models.api;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/api/CountryCodeDto;", "", "<init>", "(Ljava/lang/String;I)V", "RU", "US", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CountryCodeDto {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CountryCodeDto[] $VALUES;

    /* renamed from: RU */
    public static final CountryCodeDto f40524RU = new CountryCodeDto("RU", 0);

    /* renamed from: US */
    public static final CountryCodeDto f40525US = new CountryCodeDto("US", 1);

    /* renamed from: com.yandex.pay.core.network.models.api.CountryCodeDto$a */
    public /* synthetic */ class C13611a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40526a;

        static {
            int[] iArr = new int[CountryCodeDto.values().length];
            try {
                iArr[CountryCodeDto.f40524RU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CountryCodeDto.f40525US.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40526a = iArr;
        }
    }

    private static final /* synthetic */ CountryCodeDto[] $values() {
        return new CountryCodeDto[]{f40524RU, f40525US};
    }

    static {
        CountryCodeDto[] countryCodeDtoArr$values = $values();
        $VALUES = countryCodeDtoArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(countryCodeDtoArr$values);
    }

    private CountryCodeDto(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<CountryCodeDto> getEntries() {
        return $ENTRIES;
    }

    public static CountryCodeDto valueOf(String str) {
        return (CountryCodeDto) Enum.valueOf(CountryCodeDto.class, str);
    }

    public static CountryCodeDto[] values() {
        return (CountryCodeDto[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        int i11 = C13611a.f40526a[ordinal()];
        if (i11 == 1) {
            return "ru";
        }
        if (i11 == 2) {
            return "us";
        }
        throw new NoWhenBranchMatchedException();
    }
}
