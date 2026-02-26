package com.aliexpress.aer.core.network.demo;

import com.aliexpress.aer.core.network.model.request.AbstractConfiguration;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;

/* renamed from: com.aliexpress.aer.core.network.demo.a */
/* loaded from: classes4.dex */
public final class C5187a extends AbstractConfiguration {

    /* renamed from: a */
    public final CachePolicy f18013a = CachePolicy.ClientDefault.INSTANCE;

    /* renamed from: b */
    public final RetryPolicy f18014b = RetryPolicy.INSTANCE.getDefault();

    /* renamed from: c */
    public final long f18015c = DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS;

    /* renamed from: d */
    public final String f18016d = "DemoAny";

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public CachePolicy getCachePolicy() {
        return this.f18013a;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public String getKey() {
        return this.f18016d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public RetryPolicy getRetryPolicy() {
        return this.f18014b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public long getTimeout() {
        return this.f18015c;
    }
}
