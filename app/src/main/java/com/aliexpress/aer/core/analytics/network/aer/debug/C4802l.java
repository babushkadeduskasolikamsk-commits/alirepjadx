package com.aliexpress.aer.core.analytics.network.aer.debug;

import com.aliexpress.aer.core.network.model.request.AbstractConfiguration;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5205d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p555rh.C20818b;

/* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.l */
/* loaded from: classes4.dex */
public final class C4802l extends AbstractConfiguration {

    /* renamed from: a */
    public static final C4802l f17216a;

    /* renamed from: b */
    public static final String f17217b;

    /* renamed from: c */
    public static final CachePolicy f17218c;

    /* renamed from: d */
    public static final RetryPolicy f17219d;

    /* renamed from: e */
    public static final long f17220e;

    static {
        C4802l c4802l = new C4802l();
        f17216a = c4802l;
        f17217b = "AnalyticsConsole";
        f17218c = CachePolicy.ClientDefault.INSTANCE;
        f17219d = RetryPolicy.INSTANCE.getDefault();
        f17220e = 10000L;
        c4802l.interceptors(new Function1() { // from class: com.aliexpress.aer.core.analytics.network.aer.debug.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4802l.m20039b((C20818b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final Unit m20039b(C20818b interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
        interceptors.m66667b(new C5205d(true));
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public CachePolicy getCachePolicy() {
        return f17218c;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public String getKey() {
        return f17217b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public RetryPolicy getRetryPolicy() {
        return f17219d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public long getTimeout() {
        return f17220e;
    }
}
