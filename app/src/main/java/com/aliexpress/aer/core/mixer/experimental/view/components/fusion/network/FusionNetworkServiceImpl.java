package com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network;

import ad.InterfaceC0180a;
import android.net.Uri;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.businessresult.AERErrorResult;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Protocol;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.Result;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5221d;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.common.p085io.net.akita.exception.AkException;
import com.fusion.network.C8805a;
import com.fusion.network.FusionNetworkRequest;
import com.fusion.network.InterfaceC8806b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ki.C17775a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kw.AbstractC18807q;
import okhttp3.AbstractC19771z;
import okhttp3.C19767v;
import p158dh.C14049a;
import p185ed.InterfaceC14221a;
import p187eh.C14253c;
import p364kf.C17759a;
import p555rh.C20818b;
import p555rh.C20819c;
import ph.AbstractC20193g;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.data.MixerRequestMeta;

/* loaded from: classes.dex */
public final class FusionNetworkServiceImpl implements InterfaceC8806b {

    /* renamed from: e */
    public static final C5009a f17696e = new C5009a(null);

    /* renamed from: f */
    public static int f17697f;

    /* renamed from: a */
    public final C20900a f17698a;

    /* renamed from: b */
    public final InterfaceC18448n0 f17699b;

    /* renamed from: c */
    public final Set f17700c;

    /* renamed from: d */
    public final Set f17701d;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$a */
    public static final class C5009a {
        public /* synthetic */ C5009a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5009a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$b */
    public /* synthetic */ class C5010b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17702a;

