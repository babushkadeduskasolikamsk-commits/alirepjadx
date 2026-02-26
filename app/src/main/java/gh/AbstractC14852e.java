package gh;

import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Protocol;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p016ah.C0234b;
import p158dh.C14049a;

/* renamed from: gh.e */
/* loaded from: classes.dex */
public abstract class AbstractC14852e implements Request {

    /* renamed from: a */
    public final C14851d f43925a;

    public /* synthetic */ AbstractC14852e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public final void m52098a(Function1 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.invoke(this.f43925a);
    }

    /* renamed from: b */
    public final String m52099b(Domain domain) {
        if (domain == null) {
            throw new IllegalArgumentException(("Domain not set for request " + this).toString());
        }
        String strM49694a = C14049a.m49694a(C0234b.f584a.m769b(), domain);
        if (!(strM49694a == null || strM49694a.length() == 0)) {
            return strM49694a;
        }
        throw new IllegalArgumentException(("Endpoint couldn't be null or empty, check your domain: " + domain).toString());
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public CachePolicy getCachePolicy() {
        return Request.DefaultImpls.getCachePolicy(this);
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public final String getDomain() {
        return m52099b(this.f43925a.m52091a());
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public final Map getHeaders() {
        return this.f43925a.m52092b();
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public final Set getInterceptors() {
        return this.f43925a.m52093c();
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public final String getKey() {
        String strM52094d = this.f43925a.m52094d();
        if (strM52094d != null) {
            return strM52094d;
        }
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public final Set getOptions() {
        return this.f43925a.m52095e();
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public final String getPath() {
        return this.f43925a.m52097g();
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Protocol getProtocol() {
        return Request.DefaultImpls.getProtocol(this);
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public final Map getQueryParams() {
        return this.f43925a.m52096f();
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public RetryPolicy getRetryPolicy() {
        return Request.DefaultImpls.getRetryPolicy(this);
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public long getTimeout() {
        return Request.DefaultImpls.getTimeout(this);
    }

    public AbstractC14852e() {
        this.f43925a = new C14851d(null, null, null, 7, null);
    }
}
