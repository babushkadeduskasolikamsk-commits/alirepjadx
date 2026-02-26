package com.aliexpress.aer.aernetwork.core.compatibility;

import com.aliexpress.aer.core.network.model.request.AbstractConfiguration;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5219b;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.AbIdInterceptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p555rh.C20818b;

/* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.h */
/* loaded from: classes.dex */
public final class C4602h extends AbstractConfiguration {

    /* renamed from: a */
    public static final C4602h f16730a;

    /* renamed from: b */
    public static final String f16731b;

    /* renamed from: c */
    public static final CachePolicy f16732c;

    /* renamed from: d */
    public static final RetryPolicy f16733d;

    /* renamed from: e */
    public static final long f16734e;

    static {
        C4602h c4602h = new C4602h();
        f16730a = c4602h;
        f16731b = "RedirectHandler";
        f16732c = CachePolicy.ClientDefault.INSTANCE;
        f16733d = RetryPolicy.INSTANCE.getDefault();
        f16734e = 10000L;
        c4602h.interceptors(new Function1() { // from class: com.aliexpress.aer.aernetwork.core.compatibility.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4602h.m19255b((C20818b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final Unit m19255b(C20818b interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
        interceptors.m66667b(new AbIdInterceptor());
        interceptors.m66667b(C5219b.f18100a);
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public CachePolicy getCachePolicy() {
        return f16732c;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public String getKey() {
        return f16731b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public RetryPolicy getRetryPolicy() {
        return f16733d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public long getTimeout() {
        return f16734e;
    }
}
