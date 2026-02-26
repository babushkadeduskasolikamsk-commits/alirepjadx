package com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network;

import com.aliexpress.aer.core.network.model.request.AbstractConfiguration;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.a */
/* loaded from: classes4.dex */
public final class C5017a extends AbstractConfiguration {

    /* renamed from: a */
    public static final C5017a f17723a = new C5017a();

    /* renamed from: b */
    public static final CachePolicy f17724b = CachePolicy.ClientDefault.INSTANCE;

    /* renamed from: c */
    public static final RetryPolicy f17725c = RetryPolicy.INSTANCE.getDefault();

    /* renamed from: d */
    public static final long f17726d = 10000;

    /* renamed from: e */
    public static final String f17727e = "Fusion";

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public CachePolicy getCachePolicy() {
        return f17724b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public String getKey() {
        return f17727e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public RetryPolicy getRetryPolicy() {
        return f17725c;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public long getTimeout() {
        return f17726d;
    }
}
