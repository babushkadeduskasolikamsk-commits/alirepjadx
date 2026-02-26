package com.aliexpress.aer.core.network.model.request;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationPO;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p555rh.C20818b;
import p555rh.C20819c;
import p555rh.C20820d;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0004\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0006J.\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\tH&¢\u0006\u0004\b\n\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0002H&¢\u0006\u0004\b\u000f\u0010\u0006J\u001d\u0010\u0010\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0010\u0010\u0006J\u001d\u0010\u0011\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0011\u0010\u0006J.\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\tH&¢\u0006\u0004\b\u0013\u0010\rJ#\u0010\u0016\u001a\u00020\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u00052\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0015H&¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/RequestBuilder;", "", "Lkotlin/Function0;", "", ExperimentGroupDO.COLUMN_KEY, "", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Lrh/b;", "Lkotlin/ExtensionFunctionType;", "interceptors", "", "Lcom/aliexpress/aer/core/network/model/request/AerInterceptor;", "(Lkotlin/jvm/functions/Function1;)Ljava/util/Set;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain;", ExperimentCognationPO.TYPE_DOMAIN, "segment", "path", "Lrh/c;", "options", "Lcom/aliexpress/aer/core/network/model/request/parts/Options;", "", "params", "(Ljava/util/Map;)V", "headers", "getInterceptorStorage", "()Lrh/b;", "interceptorStorage", "getOptionsStorage", "()Lrh/c;", "optionsStorage", "Lrh/d;", "getPathBuilder", "()Lrh/d;", "pathBuilder", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public interface RequestBuilder {
    void domain(@NotNull Function0<? extends Domain> domain);

    @NotNull
    C20818b getInterceptorStorage();

    @NotNull
    C20819c getOptionsStorage();

    @NotNull
    C20820d getPathBuilder();

    void headers(@NotNull Map<String, ? extends Object> headers);

    @NotNull
    Set<AerInterceptor> interceptors(@NotNull Function1<? super C20818b, Unit> interceptors);

    void key(@NotNull Function0<String> key);

    @NotNull
    Set<Options> options(@NotNull Function1<? super C20819c, Unit> options);

    void params(@NotNull Map<String, ? extends Object> params);

    void path(@NotNull Function0<String> path);

    void segment(@NotNull Function0<String> segment);
}
