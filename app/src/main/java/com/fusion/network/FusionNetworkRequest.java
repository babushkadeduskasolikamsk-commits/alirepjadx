package com.fusion.network;

import com.taobao.accs.AccsClientConfig;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonElement;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p005a1.AbstractC0051k;
import p689vx.C22594a;
import p780yg.AbstractC23211a;
import va0.AbstractC22443a;

/* loaded from: classes.dex */
public final class FusionNetworkRequest {

    /* renamed from: m */
    public static final C8802b f27250m = new C8802b(null);

    /* renamed from: n */
    public static final C22594a f27251n = C22594a.f67201a;

    /* renamed from: o */
    public static final List f27252o = CollectionsKt.listOf((Object[]) new Long[]{400L, 401L, 429L});

    /* renamed from: a */
    public final String f27253a;

    /* renamed from: b */
    public final String f27254b;

    /* renamed from: c */
    public final Map f27255c;

    /* renamed from: d */
    public final AbstractC8803c f27256d;

    /* renamed from: e */
    public final Map f27257e;

    /* renamed from: f */
    public final Map f27258f;

    /* renamed from: g */
    public final String f27259g;

    /* renamed from: h */
    public final Protocol f27260h;

    /* renamed from: i */
    public final AbstractC8801a f27261i;

    /* renamed from: j */
    public final C8804d f27262j;

    /* renamed from: k */
    public final Long f27263k;

