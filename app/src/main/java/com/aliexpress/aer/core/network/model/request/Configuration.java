package com.aliexpress.aer.core.network.model.request;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/Configuration;", "", "interceptors", "", "Lcom/aliexpress/aer/core/network/model/request/AerInterceptor;", "getInterceptors", "()Ljava/util/Set;", "certificates", "", "getCertificates", "cachePolicy", "Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy;", "getCachePolicy", "()Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy;", "retryPolicy", "Lcom/aliexpress/aer/core/network/model/request/parts/RetryPolicy;", "getRetryPolicy", "()Lcom/aliexpress/aer/core/network/model/request/parts/RetryPolicy;", MtopJSBridge.MtopJSParam.TIMEOUT, "", "getTimeout", "()J", ExperimentGroupDO.COLUMN_KEY, "", "getKey", "()Ljava/lang/String;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public interface Configuration {
    @NotNull
    CachePolicy getCachePolicy();

    @NotNull
    Set<Integer> getCertificates();

    @NotNull
    Set<AerInterceptor> getInterceptors();

    @NotNull
    String getKey();

    @NotNull
    RetryPolicy getRetryPolicy();

    long getTimeout();
}
