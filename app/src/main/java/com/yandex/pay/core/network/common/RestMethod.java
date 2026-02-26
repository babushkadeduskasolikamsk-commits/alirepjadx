package com.yandex.pay.core.network.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lcom/yandex/pay/core/network/common/RestMethod;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "GET", "POST", "PUT", "DELETE", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class RestMethod {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RestMethod[] $VALUES;

    @NotNull
    private final String value;
    public static final RestMethod GET = new RestMethod("GET", 0, "GET");
    public static final RestMethod POST = new RestMethod("POST", 1, "POST");
    public static final RestMethod PUT = new RestMethod("PUT", 2, "PUT");
    public static final RestMethod DELETE = new RestMethod("DELETE", 3, "DELETE");

    private static final /* synthetic */ RestMethod[] $values() {
        return new RestMethod[]{GET, POST, PUT, DELETE};
    }

    static {
        RestMethod[] restMethodArr$values = $values();
        $VALUES = restMethodArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(restMethodArr$values);
    }

    private RestMethod(String str, int i11, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<RestMethod> getEntries() {
        return $ENTRIES;
    }

    public static RestMethod valueOf(String str) {
        return (RestMethod) Enum.valueOf(RestMethod.class, str);
    }

    public static RestMethod[] values() {
        return (RestMethod[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
