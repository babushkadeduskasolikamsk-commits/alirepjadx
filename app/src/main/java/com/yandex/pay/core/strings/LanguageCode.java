package com.yandex.pay.core.strings;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/yandex/pay/core/strings/LanguageCode;", "", "code", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "RU", "EN", "core-strings_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class LanguageCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LanguageCode[] $VALUES;

    @NotNull
    private final String code;

    /* renamed from: RU */
    public static final LanguageCode f40786RU = new LanguageCode("RU", 0, "ru");

    /* renamed from: EN */
    public static final LanguageCode f40785EN = new LanguageCode("EN", 1, "en");

    private static final /* synthetic */ LanguageCode[] $values() {
        return new LanguageCode[]{f40786RU, f40785EN};
    }

    static {
        LanguageCode[] languageCodeArr$values = $values();
        $VALUES = languageCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(languageCodeArr$values);
    }

    private LanguageCode(String str, int i11, String str2) {
        this.code = str2;
    }

    @NotNull
    public static EnumEntries<LanguageCode> getEntries() {
        return $ENTRIES;
    }

    public static LanguageCode valueOf(String str) {
        return (LanguageCode) Enum.valueOf(LanguageCode.class, str);
    }

    public static LanguageCode[] values() {
        return (LanguageCode[]) $VALUES.clone();
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
