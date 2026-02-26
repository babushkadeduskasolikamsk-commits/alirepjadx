package com.yandex.pay.core.network.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/yandex/pay/core/network/common/NetworkScheme;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SCHEME_HTTPS", "SCHEME_NATIVE", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class NetworkScheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NetworkScheme[] $VALUES;
    public static final NetworkScheme SCHEME_HTTPS = new NetworkScheme("SCHEME_HTTPS", 0, "https");
    public static final NetworkScheme SCHEME_NATIVE = new NetworkScheme("SCHEME_NATIVE", 1, "native");

    @NotNull
    private final String value;

    private static final /* synthetic */ NetworkScheme[] $values() {
        return new NetworkScheme[]{SCHEME_HTTPS, SCHEME_NATIVE};
    }

    static {
        NetworkScheme[] networkSchemeArr$values = $values();
        $VALUES = networkSchemeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(networkSchemeArr$values);
    }

    private NetworkScheme(String str, int i11, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<NetworkScheme> getEntries() {
        return $ENTRIES;
    }

    public static NetworkScheme valueOf(String str) {
        return (NetworkScheme) Enum.valueOf(NetworkScheme.class, str);
    }

    public static NetworkScheme[] values() {
        return (NetworkScheme[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
