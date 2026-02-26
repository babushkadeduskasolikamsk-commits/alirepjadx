package com.yandex.pay.core.network.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import okhttp3.C19767v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\f¨\u0006\r"}, m57991d2 = {"Lcom/yandex/pay/core/network/common/MimeType;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lokhttp3/v;", "asMediaType", "()Lokhttp3/v;", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "APPLICATION_JSON", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class MimeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MimeType[] $VALUES;
    public static final MimeType APPLICATION_JSON = new MimeType("APPLICATION_JSON", 0, com.aliexpress.aer.core.network.model.request.parts.MimeType.JSON);

    @NotNull
    private final String value;

    private static final /* synthetic */ MimeType[] $values() {
        return new MimeType[]{APPLICATION_JSON};
    }

    static {
        MimeType[] mimeTypeArr$values = $values();
        $VALUES = mimeTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mimeTypeArr$values);
    }

    private MimeType(String str, int i11, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<MimeType> getEntries() {
        return $ENTRIES;
    }

    public static MimeType valueOf(String str) {
        return (MimeType) Enum.valueOf(MimeType.class, str);
    }

    public static MimeType[] values() {
        return (MimeType[]) $VALUES.clone();
    }

    @Nullable
    public final C19767v asMediaType() {
        return C19767v.f58299g.m63553b(this.value);
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
