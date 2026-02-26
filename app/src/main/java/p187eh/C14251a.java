package p187eh;

import com.aliexpress.aer.core.network.model.request.AbstractConfiguration;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;

/* renamed from: eh.a */
/* loaded from: classes.dex */
public class C14251a extends AbstractConfiguration {

    /* renamed from: a */
    public final String f42079a = "Empty";

    /* renamed from: b */
    public final CachePolicy f42080b = CachePolicy.ClientDefault.INSTANCE;

    /* renamed from: c */
    public final RetryPolicy f42081c = RetryPolicy.INSTANCE.getDefault();

    /* renamed from: d */
    public final long f42082d = 10000;

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public CachePolicy getCachePolicy() {
        return this.f42080b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public String getKey() {
        return this.f42079a;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public RetryPolicy getRetryPolicy() {
        return this.f42081c;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public long getTimeout() {
        return this.f42082d;
    }
}
