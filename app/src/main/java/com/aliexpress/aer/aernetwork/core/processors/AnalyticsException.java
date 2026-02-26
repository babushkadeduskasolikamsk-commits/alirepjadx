package com.aliexpress.aer.aernetwork.core.processors;

import com.aliexpress.common.p085io.net.akita.exception.AkException;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/aernetwork/core/processors/AnalyticsException;", "Lcom/aliexpress/common/io/net/akita/exception/AkException;", "traceId", "", "httpCode", "", "<init>", "(Ljava/lang/String;I)V", "getTraceId", "()Ljava/lang/String;", "getHttpCode", "()I", "aernetwork_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AnalyticsException extends AkException {
    private final int httpCode;

    @Nullable
    private final String traceId;

    public AnalyticsException(@Nullable String str, int i11) {
        super("Analytics request failed. Code = " + i11 + " traceId = " + str);
        this.traceId = str;
        this.httpCode = i11;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }

    @Nullable
    public final String getTraceId() {
        return this.traceId;
    }
}
