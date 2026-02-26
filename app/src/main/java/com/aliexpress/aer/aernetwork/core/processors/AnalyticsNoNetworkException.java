package com.aliexpress.aer.aernetwork.core.processors;

import com.aliexpress.common.p085io.net.akita.exception.AkException;
import kotlin.Metadata;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lcom/aliexpress/aer/aernetwork/core/processors/AnalyticsNoNetworkException;", "Lcom/aliexpress/common/io/net/akita/exception/AkException;", "<init>", "()V", "aernetwork_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AnalyticsNoNetworkException extends AkException {
    public AnalyticsNoNetworkException() {
        super("Internet connection problems");
    }
}