    /* renamed from: l */
    public final Lazy f27264l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/fusion/network/FusionNetworkRequest$Protocol;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "HTTPS", "HTTP", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Protocol {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Protocol[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;

        @NotNull
        private static final C22594a.c structure;
        public static final Protocol HTTPS = new Protocol("HTTPS", 0);
        public static final Protocol HTTP = new Protocol("HTTP", 1);

        /* renamed from: com.fusion.network.FusionNetworkRequest$Protocol$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final Protocol m33069a(Map dataMap) {
                Intrinsics.checkNotNullParameter(dataMap, "dataMap");
                C22594a.c unused = Protocol.structure;
                Object obj = dataMap.get("protocol");
                String strM60513h = obj != null ? AbstractC18807q.m60513h(obj) : null;
                C22594a.c unused2 = Protocol.structure;
                if (Intrinsics.areEqual(strM60513h, "https")) {
                    return Protocol.HTTPS;
                }
                C22594a.c unused3 = Protocol.structure;
                return Intrinsics.areEqual(strM60513h, OConstant.HTTP) ? Protocol.HTTP : Protocol.HTTPS;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ Protocol[] $values() {
            return new Protocol[]{HTTPS, HTTP};
        }

        static {
            Protocol[] protocolArr$values = $values();
            $VALUES = protocolArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(protocolArr$values);
            INSTANCE = new Companion(null);
            structure = C22594a.c.f67205a;
        }

        private Protocol(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Protocol> getEntries() {
            return $ENTRIES;
        }

        public static Protocol valueOf(String str) {
            return (Protocol) Enum.valueOf(Protocol.class, str);
        }

        public static Protocol[] values() {
            return (Protocol[]) $VALUES.clone();
        }
    }

    /* renamed from: com.fusion.network.FusionNetworkRequest$a */
    public static abstract class AbstractC8801a {

        /* renamed from: b */
        public static final c f27265b = new c(null);

        /* renamed from: c */
        public static final C22594a.a f27266c = C22594a.a.f67202a;

        /* renamed from: a */
        public final String f27267a;

        /* renamed from: com.fusion.network.FusionNetworkRequest$a$a */
        /* loaded from: classes4.dex */
        public static final class a extends AbstractC8801a {

            /* renamed from: d */
            public static final a f27268d = new a();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a() {
                super("cache_or_fail", null);
                C22594a.a unused = AbstractC8801a.f27266c;
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return -1950564035;
            }

            public String toString() {
                return "CacheOrFail";
            }
        }

        /* renamed from: com.fusion.network.FusionNetworkRequest$a$b */
        /* loaded from: classes4.dex */
        public static final class b extends AbstractC8801a {

            /* renamed from: d */
            public static final b f27269d = new b();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b() {
                super("cache_or_load", null);
                C22594a.a unused = AbstractC8801a.f27266c;
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -1950372091;
            }

            public String toString() {
                return "CacheOrLoad";
            }
        }

        /* renamed from: com.fusion.network.FusionNetworkRequest$a$c */
        public static final class c {
            public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final AbstractC8801a m33071a(Map dataMap) {
                Intrinsics.checkNotNullParameter(dataMap, "dataMap");
                C22594a.a unused = AbstractC8801a.f27266c;
                Object obj = dataMap.get("cachePolicy");
                String strM60513h = obj != null ? AbstractC18807q.m60513h(obj) : null;
                C22594a.a unused2 = AbstractC8801a.f27266c;
                if (Intrinsics.areEqual(strM60513h, AccsClientConfig.DEFAULT_CONFIGTAG)) {
                    return d.f27270d;
                }
                C22594a.a unused3 = AbstractC8801a.f27266c;
                if (Intrinsics.areEqual(strM60513h, "ignore_any_cache")) {
                    return e.f27271d;
                }
                C22594a.a unused4 = AbstractC8801a.f27266c;
                if (Intrinsics.areEqual(strM60513h, "cache_or_load")) {
                    return b.f27269d;
                }
                C22594a.a unused5 = AbstractC8801a.f27266c;
                return Intrinsics.areEqual(strM60513h, "cache_or_fail") ? a.f27268d : d.f27270d;
            }

            public c() {
            }
        }

        /* renamed from: com.fusion.network.FusionNetworkRequest$a$d */
        public static final class d extends AbstractC8801a {

            /* renamed from: d */
            public static final d f27270d = new d();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d() {
                super(AccsClientConfig.DEFAULT_CONFIGTAG, null);
                C22594a.a unused = AbstractC8801a.f27266c;
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof d);
            }

            public int hashCode() {
                return 695026363;
            }

            public String toString() {
                return "Default";
            }
        }

        /* renamed from: com.fusion.network.FusionNetworkRequest$a$e */
        /* loaded from: classes4.dex */
        public static final class e extends AbstractC8801a {

            /* renamed from: d */
            public static final e f27271d = new e();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e() {
                super("ignore_any_cache", null);
                C22594a.a unused = AbstractC8801a.f27266c;
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof e);
            }

            public int hashCode() {
                return -878955446;
            }

            public String toString() {
                return "IgnoreCache";
            }
        }

        public /* synthetic */ AbstractC8801a(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public AbstractC8801a(String str) {
            this.f27267a = str;
        }
    }

    /* renamed from: com.fusion.network.FusionNetworkRequest$b */
    public static final class C8802b {
        public /* synthetic */ C8802b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final String m33074c(Object obj) {
            JsonElement jsonElementM60506a = AbstractC18807q.m60506a(obj);
            if (jsonElementM60506a != null) {
                return AbstractC22443a.f66721d.mo65388b(JsonElement.INSTANCE.serializer(), jsonElementM60506a);
            }
            return null;
        }

        /* renamed from: d */
        public final Map m33075d(Map map) {
            C22594a unused = FusionNetworkRequest.f27251n;
            Object obj = map.get("extra");
            if (obj instanceof Map) {
                return (Map) obj;
            }
            return null;
        }

        /* renamed from: e */
        public final FusionNetworkRequest m33076e(Map dataMap) throws Throwable {
            Map mapEmptyMap;
            AbstractC8803c abstractC8803cM33084d;
            Map mapEmptyMap2;
            Intrinsics.checkNotNullParameter(dataMap, "dataMap");
            C22594a unused = FusionNetworkRequest.f27251n;
            String strM60513h = AbstractC18807q.m60513h(dataMap.get("baseUrl"));
            String str = (strM60513h == null || strM60513h.length() <= 0) ? null : strM60513h;
            C22594a unused2 = FusionNetworkRequest.f27251n;
            String strM60513h2 = AbstractC18807q.m60513h(dataMap.get("path"));
            C22594a unused3 = FusionNetworkRequest.f27251n;
            Object obj = dataMap.get("query");
            if (obj == null || (mapEmptyMap = m33078g(obj)) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Map map = mapEmptyMap;
            C22594a unused4 = FusionNetworkRequest.f27251n;
            Object obj2 = dataMap.get("method");
            if (obj2 == null || (abstractC8803cM33084d = AbstractC8803c.f27272b.m33084d(obj2)) == null) {
                throw new Throwable("Method is missing.");
            }
            C22594a unused5 = FusionNetworkRequest.f27251n;
            Object obj3 = dataMap.get("headers");
            if (obj3 == null || (mapEmptyMap2 = m33078g(obj3)) == null) {
                mapEmptyMap2 = MapsKt.emptyMap();
            }
            Map map2 = mapEmptyMap2;
            AbstractC8801a abstractC8801aM33071a = AbstractC8801a.f27265b.m33071a(dataMap);
            C22594a unused6 = FusionNetworkRequest.f27251n;
            Long lM60512g = AbstractC18807q.m60512g(dataMap.get(MtopJSBridge.MtopJSParam.TIMEOUT));
            C22594a unused7 = FusionNetworkRequest.f27251n;
            return new FusionNetworkRequest(str, strM60513h2, map, abstractC8803cM33084d, map2, m33075d(dataMap), AbstractC18807q.m60513h(dataMap.get("requestName")), Protocol.INSTANCE.m33069a(dataMap), abstractC8801aM33071a, C8804d.f27285f.m33102a(dataMap), lM60512g);
        }

        /* renamed from: f */
        public final List m33077f(Object obj) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                Long lM60512g = AbstractC18807q.m60512g(it.next());
                if (lM60512g != null) {
                    arrayList.add(lM60512g);
                }
            }
            return arrayList;
        }

        /* renamed from: g */
        public final Map m33078g(Object obj) {
            String strM60513h;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                String strM60513h2 = AbstractC18807q.m60513h(key);
                Pair pairM57998to = null;
                if (strM60513h2 != null && (strM60513h = AbstractC18807q.m60513h(value)) != null) {
                    pairM57998to = TuplesKt.m57998to(strM60513h2, strM60513h);
                }
                if (pairM57998to != null) {
                    arrayList.add(pairM57998to);
                }
            }
            return MapsKt.toMap(arrayList);
        }

