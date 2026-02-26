package gh;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p555rh.C20818b;
import p555rh.C20819c;
import p555rh.C20820d;

/* renamed from: gh.d */
/* loaded from: classes.dex */
public final class C14851d implements RequestBuilder {

    /* renamed from: a */
    public final C20818b f43916a;

    /* renamed from: b */
    public final C20819c f43917b;

    /* renamed from: c */
    public final C20820d f43918c;

    /* renamed from: d */
    public Map f43919d;

    /* renamed from: e */
    public Map f43920e;

    /* renamed from: f */
    public Domain f43921f;

    /* renamed from: g */
    public String f43922g;

    /* renamed from: h */
    public final C20819c f43923h;

    /* renamed from: i */
    public final C20818b f43924i;

    public C14851d(C20818b interceptorStorage, C20819c optionsStorage, C20820d pathBuilder) {
        Intrinsics.checkNotNullParameter(interceptorStorage, "interceptorStorage");
        Intrinsics.checkNotNullParameter(optionsStorage, "optionsStorage");
        Intrinsics.checkNotNullParameter(pathBuilder, "pathBuilder");
        this.f43916a = interceptorStorage;
        this.f43917b = optionsStorage;
        this.f43918c = pathBuilder;
        this.f43919d = new LinkedHashMap();
        this.f43920e = new LinkedHashMap();
        this.f43923h = getOptionsStorage();
        this.f43924i = getInterceptorStorage();
    }

    /* renamed from: a */
    public final Domain m52091a() {
        return this.f43921f;
    }

    /* renamed from: b */
    public final Map m52092b() {
        Map map = this.f43920e;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    /* renamed from: c */
    public final Set m52093c() {
        return this.f43924i.m66666a();
    }

    /* renamed from: d */
    public final String m52094d() {
        return this.f43922g;
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public void domain(Function0 domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.f43921f = (Domain) domain.invoke();
    }

    /* renamed from: e */
    public final Set m52095e() {
        return this.f43923h.m66668a();
    }

    /* renamed from: f */
    public final Map m52096f() {
        Map map = this.f43919d;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    /* renamed from: g */
    public final String m52097g() {
        return getPathBuilder().m66671b();
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public C20818b getInterceptorStorage() {
        return this.f43916a;
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public C20819c getOptionsStorage() {
        return this.f43917b;
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public C20820d getPathBuilder() {
        return this.f43918c;
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public void headers(Map headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f43920e.putAll(headers);
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public Set interceptors(Function1 interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        interceptors.invoke(getInterceptorStorage());
        return getInterceptorStorage().m66666a();
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public void key(Function0 key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f43922g = (String) key.invoke();
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public Set options(Function1 options) {
        Intrinsics.checkNotNullParameter(options, "options");
        options.invoke(getOptionsStorage());
        return getOptionsStorage().m66668a();
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public void params(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f43919d.putAll(params);
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public void path(Function0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        getPathBuilder().m66672c(path);
    }

    @Override // com.aliexpress.aer.core.network.model.request.RequestBuilder
    public void segment(Function0 segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        getPathBuilder().m66670a(segment);
    }

    public /* synthetic */ C14851d(C20818b c20818b, C20819c c20819c, C20820d c20820d, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new C20818b() : c20818b, (i11 & 2) != 0 ? new C20819c() : c20819c, (i11 & 4) != 0 ? new C20820d() : c20820d);
    }
}
