package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import okhttp3.C19729s;
import okhttp3.C19730t;
import okhttp3.C19767v;
import okhttp3.C19768w;
import okhttp3.C19770y;
import retrofit2.AbstractC20794o;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HEAD;
import retrofit2.http.HTTP;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Headers;
import retrofit2.http.Multipart;
import retrofit2.http.OPTIONS;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.QueryName;
import retrofit2.http.Tag;
import retrofit2.http.Url;

/* renamed from: retrofit2.t */
/* loaded from: classes6.dex */
public final class C20799t {

    /* renamed from: a */
    public final Method f61501a;

    /* renamed from: b */
    public final C19730t f61502b;

    /* renamed from: c */
    public final String f61503c;

    /* renamed from: d */
    public final String f61504d;

    /* renamed from: e */
    public final C19729s f61505e;

    /* renamed from: f */
    public final C19767v f61506f;

    /* renamed from: g */
    public final boolean f61507g;

    /* renamed from: h */
    public final boolean f61508h;

    /* renamed from: i */
    public final boolean f61509i;

    /* renamed from: j */
    public final AbstractC20794o[] f61510j;

    /* renamed from: k */
    public final boolean f61511k;

    /* renamed from: retrofit2.t$a */
    public static final class a {

        /* renamed from: x */
        public static final Pattern f61512x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: y */
        public static final Pattern f61513y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* renamed from: a */
        public final C20801v f61514a;

        /* renamed from: b */
        public final Method f61515b;

        /* renamed from: c */
        public final Annotation[] f61516c;

        /* renamed from: d */
        public final Annotation[][] f61517d;

        /* renamed from: e */
        public final Type[] f61518e;

        /* renamed from: f */
        public boolean f61519f;

        /* renamed from: g */
        public boolean f61520g;

        /* renamed from: h */
        public boolean f61521h;

        /* renamed from: i */
        public boolean f61522i;

        /* renamed from: j */
        public boolean f61523j;

        /* renamed from: k */
        public boolean f61524k;

        /* renamed from: l */
        public boolean f61525l;

        /* renamed from: m */
        public boolean f61526m;

        /* renamed from: n */
        public String f61527n;

        /* renamed from: o */
        public boolean f61528o;

        /* renamed from: p */
        public boolean f61529p;

        /* renamed from: q */
        public boolean f61530q;

        /* renamed from: r */
        public String f61531r;

        /* renamed from: s */
        public C19729s f61532s;

        /* renamed from: t */
        public C19767v f61533t;

        /* renamed from: u */
        public Set f61534u;

        /* renamed from: v */
        public AbstractC20794o[] f61535v;

        /* renamed from: w */
        public boolean f61536w;

        public a(C20801v c20801v, Method method) {
            this.f61514a = c20801v;
            this.f61515b = method;
            this.f61516c = method.getAnnotations();
            this.f61518e = method.getGenericParameterTypes();
            this.f61517d = method.getParameterAnnotations();
        }