        static {
            int[] iArr = new int[FusionNetworkRequest.Protocol.values().length];
            try {
                iArr[FusionNetworkRequest.Protocol.HTTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FusionNetworkRequest.Protocol.HTTPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17702a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$c */
    public static final class C5011c implements Function1 {

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$c$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                return Domain.Mixer.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m20824a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20824a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$d */
    /* loaded from: classes4.dex */
    public static final class C5012d implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ Uri f17703a;

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$d$a */
        public static final class a implements Function0 {

            /* renamed from: a */
            public final /* synthetic */ Uri f17704a;

            public a(Uri uri) {
                this.f17704a = uri;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                String host = this.f17704a.getHost();
                Intrinsics.checkNotNull(host);
                return new Domain.Unknown(host);
            }
        }

        public C5012d(Uri uri) {
            this.f17703a = uri;
        }

        /* renamed from: a */
        public final void m20826a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new a(this.f17703a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20826a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$e */
    public static final class C5013e implements Function1 {

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$e$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f17705a;

            public a(RequestBuilder requestBuilder) {
                this.f17705a = requestBuilder;
            }

            /* renamed from: a */
            public final void m20829a(C20818b interceptors) {
                Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
                this.f17705a.getInterceptorStorage().m66667b(C5221d.f18102a);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20829a((C20818b) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m20828a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.interceptors(new a(configure));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20828a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$f */
    public static final class C5014f implements Function1 {

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$f$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f17706a;

            public a(RequestBuilder requestBuilder) {
                this.f17706a = requestBuilder;
            }

            /* renamed from: a */
            public final void m20831a(C20819c options) {
                Intrinsics.checkNotNullParameter(options, "$this$options");
                this.f17706a.getOptionsStorage().m66669b(Options.UNIQUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20831a((C20819c) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m20830a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.options(new a(configure));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20830a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$g */
    public static final class C5015g implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ Uri f17707a;

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$g$a */
        public static final class a implements Function0 {

            /* renamed from: a */
            public final /* synthetic */ Uri f17708a;

            public a(Uri uri) {
                this.f17708a = uri;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String path = this.f17708a.getPath();
                return path == null ? "" : path;
            }
        }

        public C5015g(Uri uri) {
            this.f17707a = uri;
        }

        /* renamed from: a */
        public final void m20832a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a(this.f17707a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20832a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$h */
    public static final class C5016h implements InterfaceC0180a {

        /* renamed from: a */
        public final Class f17709a = String.class;

        /* renamed from: b */
        public final int f17710b;

        /* renamed from: c */
        public final Map f17711c;

        /* renamed from: d */
        public final String f17712d;

        /* renamed from: e */
        public final Method f17713e;

        /* renamed from: f */
        public final Object f17714f;

        /* renamed from: g */
        public final String f17715g;

        /* renamed from: h */
        public final CachePolicy f17716h;

        /* renamed from: i */
        public final C5225a f17717i;

        /* renamed from: j */
        public InterfaceC14221a f17718j;

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$h$a */
        public static final class a implements InterfaceC14221a {

            /* renamed from: a */
            public final /* synthetic */ FusionNetworkServiceImpl f17719a;

            /* renamed from: b */
            public final /* synthetic */ FusionNetworkRequest f17720b;

            /* renamed from: c */
            public final /* synthetic */ Function1 f17721c;

            /* renamed from: d */
            public final /* synthetic */ String f17722d;

            public a(FusionNetworkServiceImpl fusionNetworkServiceImpl, FusionNetworkRequest fusionNetworkRequest, Function1 function1, String str) {
                this.f17719a = fusionNetworkServiceImpl;
                this.f17720b = fusionNetworkRequest;
                this.f17721c = function1;
                this.f17722d = str;
            }

            @Override // p185ed.InterfaceC14221a
            /* renamed from: a */
            public void mo17466a(AERBusinessResult result) throws Throwable {
                Object data;
                Intrinsics.checkNotNullParameter(result, "result");
                try {
                    data = result.getData();
                } catch (Exception e11) {
                    String message = e11.getMessage();
                    if (message == null) {
                        message = "unknown error";
                    }
                    this.f17721c.invoke(new C8805a(this.f17720b, new C8805a.a.b(message)));
                }
                if (data instanceof AERErrorResult) {
                    this.f17719a.m20816s(this.f17720b, (AERErrorResult) data, this.f17721c);
                    return;
                }
                if (!(data instanceof AkException)) {
                    FusionNetworkServiceImpl fusionNetworkServiceImpl = this.f17719a;
                    FusionNetworkRequest fusionNetworkRequest = this.f17720b;
                    Intrinsics.checkNotNull(data);
                    fusionNetworkServiceImpl.m20818u(fusionNetworkRequest, data, this.f17721c);
                } else if (result.getResponseCode() == 65530) {
                    this.f17721c.invoke(new C8805a(this.f17720b, C8805a.a.c.f27297a));
                } else {
                    this.f17719a.m20820w((AkException) data);
                }
                this.f17719a.f17701d.remove(this.f17722d);
                this.f17719a.f17700c.remove(this.f17722d);
            }
        }

        public C5016h(Map map, Uri uri, FusionNetworkRequest fusionNetworkRequest, String str, FusionNetworkServiceImpl fusionNetworkServiceImpl, Function1 function1) {
            Method method;
            this.f17711c = map;
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.f17712d = string;
            FusionNetworkRequest.AbstractC8803c abstractC8803cM33063g = fusionNetworkRequest.m33063g();
            if (abstractC8803cM33063g instanceof FusionNetworkRequest.AbstractC8803c.d) {
                method = Method.POST;
            } else {
                if (!Intrinsics.areEqual(abstractC8803cM33063g, FusionNetworkRequest.AbstractC8803c.c.f27282d)) {
                    throw new NoWhenBranchMatchedException();
                }
                method = Method.GET;
            }
            this.f17713e = method;
            this.f17715g = str;
            this.f17716h = fusionNetworkServiceImpl.m20823z(fusionNetworkRequest.m33060d());
            this.f17717i = fusionNetworkServiceImpl.m20821x(fusionNetworkRequest.m33067k());
            this.f17718j = new a(fusionNetworkServiceImpl, fusionNetworkRequest, function1, str);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Object getBody() {
            return this.f17714f;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f17710b;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return this.f17716h;
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f17718j;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f17711c;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f17715g;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f17713e;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f17709a;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return this.f17717i;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f17712d;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f17718j = interfaceC14221a;
        }
    }

    public FusionNetworkServiceImpl(C20900a requestInterceptor, InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(requestInterceptor, "requestInterceptor");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f17698a = requestInterceptor;
        this.f17699b = scope;
        this.f17700c = new LinkedHashSet();
        this.f17701d = new LinkedHashSet();
    }

    /* renamed from: A */
    public final Protocol m20806A(FusionNetworkRequest.Protocol protocol) {
        int i11 = C5010b.f17702a[protocol.ordinal()];
        if (i11 == 1) {
            return Protocol.HTTP;
        }
        if (i11 == 2) {
            return Protocol.HTTPS;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.fusion.network.InterfaceC8806b
    /* renamed from: a */
    public void mo20807a(FusionNetworkRequest request, Function1 callback) {
        Object obj;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strM20815r = m20815r();
        Map mapM33061e = request.m33061e();
        boolean zAreEqual = (mapM33061e == null || (obj = mapM33061e.get("autoCancellable")) == null) ? Intrinsics.areEqual(request.m33063g(), FusionNetworkRequest.AbstractC8803c.c.f27282d) : AbstractC18807q.m60508c(obj);
        MixerRequestMeta mixerRequestMetaM20808k = m20808k(request);
        ClientCompat clientCompatM19235a = AbstractC4595a.m19235a(C4603d.f16735t.m19281d());
        Uri uriM20809l = m20809l(mixerRequestMetaM20808k);
        List<MixerRequestMeta.C20899a> listM66877c = mixerRequestMetaM20808k.m66877c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listM66877c, 10)), 16));
        for (MixerRequestMeta.C20899a c20899a : listM66877c) {
            Pair pairM57998to = TuplesKt.m57998to(c20899a.m66892a(), c20899a.m66893b());
            linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
        }
        FusionNetworkRequest.AbstractC8803c abstractC8803cM33063g = request.m33063g();
        FusionNetworkRequest.AbstractC8803c.d dVar = abstractC8803cM33063g instanceof FusionNetworkRequest.AbstractC8803c.d ? (FusionNetworkRequest.AbstractC8803c.d) abstractC8803cM33063g : null;
        FusionNetworkRequest.AbstractC8803c.b bVarM33095d = dVar != null ? dVar.m33095d() : null;
        boolean z11 = ((bVarM33095d instanceof FusionNetworkRequest.AbstractC8803c.b.d) || bVarM33095d == null) ? false : true;
        (zAreEqual ? this.f17701d : this.f17700c).add(strM20815r);
        if (C17759a.f52695a.m57880q0() || z11) {
            m20811n(clientCompatM19235a, linkedHashMap, uriM20809l, request, callback);
        } else {
            m20812o(clientCompatM19235a, linkedHashMap, uriM20809l, request, strM20815r, callback);
        }
    }

    /* renamed from: k */
    public final MixerRequestMeta m20808k(FusionNetworkRequest fusionNetworkRequest) {
        List listEmptyList;
        Map mapM33061e = fusionNetworkRequest.m33061e();
        Object obj = mapM33061e != null ? mapM33061e.get("requestInterceptorKeys") : null;
        Object[] objArr = obj instanceof Object[] ? (Object[]) obj : null;
        if (objArr != null) {
            listEmptyList = new ArrayList(objArr.length);
            for (Object obj2 : objArr) {
                listEmptyList.add(String.valueOf(obj2));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        MixerRequestMeta mixerRequestMeta = new MixerRequestMeta();
        this.f17698a.m66898c(mixerRequestMeta, listEmptyList);
        String strM33059c = fusionNetworkRequest.m33059c();
        if (strM33059c == null) {
            strM33059c = C17775a.f52774a.m57927a();
        }
        mixerRequestMeta.m66886l(strM33059c);
        String strM33064h = fusionNetworkRequest.m33064h();
        if (strM33064h != null) {
            mixerRequestMeta.m66891q(strM33064h);
        }
        for (Map.Entry entry : fusionNetworkRequest.m33066j().entrySet()) {
            mixerRequestMeta.m66876b((String) entry.getKey(), (String) entry.getValue());
        }
        for (Map.Entry entry2 : fusionNetworkRequest.m33062f().entrySet()) {
            mixerRequestMeta.m66875a((String) entry2.getKey(), (String) entry2.getValue());
        }
        return mixerRequestMeta;
    }

    /* renamed from: l */
    public final Uri m20809l(MixerRequestMeta mixerRequestMeta) {
        String strM66879e = mixerRequestMeta.m66879e();
        if (strM66879e == null) {
            throw new NullPointerException("MixerRequestMeta.baseUrl must not be null");
        }
        Uri.Builder builderBuildUpon = Uri.parse(strM66879e).buildUpon();
        for (MixerRequestMeta.C20899a c20899a : mixerRequestMeta.m66878d()) {
            builderBuildUpon.appendQueryParameter(c20899a.m66892a(), c20899a.m66893b());
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    /* renamed from: m */
    public final void m20810m() {
        Set set = this.f17700c;
        AERNetworkClient aERNetworkClientM19281d = C4603d.f16735t.m19281d();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            aERNetworkClientM19281d.m19202c((String) it.next());
        }
        this.f17700c.clear();
    }

    /* renamed from: n */
    public final void m20811n(ClientCompat clientCompat, Map map, Uri uri, FusionNetworkRequest fusionNetworkRequest, Function1 function1) {
        AbstractC18431j.m59116d(this.f17699b, null, null, new FusionNetworkServiceImpl$handleNewNetworkLayer$1(clientCompat, m20813p(map, uri, fusionNetworkRequest), this, fusionNetworkRequest, function1, null), 3, null);
    }

    /* renamed from: o */
    public final void m20812o(ClientCompat clientCompat, Map map, Uri uri, FusionNetworkRequest fusionNetworkRequest, String str, Function1 function1) {
        AbstractC19771z abstractC19771zM63684b;
        FusionNetworkRequest.AbstractC8803c abstractC8803cM33063g = fusionNetworkRequest.m33063g();
        if (abstractC8803cM33063g instanceof FusionNetworkRequest.AbstractC8803c.d) {
            abstractC19771zM63684b = AbstractC19771z.Companion.m63684b(((FusionNetworkRequest.AbstractC8803c.d) abstractC8803cM33063g).m33094c(), C19767v.f58299g.m63553b(MimeType.JSON));
        } else {
            if (!Intrinsics.areEqual(abstractC8803cM33063g, FusionNetworkRequest.AbstractC8803c.c.f27282d)) {
                throw new NoWhenBranchMatchedException();
            }
            abstractC19771zM63684b = null;
        }
        clientCompat.m19230i(m20814q(map, uri, fusionNetworkRequest, str, function1), abstractC19771zM63684b);
    }

    /* renamed from: p */
    public final C5018b m20813p(Map map, Uri uri, FusionNetworkRequest fusionNetworkRequest) {
        boolean zAreEqual = Intrinsics.areEqual(C14049a.m49695b(null, Domain.Mixer.INSTANCE, 1, null), uri.getHost());
        C5018b c5018b = new C5018b(fusionNetworkRequest.m33063g(), m20822y(fusionNetworkRequest.m33060d()), zAreEqual ? C14253c.f42083a : C5017a.f17723a, m20806A(fusionNetworkRequest.m33065i()), fusionNetworkRequest.m33068l());
        c5018b.m52098a(new C5015g(uri));
        AbstractC20193g.m64672i(c5018b, fusionNetworkRequest.m33066j());
        AbstractC20193g.m64668e(c5018b, map);
        c5018b.m52098a(new C5014f());
        if (!zAreEqual) {
            c5018b.m52098a(new C5012d(uri));
            return c5018b;
        }
        c5018b.m52098a(new C5013e());
        c5018b.m52098a(new C5011c());
        return c5018b;
    }

    /* renamed from: q */
    public final InterfaceC0180a m20814q(Map map, Uri uri, FusionNetworkRequest fusionNetworkRequest, String str, Function1 function1) {
        return new C5016h(map, uri, fusionNetworkRequest, str, this, function1);
    }

    /* renamed from: r */
    public final String m20815r() {
        int i11 = f17697f;
        f17697f = i11 + 1;
        return "Fusion_" + i11;
    }

    /* renamed from: s */
    public final void m20816s(FusionNetworkRequest fusionNetworkRequest, AERErrorResult aERErrorResult, Function1 function1) throws Throwable {
        if (aERErrorResult.getBody() == null) {
            m20820w(aERErrorResult);
            return;
        }
        C8805a.a.e.C23690a c23690a = C8805a.a.e.f27299b;
        String body = aERErrorResult.getBody();
        Intrinsics.checkNotNull(body);
        function1.invoke(new C8805a(fusionNetworkRequest, c23690a.m33107a(body)));
    }

    /* renamed from: t */
    public final void m20817t(FusionNetworkRequest fusionNetworkRequest, Response response, Function1 function1) {
        function1.invoke(new C8805a(fusionNetworkRequest, C8805a.a.e.f27299b.m33107a(response.getRaw().getBody())));
    }

    /* renamed from: u */
    public final void m20818u(FusionNetworkRequest fusionNetworkRequest, Object obj, Function1 function1) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(new C8805a(fusionNetworkRequest, C8805a.a.e.f27299b.m33107a((String) obj)));
    }

    /* renamed from: v */
    public final void m20819v(Result.Error error, FusionNetworkRequest fusionNetworkRequest, Response response, Function1 function1) {
        C8805a.a aVar;
        C8805a.a dVar;
        String message;
        String body = response.getRaw().getBody();
        int networkCode = response.getRaw().getNetworkCode();
        if (200 <= networkCode && networkCode < 401 && !Intrinsics.areEqual(body, "")) {
            function1.invoke(new C8805a(fusionNetworkRequest, C8805a.a.e.f27299b.m33107a(body)));
            return;
        }
        if (error instanceof Result.Error.DeserializationError) {
            aVar = C8805a.a.C23689a.f27295a;
        } else {
            if (error instanceof Result.Error.ReadError) {
                Throwable reason = ((Result.Error.ReadError) error).getReason();
                if (reason == null || (message = reason.getMessage()) == null) {
                    message = "unknown error";
                }
                dVar = new C8805a.a.b(message);
            } else if (error instanceof Result.Error.HasErrorObject) {
                dVar = new C8805a.a.d("Has error object: " + ((Result.Error.HasErrorObject) error).getError());
            } else if (error instanceof Result.Error.NotSuccessful) {
                aVar = C8805a.a.f.f27301a;
            } else {
                if (!(error instanceof Result.Error.SomethingWentWrong)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar = C8805a.a.c.f27297a;
            }
            aVar = dVar;
        }
        function1.invoke(new C8805a(fusionNetworkRequest, aVar));
    }

    /* renamed from: w */
    public final void m20820w(AkException akException) throws Throwable {
        if (akException.getCause() == null) {
            if (akException.getMessage() == null) {
                throw new RuntimeException();
            }
            throw new RuntimeException(akException.getMessage());
        }
        Throwable cause = akException.getCause();
        Intrinsics.checkNotNull(cause);
        throw cause;
    }

    /* renamed from: x */
    public final C5225a m20821x(FusionNetworkRequest.C8804d c8804d) {
        int iM33097b = (int) c8804d.m33097b();
        int iM33101f = (int) c8804d.m33101f();
        int iM33100e = (int) c8804d.m33100e();
        double dM33098c = c8804d.m33098c();
        List listM33099d = c8804d.m33099d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM33099d, 10));
        Iterator it = listM33099d.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
        }
        return new C5225a(iM33097b, iM33101f, iM33100e, dM33098c, arrayList);
    }

    /* renamed from: y */
    public final com.aliexpress.aer.core.network.model.request.parts.CachePolicy m20822y(FusionNetworkRequest.AbstractC8801a abstractC8801a) {
        if (Intrinsics.areEqual(abstractC8801a, FusionNetworkRequest.AbstractC8801a.d.f27270d)) {
            return CachePolicy.ClientDefault.INSTANCE;
        }
        if (Intrinsics.areEqual(abstractC8801a, FusionNetworkRequest.AbstractC8801a.e.f27271d)) {
            return CachePolicy.IgnoreCache.INSTANCE;
        }
        if (Intrinsics.areEqual(abstractC8801a, FusionNetworkRequest.AbstractC8801a.b.f27269d)) {
            return CachePolicy.CacheOrLoad.INSTANCE;
        }
        if (Intrinsics.areEqual(abstractC8801a, FusionNetworkRequest.AbstractC8801a.a.f27268d)) {
            return CachePolicy.CacheOrFail.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: z */
    public final com.aliexpress.aer.aernetwork.core.CachePolicy m20823z(FusionNetworkRequest.AbstractC8801a abstractC8801a) {
        if (Intrinsics.areEqual(abstractC8801a, FusionNetworkRequest.AbstractC8801a.d.f27270d)) {
            return com.aliexpress.aer.aernetwork.core.CachePolicy.DEFAULT;
        }
        if (Intrinsics.areEqual(abstractC8801a, FusionNetworkRequest.AbstractC8801a.e.f27271d)) {
            return com.aliexpress.aer.aernetwork.core.CachePolicy.IGNORE_CACHE;
        }
        if (Intrinsics.areEqual(abstractC8801a, FusionNetworkRequest.AbstractC8801a.a.f27268d)) {
            return com.aliexpress.aer.aernetwork.core.CachePolicy.CACHE_OR_FAIL;
        }
        if (Intrinsics.areEqual(abstractC8801a, FusionNetworkRequest.AbstractC8801a.b.f27269d)) {
            return com.aliexpress.aer.aernetwork.core.CachePolicy.CACHE_OR_LOAD;
        }
        throw new NoWhenBranchMatchedException();
    }
}
