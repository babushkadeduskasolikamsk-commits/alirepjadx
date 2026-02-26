package p187eh;

import com.aliexpress.aer.core.network.model.request.AbstractConfiguration;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5214a;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5220c;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.RetryInterceptor;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.AbIdInterceptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p298ih.C15397e;
import p392lh.C18925a;
import p461oh.C19670f;
import p555rh.C20818b;

/* renamed from: eh.c */
/* loaded from: classes.dex */
public final class C14253c extends AbstractConfiguration {

    /* renamed from: a */
    public static final C14253c f42083a;

    /* renamed from: b */
    public static final String f42084b;

    /* renamed from: c */
    public static final CachePolicy f42085c;

    /* renamed from: d */
    public static final RetryPolicy f42086d;

    /* renamed from: e */
    public static final long f42087e;

    static {
        C14253c c14253c = new C14253c();
        f42083a = c14253c;
        f42084b = "Mixer";
        f42085c = CachePolicy.ClientDefault.INSTANCE;
        f42086d = RetryPolicy.INSTANCE.getDefault();
        f42087e = 10000L;
        c14253c.interceptors(new Function1() { // from class: eh.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C14253c.m50325b((C20818b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final Unit m50325b(C20818b interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
        interceptors.m66667b(new AbIdInterceptor());
        interceptors.m66667b(C15397e.f45480a);
        interceptors.m66667b(C5220c.f18101a);
        interceptors.m66667b(RetryInterceptor.f18083a);
        interceptors.m66667b(C5214a.f18085a);
        interceptors.m66667b(C18925a.f55260a);
        C19670f c19670f = C19670f.f57658a;
        interceptors.m66667b(c19670f.m62798f());
        interceptors.m66667b(c19670f.m62797e());
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public CachePolicy getCachePolicy() {
        return f42085c;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public String getKey() {
        return f42084b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public RetryPolicy getRetryPolicy() {
        return f42086d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Configuration
    public long getTimeout() {
        return f42087e;
    }
}