        public C8802b() {
        }
    }

    /* renamed from: com.fusion.network.FusionNetworkRequest$c */
    public static abstract class AbstractC8803c {

        /* renamed from: b */
        public static final a f27272b = new a(null);

        /* renamed from: c */
        public static final C22594a.b f27273c = C22594a.b.f67203a;

        /* renamed from: a */
        public final String f27274a;

        /* renamed from: com.fusion.network.FusionNetworkRequest$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: b */
            public final Object m33082b(Map map) {
                C22594a.b unused = AbstractC8803c.f27273c;
                return map.get("postBody");
            }

            /* renamed from: c */
            public final String m33083c(Map map) {
                C22594a.b unused = AbstractC8803c.f27273c;
                Object obj = map.get("methodName");
                if (obj != null) {
                    return AbstractC18807q.m60513h(obj);
                }
                return null;
            }

            /* renamed from: d */
            public final AbstractC8803c m33084d(Object data) throws Throwable {
                Intrinsics.checkNotNullParameter(data, "data");
                String upperCase = null;
                Map map = data instanceof Map ? (Map) data : null;
                if (map == null) {
                    throw new Throwable("expected Map in " + data);
                }
                String strM33083c = m33083c(map);
                if (strM33083c != null) {
                    upperCase = strM33083c.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                }
                C22594a.b unused = AbstractC8803c.f27273c;
                if (Intrinsics.areEqual(upperCase, "GET")) {
                    return c.f27282d;
                }
                C22594a.b unused2 = AbstractC8803c.f27273c;
                if (!Intrinsics.areEqual(upperCase, "POST")) {
                    throw new Throwable("Unexpected method: " + data);
                }
                b bVarM33088c = b.f27275a.m33088c(map);
                String strM33074c = FusionNetworkRequest.f27250m.m33074c(m33082b(map));
                if (strM33074c != null) {
                    return new d(bVarM33088c, strM33074c);
                }
                throw new Throwable("POST method must have a body!");
            }

            public a() {
            }
        }

        /* renamed from: com.fusion.network.FusionNetworkRequest$c$b */
        public static abstract class b {

            /* renamed from: a */
            public static final a f27275a = new a(null);

            /* renamed from: b */
            public static final C22594a.b.a f27276b = C22594a.b.a.f67204a;

            /* renamed from: com.fusion.network.FusionNetworkRequest$c$b$a */
            public static final class a {
                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final String m33086a(Map map) {
                    C22594a.b unused = AbstractC8803c.f27273c;
                    Object obj = map.get("type");
                    if (obj != null) {
                        return AbstractC18807q.m60513h(obj);
                    }
                    return null;
                }

                /* renamed from: b */
                public final b m33087b(String str, Object obj) throws Throwable {
                    C22594a.b.a unused = b.f27276b;
                    if (Intrinsics.areEqual(str, "plain")) {
                        if (obj == null) {
                            obj = C18668a.INSTANCE;
                        }
                        return new f(obj);
                    }
                    C22594a.b.a unused2 = b.f27276b;
                    if (Intrinsics.areEqual(str, "json") || str == null) {
                        String strM33074c = FusionNetworkRequest.f27250m.m33074c(obj);
                        if (strM33074c != null) {
                            return new d(strM33074c);
                        }
                        throw new Throwable("Body for Json data type must be a String!");
                    }
                    C22594a.b.a unused3 = b.f27276b;
                    if (Intrinsics.areEqual(str, "form")) {
                        Map map = obj instanceof Map ? (Map) obj : null;
                        if (map != null) {
                            return new c(map);
                        }
                        throw new Throwable("Body for Form data type must be a Map!");
                    }
                    C22594a.b.a unused4 = b.f27276b;
                    if (Intrinsics.areEqual(str, "multipartForm")) {
                        String strM60513h = AbstractC18807q.m60513h(obj);
                        if (strM60513h != null) {
                            return new e(strM60513h);
                        }
                        throw new Throwable("Body for MultipartForm data type must be a String!");
                    }
                    C22594a.b.a unused5 = b.f27276b;
                    if (Intrinsics.areEqual(str, "file")) {
                        String strM60513h2 = AbstractC18807q.m60513h(obj);
                        if (strM60513h2 != null) {
                            return new C23688b(strM60513h2);
                        }
                        throw new Throwable("Body for File data type must be a String!");
                    }
                    throw new Throwable("Unexpected type: " + str);
                }

                /* renamed from: c */
                public final b m33088c(Map data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    return m33087b(m33086a(data), AbstractC8803c.f27272b.m33082b(data));
                }

                public a() {
                }
            }

            /* renamed from: com.fusion.network.FusionNetworkRequest$c$b$b, reason: collision with other inner class name */
            public static final class C23688b extends b {

                /* renamed from: c */
                public final String f27277c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C23688b(String filePath) {
                    super(null);
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                    this.f27277c = filePath;
                }

                /* renamed from: b */
                public final String m33089b() {
                    return this.f27277c;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23688b) && Intrinsics.areEqual(this.f27277c, ((C23688b) obj).f27277c);
                }

                public int hashCode() {
                    return this.f27277c.hashCode();
                }

                public String toString() {
                    return "File(filePath=" + this.f27277c + ")";
                }
            }

            /* renamed from: com.fusion.network.FusionNetworkRequest$c$b$c */
            public static final class c extends b {

                /* renamed from: c */
                public final Map f27278c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Map map) {
                    super(null);
                    Intrinsics.checkNotNullParameter(map, "map");
                    this.f27278c = map;
                }

                /* renamed from: b */
                public final Map m33090b() {
                    return this.f27278c;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f27278c, ((c) obj).f27278c);
                }

                public int hashCode() {
                    return this.f27278c.hashCode();
                }

                public String toString() {
                    return "Form(map=" + this.f27278c + ")";
                }
            }

            /* renamed from: com.fusion.network.FusionNetworkRequest$c$b$d */
            public static final class d extends b {

                /* renamed from: c */
                public final String f27279c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(String body) {
                    super(null);
                    Intrinsics.checkNotNullParameter(body, "body");
                    this.f27279c = body;
                }

                /* renamed from: b */
                public final String m33091b() {
                    return this.f27279c;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof d) && Intrinsics.areEqual(this.f27279c, ((d) obj).f27279c);
                }

                public int hashCode() {
                    return this.f27279c.hashCode();
                }

                public String toString() {
                    return "Json(body=" + this.f27279c + ")";
                }
            }

            /* renamed from: com.fusion.network.FusionNetworkRequest$c$b$e */
            /* loaded from: classes4.dex */
            public static final class e extends b {

                /* renamed from: c */
                public final String f27280c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(String filePath) {
                    super(null);
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                    this.f27280c = filePath;
                }

                /* renamed from: b */
                public final String m33092b() {
                    return this.f27280c;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof e) && Intrinsics.areEqual(this.f27280c, ((e) obj).f27280c);
                }

                public int hashCode() {
                    return this.f27280c.hashCode();
                }

                public String toString() {
                    return "MultipartForm(filePath=" + this.f27280c + ")";
                }
            }

            /* renamed from: com.fusion.network.FusionNetworkRequest$c$b$f */
            /* loaded from: classes4.dex */
            public static final class f extends b {

                /* renamed from: c */
                public final Object f27281c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(Object body) {
                    super(null);
                    Intrinsics.checkNotNullParameter(body, "body");
                    this.f27281c = body;
                }

                /* renamed from: b */
                public final Object m33093b() {
                    return this.f27281c;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof f) && Intrinsics.areEqual(this.f27281c, ((f) obj).f27281c);
                }

                public int hashCode() {
                    return this.f27281c.hashCode();
                }

                public String toString() {
                    return "Plain(body=" + this.f27281c + ")";
                }
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public b() {
            }
        }

        /* renamed from: com.fusion.network.FusionNetworkRequest$c$c */
        public static final class c extends AbstractC8803c {

            /* renamed from: d */
            public static final c f27282d = new c();

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c() {
                super("GET", null);
                C22594a.b unused = AbstractC8803c.f27273c;
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -1502394123;
            }

            public String toString() {
                return "GET";
            }
        }

        /* renamed from: com.fusion.network.FusionNetworkRequest$c$d */
        public static final class d extends AbstractC8803c {

            /* renamed from: d */
            public final b f27283d;

            /* renamed from: e */
            public final String f27284e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(b dataType, String bodyString) {
                super("POST", null);
                Intrinsics.checkNotNullParameter(dataType, "dataType");
                Intrinsics.checkNotNullParameter(bodyString, "bodyString");
                C22594a.b unused = AbstractC8803c.f27273c;
                this.f27283d = dataType;
                this.f27284e = bodyString;
            }

            /* renamed from: c */
            public final String m33094c() {
                return this.f27284e;
            }

            /* renamed from: d */
            public final b m33095d() {
                return this.f27283d;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.areEqual(this.f27283d, dVar.f27283d) && Intrinsics.areEqual(this.f27284e, dVar.f27284e);
            }

            public int hashCode() {
                return (this.f27283d.hashCode() * 31) + this.f27284e.hashCode();
            }

            public String toString() {
                return "POST(dataType=" + this.f27283d + ", bodyString=" + this.f27284e + ")";
            }
        }

        public /* synthetic */ AbstractC8803c(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        /* renamed from: b */
        public final String m33080b() {
            return this.f27274a;
        }

        public AbstractC8803c(String str) {
            this.f27274a = str;
        }
    }

    /* renamed from: com.fusion.network.FusionNetworkRequest$d */
    public static final class C8804d {

        /* renamed from: f */
        public static final a f27285f = new a(null);

        /* renamed from: g */
        public static final C22594a.d f27286g = C22594a.d.f67206a;

        /* renamed from: h */
        public static final C8804d f27287h = new C8804d(3, 1000, DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS, 2.0d, FusionNetworkRequest.f27252o);

        /* renamed from: a */
        public final long f27288a;

        /* renamed from: b */
        public final long f27289b;

        /* renamed from: c */
        public final long f27290c;

        /* renamed from: d */
        public final double f27291d;

        /* renamed from: e */
        public final List f27292e;

        /* renamed from: com.fusion.network.FusionNetworkRequest$d$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final C8804d m33102a(Map dataMap) {
                List listM33077f;
                Intrinsics.checkNotNullParameter(dataMap, "dataMap");
                C22594a.d unused = C8804d.f27286g;
                Long lM60512g = AbstractC18807q.m60512g(dataMap.get("retryPolicyCount"));
                long jLongValue = lM60512g != null ? lM60512g.longValue() : 3L;
                C22594a.d unused2 = C8804d.f27286g;
                Long lM60512g2 = AbstractC18807q.m60512g(dataMap.get("retryPolicyMinDelay"));
                long jLongValue2 = lM60512g2 != null ? lM60512g2.longValue() : 1000L;
                C22594a.d unused3 = C8804d.f27286g;
                Long lM60512g3 = AbstractC18807q.m60512g(dataMap.get("retryPolicyMaxDelay"));
                long jLongValue3 = lM60512g3 != null ? lM60512g3.longValue() : DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS;
                C22594a.d unused4 = C8804d.f27286g;
                Double dM60511f = AbstractC18807q.m60511f(dataMap.get("retryPolicyDelayRaiseFactor"));
                double dDoubleValue = dM60511f != null ? dM60511f.doubleValue() : 2.0d;
                C22594a.d unused5 = C8804d.f27286g;
                Object obj = dataMap.get("retryPolicyIgnoredHttpCodes");
                if (obj == null || (listM33077f = FusionNetworkRequest.f27250m.m33077f(obj)) == null) {
                    listM33077f = FusionNetworkRequest.f27252o;
                }
                return new C8804d(jLongValue, jLongValue2, jLongValue3, dDoubleValue, listM33077f);
            }

            public a() {
            }
        }

        public C8804d(long j11, long j12, long j13, double d11, List ignoredHttpCodes) {
            Intrinsics.checkNotNullParameter(ignoredHttpCodes, "ignoredHttpCodes");
            this.f27288a = j11;
            this.f27289b = j12;
            this.f27290c = j13;
            this.f27291d = d11;
            this.f27292e = ignoredHttpCodes;
        }

        /* renamed from: b */
        public final long m33097b() {
            return this.f27288a;
        }

        /* renamed from: c */
        public final double m33098c() {
            return this.f27291d;
        }

        /* renamed from: d */
        public final List m33099d() {
            return this.f27292e;
        }

        /* renamed from: e */
        public final long m33100e() {
            return this.f27290c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C8804d)) {
                return false;
            }
            C8804d c8804d = (C8804d) obj;
            return this.f27288a == c8804d.f27288a && this.f27289b == c8804d.f27289b && this.f27290c == c8804d.f27290c && Double.compare(this.f27291d, c8804d.f27291d) == 0 && Intrinsics.areEqual(this.f27292e, c8804d.f27292e);
        }

        /* renamed from: f */
        public final long m33101f() {
            return this.f27289b;
        }

        public int hashCode() {
            return (((((((AbstractC0051k.m126a(this.f27288a) * 31) + AbstractC0051k.m126a(this.f27289b)) * 31) + AbstractC0051k.m126a(this.f27290c)) * 31) + AbstractC23211a.m73543a(this.f27291d)) * 31) + this.f27292e.hashCode();
        }

        public String toString() {
            return "RetryPolicy(count=" + this.f27288a + ", minDelay=" + this.f27289b + ", maxDelay=" + this.f27290c + ", delayRaiseFactor=" + this.f27291d + ", ignoredHttpCodes=" + this.f27292e + ")";
        }
    }

    public FusionNetworkRequest(String str, String str2, Map query, AbstractC8803c method, Map headers, Map map, String str3, Protocol protocol, AbstractC8801a cachePolicy, C8804d retryPolicy, Long l11) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(cachePolicy, "cachePolicy");
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        this.f27253a = str;
        this.f27254b = str2;
        this.f27255c = query;
        this.f27256d = method;
        this.f27257e = headers;
        this.f27258f = map;
        this.f27259g = str3;
        this.f27260h = protocol;
        this.f27261i = cachePolicy;
        this.f27262j = retryPolicy;
        this.f27263k = l11;
        this.f27264l = LazyKt.lazy(new Function0<String>() { // from class: com.fusion.network.FusionNetworkRequest$extraString$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final String invoke() {
                JsonElement jsonElementM60506a;
                Map mapM33061e = this.this$0.m33061e();
                if (mapM33061e == null || (jsonElementM60506a = AbstractC18807q.m60506a(mapM33061e)) == null) {
                    return null;
                }
                AbstractC22443a.a aVar = AbstractC22443a.f66721d;
                aVar.mo65355a();
                return aVar.mo65388b(JsonElement.INSTANCE.serializer(), jsonElementM60506a);
            }
        });
    }

    /* renamed from: c */
    public final String m33059c() {
        return this.f27253a;
    }

    /* renamed from: d */
    public final AbstractC8801a m33060d() {
        return this.f27261i;
    }

    /* renamed from: e */
    public final Map m33061e() {
        return this.f27258f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FusionNetworkRequest)) {
            return false;
        }
        FusionNetworkRequest fusionNetworkRequest = (FusionNetworkRequest) obj;
        return Intrinsics.areEqual(this.f27253a, fusionNetworkRequest.f27253a) && Intrinsics.areEqual(this.f27254b, fusionNetworkRequest.f27254b) && Intrinsics.areEqual(this.f27255c, fusionNetworkRequest.f27255c) && Intrinsics.areEqual(this.f27256d, fusionNetworkRequest.f27256d) && Intrinsics.areEqual(this.f27257e, fusionNetworkRequest.f27257e) && Intrinsics.areEqual(this.f27258f, fusionNetworkRequest.f27258f) && Intrinsics.areEqual(this.f27259g, fusionNetworkRequest.f27259g) && this.f27260h == fusionNetworkRequest.f27260h && Intrinsics.areEqual(this.f27261i, fusionNetworkRequest.f27261i) && Intrinsics.areEqual(this.f27262j, fusionNetworkRequest.f27262j) && Intrinsics.areEqual(this.f27263k, fusionNetworkRequest.f27263k);
    }

    /* renamed from: f */
    public final Map m33062f() {
        return this.f27257e;
    }

    /* renamed from: g */
    public final AbstractC8803c m33063g() {
        return this.f27256d;
    }

    /* renamed from: h */
    public final String m33064h() {
        return this.f27254b;
    }

    public int hashCode() {
        String str = this.f27253a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f27254b;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f27255c.hashCode()) * 31) + this.f27256d.hashCode()) * 31) + this.f27257e.hashCode()) * 31;
        Map map = this.f27258f;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.f27259g;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f27260h.hashCode()) * 31) + this.f27261i.hashCode()) * 31) + this.f27262j.hashCode()) * 31;
        Long l11 = this.f27263k;
        return iHashCode4 + (l11 != null ? l11.hashCode() : 0);
    }

    /* renamed from: i */
    public final Protocol m33065i() {
        return this.f27260h;
    }

    /* renamed from: j */
    public final Map m33066j() {
        return this.f27255c;
    }

    /* renamed from: k */
    public final C8804d m33067k() {
        return this.f27262j;
    }

    /* renamed from: l */
    public final Long m33068l() {
        return this.f27263k;
    }

    public String toString() {
        return "FusionNetworkRequest(baseUrl=" + this.f27253a + ", path=" + this.f27254b + ", query=" + this.f27255c + ", method=" + this.f27256d + ", headers=" + this.f27257e + ", extra=" + this.f27258f + ", requestName=" + this.f27259g + ", protocol=" + this.f27260h + ", cachePolicy=" + this.f27261i + ", retryPolicy=" + this.f27262j + ", timeout=" + this.f27263k + ")";
    }
}
