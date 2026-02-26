package com.aliexpress.aer.core.network.model.request;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationPO;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Protocol;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u001e\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001aX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001dR\u0012\u0010!\u001a\u00020\"X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00065"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/Request;", "Response", "", ExperimentCognationPO.TYPE_DOMAIN, "", "getDomain", "()Ljava/lang/String;", "path", "getPath", "task", "Lcom/aliexpress/aer/core/network/model/request/parts/Task;", "getTask", "()Lcom/aliexpress/aer/core/network/model/request/parts/Task;", ExperimentGroupDO.COLUMN_KEY, "getKey", "queryParams", "", "getQueryParams", "()Ljava/util/Map;", "headers", "getHeaders", "responseClass", "Ljava/lang/Class;", "getResponseClass", "()Ljava/lang/Class;", "options", "", "Lcom/aliexpress/aer/core/network/model/request/parts/Options;", "getOptions", "()Ljava/util/Set;", "interceptors", "Lcom/aliexpress/aer/core/network/model/request/AerInterceptor;", "getInterceptors", "configuration", "Lcom/aliexpress/aer/core/network/model/request/Configuration;", "getConfiguration", "()Lcom/aliexpress/aer/core/network/model/request/Configuration;", "protocol", "Lcom/aliexpress/aer/core/network/model/request/parts/Protocol;", "getProtocol", "()Lcom/aliexpress/aer/core/network/model/request/parts/Protocol;", "cachePolicy", "Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy;", "getCachePolicy", "()Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy;", "retryPolicy", "Lcom/aliexpress/aer/core/network/model/request/parts/RetryPolicy;", "getRetryPolicy", "()Lcom/aliexpress/aer/core/network/model/request/parts/RetryPolicy;", MtopJSBridge.MtopJSParam.TIMEOUT, "", "getTimeout", "()J", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public interface Request<Response> {

    @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static <Response> CachePolicy getCachePolicy(@NotNull Request<Response> request) {
            return request.getConfiguration().getCachePolicy();
        }

        @NotNull
        public static <Response> Protocol getProtocol(@NotNull Request<Response> request) {
            return Protocol.HTTPS;
        }

        @NotNull
        public static <Response> RetryPolicy getRetryPolicy(@NotNull Request<Response> request) {
            return request.getConfiguration().getRetryPolicy();
        }

        public static <Response> long getTimeout(@NotNull Request<Response> request) {
            return request.getConfiguration().getTimeout();
        }
    }

    @NotNull
    CachePolicy getCachePolicy();

    @NotNull
    Configuration getConfiguration();

    @NotNull
    String getDomain();

    @NotNull
    Map<String, String> getHeaders();

    @NotNull
    Set<AerInterceptor> getInterceptors();

    @NotNull
    String getKey();

    @NotNull
    Set<Options> getOptions();

    @NotNull
    String getPath();

    @NotNull
    Protocol getProtocol();

    @NotNull
    Map<String, String> getQueryParams();

    @NotNull
    Class<Response> getResponseClass();

    @NotNull
    RetryPolicy getRetryPolicy();

    @NotNull
    Task getTask();

    long getTimeout();
}
