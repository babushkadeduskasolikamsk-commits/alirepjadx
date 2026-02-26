package com.aliexpress.aer.aernetwork.core.compatibility;

import com.aliexpress.aer.core.network.model.request.AbstractConfiguration;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5205d;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5221d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p555rh.C20818b;

/* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.c */
/* loaded from: classes.dex */
public final class C4597c extends AbstractConfiguration {

    /* renamed from: a */
    public static final C4597c f16697a;

    /* renamed from: b */
    public static final String f16698b;

    /* renamed from: c */
    public static final CachePolicy f16699c;

    /* renamed from: d */
    public static final RetryPolicy f16700d;

    /* renamed from: e */
    public static final long f16701e;

    static {
        C4597c c4597c = new C4597c();
        f16697a = c4597c;
        f16698b = "Analytics";
        f16699c = CachePolicy.ClientDefault.INSTANCE;
        f16700d = RetryPolicy.INSTANCE.getDefault();
        f16701e = 10000L;
        c4597c.interceptors(new Function1() { // from class: com.aliexpress.aer.aernetwork.core.compatibility.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4597c.m19237b((C20818b) obj);
            }
        });
    }

    /* renamed from: b */
    public static final Unit m19237b(C20818b interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
        interceptors.m66667b(C5221d.f18102a);
        interceptors.m66667b(new C5205d(false));
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public CachePolicy getCachePolicy() {
        return f16699c;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public String getKey() {
        return f16698b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public RetryPolicy getRetryPolicy() {
        return f16700d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public long getTimeout() {
        return f16701e;
    }
}