        /* renamed from: a */
        public static Class m66588a(Class cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        /* renamed from: h */
        public static Set m66589h(String str) {
            Matcher matcher = f61512x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* renamed from: b */
        public C20799t m66590b() {
            for (Annotation annotation : this.f61516c) {
                m66593e(annotation);
            }
            if (this.f61527n == null) {
                throw AbstractC20803x.m66635m(this.f61515b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f61528o) {
                if (this.f61530q) {
                    throw AbstractC20803x.m66635m(this.f61515b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f61529p) {
                    throw AbstractC20803x.m66635m(this.f61515b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f61517d.length;
            this.f61535v = new AbstractC20794o[length];
            int i11 = length - 1;
            int i12 = 0;
            while (true) {
                boolean z11 = true;
                if (i12 >= length) {
                    break;
                }
                AbstractC20794o[] abstractC20794oArr = this.f61535v;
                Type type = this.f61518e[i12];
                Annotation[] annotationArr = this.f61517d[i12];
                if (i12 != i11) {
                    z11 = false;
                }
                abstractC20794oArr[i12] = m66594f(i12, type, annotationArr, z11);
                i12++;
            }
            if (this.f61531r == null && !this.f61526m) {
                throw AbstractC20803x.m66635m(this.f61515b, "Missing either @%s URL or @Url parameter.", this.f61527n);
            }
            boolean z12 = this.f61529p;
            if (!z12 && !this.f61530q && !this.f61528o && this.f61521h) {
                throw AbstractC20803x.m66635m(this.f61515b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z12 && !this.f61519f) {
                throw AbstractC20803x.m66635m(this.f61515b, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f61530q || this.f61520g) {
                return new C20799t(this);
            }
            throw AbstractC20803x.m66635m(this.f61515b, "Multipart method must contain at least one @Part.", new Object[0]);
        }

        /* renamed from: c */
        public final C19729s m66591c(String[] strArr) {
            C19729s.a aVar = new C19729s.a();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw AbstractC20803x.m66635m(this.f61515b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f61533t = C19767v.m63547e(strTrim);
                    } catch (IllegalArgumentException e11) {
                        throw AbstractC20803x.m66636n(this.f61515b, e11, "Malformed content type: %s", strTrim);
                    }
                } else {
                    aVar.m63271b(strSubstring, strTrim);
                }
            }
            return aVar.m63276g();
        }

        /* renamed from: d */
        public final void m66592d(String str, String str2, boolean z11) {
            String str3 = this.f61527n;
            if (str3 != null) {
                throw AbstractC20803x.m66635m(this.f61515b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f61527n = str;
            this.f61528o = z11;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f61512x.matcher(strSubstring).find()) {
                    throw AbstractC20803x.m66635m(this.f61515b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f61531r = str2;
            this.f61534u = m66589h(str2);
        }

        /* renamed from: e */
        public final void m66593e(Annotation annotation) {
            if (annotation instanceof DELETE) {
                m66592d("DELETE", ((DELETE) annotation).value(), false);
                return;
            }
            if (annotation instanceof GET) {
                m66592d("GET", ((GET) annotation).value(), false);
                return;
            }
            if (annotation instanceof HEAD) {
                m66592d("HEAD", ((HEAD) annotation).value(), false);
                return;
            }
            if (annotation instanceof PATCH) {
                m66592d("PATCH", ((PATCH) annotation).value(), true);
                return;
            }
            if (annotation instanceof POST) {
                m66592d("POST", ((POST) annotation).value(), true);
                return;
            }
            if (annotation instanceof PUT) {
                m66592d("PUT", ((PUT) annotation).value(), true);
                return;
            }
            if (annotation instanceof OPTIONS) {
                m66592d("OPTIONS", ((OPTIONS) annotation).value(), false);
                return;
            }
            if (annotation instanceof HTTP) {
                HTTP http = (HTTP) annotation;
                m66592d(http.method(), http.path(), http.hasBody());
                return;
            }
            if (annotation instanceof Headers) {
                String[] strArrValue = ((Headers) annotation).value();
                if (strArrValue.length == 0) {
                    throw AbstractC20803x.m66635m(this.f61515b, "@Headers annotation is empty.", new Object[0]);
                }
                this.f61532s = m66591c(strArrValue);
                return;
            }
            if (annotation instanceof Multipart) {
                if (this.f61529p) {
                    throw AbstractC20803x.m66635m(this.f61515b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f61530q = true;
            } else if (annotation instanceof FormUrlEncoded) {
                if (this.f61530q) {
                    throw AbstractC20803x.m66635m(this.f61515b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f61529p = true;
            }
        }

        /* renamed from: f */
        public final AbstractC20794o m66594f(int i11, Type type, Annotation[] annotationArr, boolean z11) {
            AbstractC20794o abstractC20794o;
            if (annotationArr != null) {
                abstractC20794o = null;
                for (Annotation annotation : annotationArr) {
                    AbstractC20794o abstractC20794oM66595g = m66595g(i11, type, annotationArr, annotation);
                    if (abstractC20794oM66595g != null) {
                        if (abstractC20794o != null) {
                            throw AbstractC20803x.m66637o(this.f61515b, i11, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        abstractC20794o = abstractC20794oM66595g;
                    }
                }
            } else {
                abstractC20794o = null;
            }
            if (abstractC20794o != null) {
                return abstractC20794o;
            }
            if (z11) {
                try {
                    if (AbstractC20803x.m66630h(type) == Continuation.class) {
                        this.f61536w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw AbstractC20803x.m66637o(this.f61515b, i11, "No Retrofit annotation found.", new Object[0]);
        }

        /* renamed from: g */
        public final AbstractC20794o m66595g(int i11, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof Url) {
                m66597j(i11, type);
                if (this.f61526m) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f61522i) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f61523j) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f61524k) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f61525l) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f61531r != null) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@Url cannot be used with @%s URL", this.f61527n);
                }
                this.f61526m = true;
                if (type == C19730t.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new AbstractC20794o.p(this.f61515b, i11);
                }
                throw AbstractC20803x.m66637o(this.f61515b, i11, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof Path) {
                m66597j(i11, type);
                if (this.f61523j) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f61524k) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f61525l) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f61526m) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f61531r == null) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@Path can only be used with relative url on @%s", this.f61527n);
                }
                this.f61522i = true;
                Path path = (Path) annotation;
                String strValue = path.value();
                m66596i(i11, strValue);
                return new AbstractC20794o.k(this.f61515b, i11, strValue, this.f61514a.m66614i(type, annotationArr), path.encoded());
            }
            if (annotation instanceof Query) {
                m66597j(i11, type);
                Query query = (Query) annotation;
                String strValue2 = query.value();
                boolean zEncoded = query.encoded();
                Class clsM66630h = AbstractC20803x.m66630h(type);
                this.f61523j = true;
                if (!Iterable.class.isAssignableFrom(clsM66630h)) {
                    return clsM66630h.isArray() ? new AbstractC20794o.l(strValue2, this.f61514a.m66614i(m66588a(clsM66630h.getComponentType()), annotationArr), zEncoded).m66554b() : new AbstractC20794o.l(strValue2, this.f61514a.m66614i(type, annotationArr), zEncoded);
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC20794o.l(strValue2, this.f61514a.m66614i(AbstractC20803x.m66629g(0, (ParameterizedType) type), annotationArr), zEncoded).m66555c();
                }
                throw AbstractC20803x.m66637o(this.f61515b, i11, clsM66630h.getSimpleName() + " must include generic type (e.g., " + clsM66630h.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof QueryName) {
                m66597j(i11, type);
                boolean zEncoded2 = ((QueryName) annotation).encoded();
                Class clsM66630h2 = AbstractC20803x.m66630h(type);
                this.f61524k = true;
                if (!Iterable.class.isAssignableFrom(clsM66630h2)) {
                    return clsM66630h2.isArray() ? new AbstractC20794o.n(this.f61514a.m66614i(m66588a(clsM66630h2.getComponentType()), annotationArr), zEncoded2).m66554b() : new AbstractC20794o.n(this.f61514a.m66614i(type, annotationArr), zEncoded2);
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC20794o.n(this.f61514a.m66614i(AbstractC20803x.m66629g(0, (ParameterizedType) type), annotationArr), zEncoded2).m66555c();
                }
                throw AbstractC20803x.m66637o(this.f61515b, i11, clsM66630h2.getSimpleName() + " must include generic type (e.g., " + clsM66630h2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof QueryMap) {
                m66597j(i11, type);
                Class clsM66630h3 = AbstractC20803x.m66630h(type);
                this.f61525l = true;
                if (!Map.class.isAssignableFrom(clsM66630h3)) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeM66631i = AbstractC20803x.m66631i(type, clsM66630h3, Map.class);
                if (!(typeM66631i instanceof ParameterizedType)) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeM66631i;
                Type typeM66629g = AbstractC20803x.m66629g(0, parameterizedType);
                if (String.class == typeM66629g) {
                    return new AbstractC20794o.m(this.f61515b, i11, this.f61514a.m66614i(AbstractC20803x.m66629g(1, parameterizedType), annotationArr), ((QueryMap) annotation).encoded());
                }
                throw AbstractC20803x.m66637o(this.f61515b, i11, "@QueryMap keys must be of type String: " + typeM66629g, new Object[0]);
            }
            if (annotation instanceof Header) {
                m66597j(i11, type);
                String strValue3 = ((Header) annotation).value();
                Class clsM66630h4 = AbstractC20803x.m66630h(type);
                if (!Iterable.class.isAssignableFrom(clsM66630h4)) {
                    return clsM66630h4.isArray() ? new AbstractC20794o.f(strValue3, this.f61514a.m66614i(m66588a(clsM66630h4.getComponentType()), annotationArr)).m66554b() : new AbstractC20794o.f(strValue3, this.f61514a.m66614i(type, annotationArr));
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC20794o.f(strValue3, this.f61514a.m66614i(AbstractC20803x.m66629g(0, (ParameterizedType) type), annotationArr)).m66555c();
                }
                throw AbstractC20803x.m66637o(this.f61515b, i11, clsM66630h4.getSimpleName() + " must include generic type (e.g., " + clsM66630h4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof HeaderMap) {
                if (type == C19729s.class) {
                    return new AbstractC20794o.h(this.f61515b, i11);
                }
                m66597j(i11, type);
                Class clsM66630h5 = AbstractC20803x.m66630h(type);
                if (!Map.class.isAssignableFrom(clsM66630h5)) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type typeM66631i2 = AbstractC20803x.m66631i(type, clsM66630h5, Map.class);
                if (!(typeM66631i2 instanceof ParameterizedType)) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeM66631i2;
                Type typeM66629g2 = AbstractC20803x.m66629g(0, parameterizedType2);
                if (String.class == typeM66629g2) {
                    return new AbstractC20794o.g(this.f61515b, i11, this.f61514a.m66614i(AbstractC20803x.m66629g(1, parameterizedType2), annotationArr));
                }
                throw AbstractC20803x.m66637o(this.f61515b, i11, "@HeaderMap keys must be of type String: " + typeM66629g2, new Object[0]);
            }
            if (annotation instanceof Field) {
                m66597j(i11, type);
                if (!this.f61529p) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                Field field = (Field) annotation;
                String strValue4 = field.value();
                boolean zEncoded3 = field.encoded();
                this.f61519f = true;
                Class clsM66630h6 = AbstractC20803x.m66630h(type);
                if (!Iterable.class.isAssignableFrom(clsM66630h6)) {
                    return clsM66630h6.isArray() ? new AbstractC20794o.d(strValue4, this.f61514a.m66614i(m66588a(clsM66630h6.getComponentType()), annotationArr), zEncoded3).m66554b() : new AbstractC20794o.d(strValue4, this.f61514a.m66614i(type, annotationArr), zEncoded3);
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC20794o.d(strValue4, this.f61514a.m66614i(AbstractC20803x.m66629g(0, (ParameterizedType) type), annotationArr), zEncoded3).m66555c();
                }
                throw AbstractC20803x.m66637o(this.f61515b, i11, clsM66630h6.getSimpleName() + " must include generic type (e.g., " + clsM66630h6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof FieldMap) {
                m66597j(i11, type);
                if (!this.f61529p) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class clsM66630h7 = AbstractC20803x.m66630h(type);
                if (!Map.class.isAssignableFrom(clsM66630h7)) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeM66631i3 = AbstractC20803x.m66631i(type, clsM66630h7, Map.class);
                if (!(typeM66631i3 instanceof ParameterizedType)) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeM66631i3;
                Type typeM66629g3 = AbstractC20803x.m66629g(0, parameterizedType3);
                if (String.class == typeM66629g3) {
                    InterfaceC20786g interfaceC20786gM66614i = this.f61514a.m66614i(AbstractC20803x.m66629g(1, parameterizedType3), annotationArr);
                    this.f61519f = true;
                    return new AbstractC20794o.e(this.f61515b, i11, interfaceC20786gM66614i, ((FieldMap) annotation).encoded());
                }
                throw AbstractC20803x.m66637o(this.f61515b, i11, "@FieldMap keys must be of type String: " + typeM66629g3, new Object[0]);
            }
            if (annotation instanceof Part) {
                m66597j(i11, type);
                if (!this.f61530q) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                Part part = (Part) annotation;
                this.f61520g = true;
                String strValue5 = part.value();
                Class clsM66630h8 = AbstractC20803x.m66630h(type);
                if (strValue5.isEmpty()) {
                    if (!Iterable.class.isAssignableFrom(clsM66630h8)) {
                        if (clsM66630h8.isArray()) {
                            if (C19768w.c.class.isAssignableFrom(clsM66630h8.getComponentType())) {
                                return AbstractC20794o.o.f61478a.m66554b();
                            }
                            throw AbstractC20803x.m66637o(this.f61515b, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (C19768w.c.class.isAssignableFrom(clsM66630h8)) {
                            return AbstractC20794o.o.f61478a;
                        }
                        throw AbstractC20803x.m66637o(this.f61515b, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (type instanceof ParameterizedType) {
                        if (C19768w.c.class.isAssignableFrom(AbstractC20803x.m66630h(AbstractC20803x.m66629g(0, (ParameterizedType) type)))) {
                            return AbstractC20794o.o.f61478a.m66555c();
                        }
                        throw AbstractC20803x.m66637o(this.f61515b, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    throw AbstractC20803x.m66637o(this.f61515b, i11, clsM66630h8.getSimpleName() + " must include generic type (e.g., " + clsM66630h8.getSimpleName() + "<String>)", new Object[0]);
                }
                C19729s c19729sM63261l = C19729s.m63261l("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", part.encoding());
                if (!Iterable.class.isAssignableFrom(clsM66630h8)) {
                    if (!clsM66630h8.isArray()) {
                        if (C19768w.c.class.isAssignableFrom(clsM66630h8)) {
                            throw AbstractC20803x.m66637o(this.f61515b, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new AbstractC20794o.i(this.f61515b, i11, c19729sM63261l, this.f61514a.m66612g(type, annotationArr, this.f61516c));
                    }
                    Class clsM66588a = m66588a(clsM66630h8.getComponentType());
                    if (C19768w.c.class.isAssignableFrom(clsM66588a)) {
                        throw AbstractC20803x.m66637o(this.f61515b, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC20794o.i(this.f61515b, i11, c19729sM63261l, this.f61514a.m66612g(clsM66588a, annotationArr, this.f61516c)).m66554b();
                }
                if (type instanceof ParameterizedType) {
                    Type typeM66629g4 = AbstractC20803x.m66629g(0, (ParameterizedType) type);
                    if (C19768w.c.class.isAssignableFrom(AbstractC20803x.m66630h(typeM66629g4))) {
                        throw AbstractC20803x.m66637o(this.f61515b, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC20794o.i(this.f61515b, i11, c19729sM63261l, this.f61514a.m66612g(typeM66629g4, annotationArr, this.f61516c)).m66555c();
                }
                throw AbstractC20803x.m66637o(this.f61515b, i11, clsM66630h8.getSimpleName() + " must include generic type (e.g., " + clsM66630h8.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof PartMap) {
                m66597j(i11, type);
                if (!this.f61530q) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.f61520g = true;
                Class clsM66630h9 = AbstractC20803x.m66630h(type);
                if (!Map.class.isAssignableFrom(clsM66630h9)) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type typeM66631i4 = AbstractC20803x.m66631i(type, clsM66630h9, Map.class);
                if (!(typeM66631i4 instanceof ParameterizedType)) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) typeM66631i4;
                Type typeM66629g5 = AbstractC20803x.m66629g(0, parameterizedType4);
                if (String.class == typeM66629g5) {
                    Type typeM66629g6 = AbstractC20803x.m66629g(1, parameterizedType4);
                    if (C19768w.c.class.isAssignableFrom(AbstractC20803x.m66630h(typeM66629g6))) {
                        throw AbstractC20803x.m66637o(this.f61515b, i11, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new AbstractC20794o.j(this.f61515b, i11, this.f61514a.m66612g(typeM66629g6, annotationArr, this.f61516c), ((PartMap) annotation).encoding());
                }
                throw AbstractC20803x.m66637o(this.f61515b, i11, "@PartMap keys must be of type String: " + typeM66629g5, new Object[0]);
            }
            if (annotation instanceof Body) {
                m66597j(i11, type);
                if (this.f61529p || this.f61530q) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.f61521h) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    InterfaceC20786g interfaceC20786gM66612g = this.f61514a.m66612g(type, annotationArr, this.f61516c);
                    this.f61521h = true;
                    return new AbstractC20794o.c(this.f61515b, i11, interfaceC20786gM66612g);
                } catch (RuntimeException e11) {
                    throw AbstractC20803x.m66638p(this.f61515b, e11, i11, "Unable to create @Body converter for %s", type);
                }
            }
            if (!(annotation instanceof Tag)) {
                return null;
            }
            m66597j(i11, type);
            Class clsM66630h10 = AbstractC20803x.m66630h(type);
            for (int i12 = i11 - 1; i12 >= 0; i12--) {
                AbstractC20794o abstractC20794o = this.f61535v[i12];
                if ((abstractC20794o instanceof AbstractC20794o.q) && ((AbstractC20794o.q) abstractC20794o).f61481a.equals(clsM66630h10)) {
                    throw AbstractC20803x.m66637o(this.f61515b, i11, "@Tag type " + clsM66630h10.getName() + " is duplicate of parameter #" + (i12 + 1) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new AbstractC20794o.q(clsM66630h10);
        }

        /* renamed from: i */
        public final void m66596i(int i11, String str) {
            if (!f61513y.matcher(str).matches()) {
                throw AbstractC20803x.m66637o(this.f61515b, i11, "@Path parameter name must match %s. Found: %s", f61512x.pattern(), str);
            }
            if (!this.f61534u.contains(str)) {
                throw AbstractC20803x.m66637o(this.f61515b, i11, "URL \"%s\" does not contain \"{%s}\".", this.f61531r, str);
            }
        }

        /* renamed from: j */
        public final void m66597j(int i11, Type type) {
            if (AbstractC20803x.m66632j(type)) {
                throw AbstractC20803x.m66637o(this.f61515b, i11, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public C20799t(a aVar) {
        this.f61501a = aVar.f61515b;
        this.f61502b = aVar.f61514a.f61542c;
        this.f61503c = aVar.f61527n;
        this.f61504d = aVar.f61531r;
        this.f61505e = aVar.f61532s;
        this.f61506f = aVar.f61533t;
        this.f61507g = aVar.f61528o;
        this.f61508h = aVar.f61529p;
        this.f61509i = aVar.f61530q;
        this.f61510j = aVar.f61535v;
        this.f61511k = aVar.f61536w;
    }

    /* renamed from: b */
    public static C20799t m66586b(C20801v c20801v, Method method) {
        return new a(c20801v, method).m66590b();
    }

    /* renamed from: a */
    public C19770y m66587a(Object[] objArr) {
        AbstractC20794o[] abstractC20794oArr = this.f61510j;
        int length = objArr.length;
        if (length != abstractC20794oArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + abstractC20794oArr.length + ")");
        }
        C20798s c20798s = new C20798s(this.f61503c, this.f61502b, this.f61504d, this.f61505e, this.f61506f, this.f61507g, this.f61508h, this.f61509i);
        if (this.f61511k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            arrayList.add(objArr[i11]);
            abstractC20794oArr[i11].mo66553a(c20798s, objArr[i11]);
        }
        return c20798s.m66583k().m63676j(C20791l.class, new C20791l(this.f61501a, arrayList)).m63668b();
    }
}
