package com.aliexpress.aer.core.network.model.request;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p555rh.C20817a;
import p555rh.C20818b;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\b\u001a\u00020\u00062\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/AbstractConfiguration;", "Lcom/aliexpress/aer/core/network/model/request/Configuration;", "<init>", "()V", "Lkotlin/Function1;", "Lrh/b;", "", "Lkotlin/ExtensionFunctionType;", "interceptors", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "", "certificate", "(Lkotlin/jvm/functions/Function0;)V", "interceptorStorage", "Lrh/b;", "Lrh/a;", "certificateStorage", "Lrh/a;", "", "getCertificates", "()Ljava/util/Set;", "certificates", "Lcom/aliexpress/aer/core/network/model/request/AerInterceptor;", "getInterceptors", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class AbstractConfiguration implements Configuration {

    @NotNull
    private final C20818b interceptorStorage = new C20818b();

    @NotNull
    private final C20817a certificateStorage = new C20817a();

    public final void certificate(@NotNull Function0<Integer> certificate) {
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        this.certificateStorage.m66664a(certificate.invoke().intValue());
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    @NotNull
    public final Set<Integer> getCertificates() {
        return this.certificateStorage.m66665b();
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    @NotNull
    public final Set<AerInterceptor> getInterceptors() {
        return this.interceptorStorage.m66666a();
    }

    public final void interceptors(@NotNull Function1<? super C20818b, Unit> interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        interceptors.invoke(this.interceptorStorage);
    }
}
