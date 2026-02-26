package com.yandex.pay.core.network.common;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/yandex/pay/core/network/common/RequestCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "FORBIDDEN", "FORBIDDEN_FRONTBACK", "UNAUTHORIZED", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class RequestCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RequestCode[] $VALUES;
    public static final RequestCode FORBIDDEN = new RequestCode("FORBIDDEN", 0, SecExceptionCode.SEC_ERROR_DYN_ENC_GET_SYS_PROPERTIES_FAILED);
    public static final RequestCode FORBIDDEN_FRONTBACK = new RequestCode("FORBIDDEN_FRONTBACK", 1, 1004);
    public static final RequestCode UNAUTHORIZED = new RequestCode("UNAUTHORIZED", 2, 401);
    private final int value;

    private static final /* synthetic */ RequestCode[] $values() {
        return new RequestCode[]{FORBIDDEN, FORBIDDEN_FRONTBACK, UNAUTHORIZED};
    }

    static {
        RequestCode[] requestCodeArr$values = $values();
        $VALUES = requestCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(requestCodeArr$values);
    }

    private RequestCode(String str, int i11, int i12) {
        this.value = i12;
    }

    @NotNull
    public static EnumEntries<RequestCode> getEntries() {
        return $ENTRIES;
    }

    public static RequestCode valueOf(String str) {
        return (RequestCode) Enum.valueOf(RequestCode.class, str);
    }

    public static RequestCode[] values() {
        return (RequestCode[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
