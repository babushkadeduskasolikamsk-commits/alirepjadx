package okhttp3;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import hc0.AbstractC15098b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kc0.C17735f;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.C19729s;

/* renamed from: okhttp3.y */
/* loaded from: classes3.dex */
public final class C19770y {

    /* renamed from: a */
    public C19692d f58387a;

    /* renamed from: b */
    public final C19730t f58388b;

    /* renamed from: c */
    public final String f58389c;

    /* renamed from: d */
    public final C19729s f58390d;

    /* renamed from: e */
    public final AbstractC19771z f58391e;

    /* renamed from: f */
    public final Map f58392f;

    public C19770y(C19730t url, String method, C19729s headers, AbstractC19771z abstractC19771z, Map tags) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.f58388b = url;
        this.f58389c = method;
        this.f58390d = headers;
        this.f58391e = abstractC19771z;
        this.f58392f = tags;
    }

    /* renamed from: a */
    public final AbstractC19771z m63655a() {
        return this.f58391e;
    }

    /* renamed from: b */
    public final C19692d m63656b() {
        C19692d c19692d = this.f58387a;
        if (c19692d != null) {
            return c19692d;
        }
        C19692d c19692dM62951b = C19692d.f57768p.m62951b(this.f58390d);
        this.f58387a = c19692dM62951b;
        return c19692dM62951b;
    }

    /* renamed from: c */
    public final Map m63657c() {
        return this.f58392f;
    }

    /* renamed from: d */
    public final String m63658d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f58390d.m63262b(name);
    }

    /* renamed from: e */
    public final List m63659e(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f58390d.m63269q(name);
    }

    /* renamed from: f */
    public final C19729s m63660f() {
        return this.f58390d;
    }

    /* renamed from: g */
    public final boolean m63661g() {
        return this.f58388b.m63299j();
    }

    /* renamed from: h */
    public final String m63662h() {
        return this.f58389c;
    }

    /* renamed from: i */
    public final a m63663i() {
        return new a(this);
    }

    /* renamed from: j */
    public final Object m63664j() {
        return m63665k(Object.class);
    }

    /* renamed from: k */
    public final Object m63665k(Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return type.cast(this.f58392f.get(type));
    }

    /* renamed from: l */
    public final C19730t m63666l() {
        return this.f58388b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request{method=");
        sb2.append(this.f58389c);
        sb2.append(", url=");
        sb2.append(this.f58388b);
        if (this.f58390d.size() != 0) {
            sb2.append(", headers=[");
            int i11 = 0;
            for (Object obj : this.f58390d) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                if (i11 > 0) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb2.append(str);
                sb2.append(':');
                sb2.append(str2);
                i11 = i12;
            }
            sb2.append(']');
        }
        if (!this.f58392f.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(this.f58392f);
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: okhttp3.y$a */
    public static class a {

        /* renamed from: a */
        public C19730t f58393a;

        /* renamed from: b */
        public String f58394b;

        /* renamed from: c */
        public C19729s.a f58395c;

        /* renamed from: d */
        public AbstractC19771z f58396d;

        /* renamed from: e */
        public Map f58397e;

        public a() {
            this.f58397e = new LinkedHashMap();
            this.f58394b = "GET";
            this.f58395c = new C19729s.a();
        }

        /* renamed from: a */
        public a m63667a(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f58395c.m63271b(name, value);
            return this;
        }

        /* renamed from: b */
        public C19770y m63668b() {
            C19730t c19730t = this.f58393a;
            if (c19730t != null) {
                return new C19770y(c19730t, this.f58394b, this.f58395c.m63276g(), this.f58396d, AbstractC15098b.m52746R(this.f58397e));
            }
            throw new IllegalStateException("url == null");
        }

        /* renamed from: c */
        public a m63669c(C19692d cacheControl) {
            Intrinsics.checkNotNullParameter(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            return string.length() == 0 ? m63675i("Cache-Control") : m63671e("Cache-Control", string);
        }

        /* renamed from: d */
        public a m63670d() {
            return m63673g("GET", null);
        }

        /* renamed from: e */
        public a m63671e(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f58395c.m63280k(name, value);
            return this;
        }

        /* renamed from: f */
        public a m63672f(C19729s headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.f58395c = headers.m63266k();
            return this;
        }

        /* renamed from: g */
        public a m63673g(String method, AbstractC19771z abstractC19771z) {
            Intrinsics.checkNotNullParameter(method, "method");
            if (!(method.length() > 0)) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (abstractC19771z == null) {
                if (C17735f.m57725e(method)) {
                    throw new IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            } else if (!C17735f.m57724b(method)) {
                throw new IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            this.f58394b = method;
            this.f58396d = abstractC19771z;
            return this;
        }

        /* renamed from: h */
        public a m63674h(AbstractC19771z body) {
            Intrinsics.checkNotNullParameter(body, "body");
            return m63673g("POST", body);
        }

        /* renamed from: i */
        public a m63675i(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f58395c.m63279j(name);
            return this;
        }

        /* renamed from: j */
        public a m63676j(Class type, Object obj) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (obj == null) {
                this.f58397e.remove(type);
                return this;
            }
            if (this.f58397e.isEmpty()) {
                this.f58397e = new LinkedHashMap();
            }
            Map map = this.f58397e;
            Object objCast = type.cast(obj);
            Intrinsics.checkNotNull(objCast);
            map.put(type, objCast);
            return this;
        }

        /* renamed from: k */
        public a m63677k(Object obj) {
            return m63676j(Object.class, obj);
        }

        /* renamed from: l */
        public a m63678l(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (StringsKt.startsWith(url, "ws:", true)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("http:");
                String strSubstring = url.substring(3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring);
                url = sb2.toString();
            } else if (StringsKt.startsWith(url, "wss:", true)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("https:");
                String strSubstring2 = url.substring(4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                sb3.append(strSubstring2);
                url = sb3.toString();
            }
            return m63679m(C19730t.f58162l.m63354d(url));
        }

        /* renamed from: m */
        public a m63679m(C19730t url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f58393a = url;
            return this;
        }

        public a(C19770y request) {
            Map mutableMap;
            Intrinsics.checkNotNullParameter(request, "request");
            this.f58397e = new LinkedHashMap();
            this.f58393a = request.m63666l();
            this.f58394b = request.m63662h();
            this.f58396d = request.m63655a();
            if (request.m63657c().isEmpty()) {
                mutableMap = new LinkedHashMap();
            } else {
                mutableMap = MapsKt.toMutableMap(request.m63657c());
            }
            this.f58397e = mutableMap;
            this.f58395c = request.m63660f().m63266k();
        }
    }
}
