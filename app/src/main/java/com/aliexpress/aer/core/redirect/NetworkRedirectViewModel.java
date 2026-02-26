package com.aliexpress.aer.core.redirect;

import android.net.Uri;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import org.jetbrains.annotations.Nullable;
import p187eh.C14251a;
import p187eh.C14253c;
import p364kf.C17759a;
import p676vh.InterfaceC22501b;
import p676vh.InterfaceC22502c;
import p676vh.InterfaceC22504e;
import p676vh.InterfaceC22506g;
import p709wh.AbstractC22757b;
import p745xh.C22991a;
import qa0.AbstractC20435t;

/* loaded from: classes4.dex */
public final class NetworkRedirectViewModel extends AbstractC2165o0 {

    /* renamed from: l */
    public static final C5241a f18170l = new C5241a(null);

    /* renamed from: d */
    public final InterfaceC18369w0 f18171d;

    /* renamed from: e */
    public final InterfaceC18308h1 f18172e;

    /* renamed from: f */
    public final Lazy f18173f;

    /* renamed from: g */
    public final Lazy f18174g;

    /* renamed from: h */
    public final Lazy f18175h;

    /* renamed from: i */
    public final Lazy f18176i;

    /* renamed from: j */
    public final InterfaceC22502c f18177j;

    /* renamed from: k */
    public final InterfaceC22502c f18178k;

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/redirect/NetworkRedirectViewModel$RedirectException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "redirect_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class RedirectException extends Exception {
        public RedirectException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public RedirectException(@Nullable String str, @Nullable Throwable th2) {
            super(str, th2);
        }

        public /* synthetic */ RedirectException(String str, Throwable th2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : th2);
        }
    }

    /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$a */
    public static final class C5241a {
        public /* synthetic */ C5241a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5241a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$b */
    public interface InterfaceC5242b {

        /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$b$a */
        public static final class a implements InterfaceC5242b {

            /* renamed from: a */
            public final Exception f18179a;

            public a(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.f18179a = exception;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f18179a, ((a) obj).f18179a);
            }

            public int hashCode() {
                return this.f18179a.hashCode();
            }

            public String toString() {
                return "Error(exception=" + this.f18179a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$b$b */
        public static final class b implements InterfaceC5242b {

            /* renamed from: a */
            public static final b f18180a = new b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -66450481;
            }

            public String toString() {
                return "Idle";
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$b$c */
        public static final class c implements InterfaceC5242b {

            /* renamed from: a */
            public static final c f18181a = new c();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -973975711;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$b$d */
        public static final class d implements InterfaceC5242b {

            /* renamed from: a */
            public final String f18182a;

            public d(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                this.f18182a = url;
            }

            /* renamed from: a */
            public final String m21433a() {
                return this.f18182a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f18182a, ((d) obj).f18182a);
            }

            public int hashCode() {
                return this.f18182a.hashCode();
            }

            public String toString() {
                return "Redirected(url=" + this.f18182a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$b$e */
        public static final class e implements InterfaceC5242b {

            /* renamed from: a */
            public final String f18183a;

            public e(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                this.f18183a = url;
            }

            /* renamed from: a */
            public final String m21434a() {
                return this.f18183a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && Intrinsics.areEqual(this.f18183a, ((e) obj).f18183a);
            }

            public int hashCode() {
                return this.f18183a.hashCode();
            }

            public String toString() {
                return "Success(url=" + this.f18183a + ")";
            }
        }
    }

    /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$c */
    public static final class C5243c implements InterfaceC22501b {

        /* renamed from: a */
        public final /* synthetic */ String f18184a;

        public C5243c(String str) {
            this.f18184a = str;
        }

        @Override // p676vh.InterfaceC22501b
        /* renamed from: a */
        public final Object mo21435a(InterfaceC22506g DynamicConfigEntryRequest) {
            Intrinsics.checkNotNullParameter(DynamicConfigEntryRequest, "$this$DynamicConfigEntryRequest");
            String str = this.f18184a;
            KType kTypeTypeOf = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.simple");
            return AbstractC22757b.m72411b(DynamicConfigEntryRequest, str, AbstractC20435t.m65371b(kTypeTypeOf));
        }
    }

    public NetworkRedirectViewModel() {
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(InterfaceC5242b.b.f18180a);
        this.f18171d = interfaceC18369w0M58842a;
        this.f18172e = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        this.f18173f = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.redirect.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NetworkRedirectViewModel.m21420l0();
            }
        });
        this.f18174g = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.redirect.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NetworkRedirectViewModel.m21419d0();
            }
        });
        this.f18175h = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.redirect.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NetworkRedirectViewModel.m21417Z();
            }
        });
        this.f18176i = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.redirect.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NetworkRedirectViewModel.m21421n0();
            }
        });
        C22991a c22991a = C22991a.f68269m;
        this.f18177j = c22991a.mo71811a(new InterfaceC22504e.a("redirect_handlers", null, new InterfaceC22501b() { // from class: com.aliexpress.aer.core.redirect.n
            @Override // p676vh.InterfaceC22501b
            /* renamed from: a */
            public final Object mo21435a(InterfaceC22506g interfaceC22506g) {
                return NetworkRedirectViewModel.m21418c0(this.f18194a, interfaceC22506g);
            }
        }, 2, null));
        this.f18178k = c22991a.mo71811a(new InterfaceC22504e.a("ignored_network_redirect_query_parameters", null, new C5243c("ignored_network_redirect_query_parameters")));
    }

    /* renamed from: Z */
    public static final AdjustRedirectHandler m21417Z() {
        return new AdjustRedirectHandler();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.Map m21418c0(com.aliexpress.aer.core.redirect.NetworkRedirectViewModel r4, p676vh.InterfaceC22506g r5) {
        /*
            java.lang.String r0 = "$this$DynamicConfigEntryRequest"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.reflect.KTypeProjection$Companion r0 = kotlin.reflect.KTypeProjection.INSTANCE
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            kotlin.reflect.KType r2 = kotlin.jvm.internal.Reflection.typeOf(r1)
            kotlin.reflect.KTypeProjection r2 = r0.invariant(r2)
            kotlin.reflect.KType r1 = kotlin.jvm.internal.Reflection.typeOf(r1)
            kotlin.reflect.KTypeProjection r0 = r0.invariant(r1)
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            kotlin.reflect.KType r0 = kotlin.jvm.internal.Reflection.typeOf(r1, r2, r0)
            java.lang.String r1 = "kotlinx.serialization.serializer.simple"
            kotlin.jvm.internal.MagicApiIntrinsics.voidMagicApiCall(r1)
            qa0.b r0 = qa0.AbstractC20435t.m65371b(r0)
            qa0.a r0 = (qa0.InterfaceC20416a) r0
            java.lang.String r1 = "redirect_handlers"
            java.lang.Object r5 = p709wh.AbstractC22757b.m72411b(r5, r1, r0)
            java.util.Map r5 = (java.util.Map) r5
            if (r5 == 0) goto La6
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            int r1 = r5.size()
            int r1 = kotlin.collections.MapsKt.mapCapacity(r1)
            r0.<init>(r1)
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L49:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto La5
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            int r3 = r1.hashCode()
            switch(r3) {
                case -1422313585: goto L90;
                case 3529462: goto L82;
                case 103910409: goto L75;
                case 1544803905: goto L67;
                default: goto L66;
            }
        L66:
            goto L98
        L67:
            java.lang.String r3 = "default"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L70
            goto L98
        L70:
            com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler r1 = r4.m21425f0()
            goto La1
        L75:
            java.lang.String r3 = "mixer"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L98
            com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler r1 = r4.m21427h0()
            goto La1
        L82:
            java.lang.String r3 = "shop"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L8b
            goto L98
        L8b:
            com.aliexpress.aer.core.redirect.ShopRedirectHandler r1 = r4.m21429j0()
            goto La1
        L90:
            java.lang.String r3 = "adjust"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L9d
        L98:
            com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler r1 = r4.m21425f0()
            goto La1
        L9d:
            com.aliexpress.aer.core.redirect.AdjustRedirectHandler r1 = r4.m21424e0()
        La1:
            r0.put(r2, r1)
            goto L49
        La5:
            return r0
        La6:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel.m21418c0(com.aliexpress.aer.core.redirect.NetworkRedirectViewModel, vh.g):java.util.Map");
    }

    /* renamed from: d0 */
    public static final AerNetworkRedirectHandler m21419d0() {
        return new AerNetworkRedirectHandler(AbstractC4595a.m19235a(C4603d.f16735t.m19279b()), new C14251a());
    }

    /* renamed from: l0 */
    public static final AerNetworkRedirectHandler m21420l0() {
        return new AerNetworkRedirectHandler(AbstractC4595a.m19235a(C4603d.f16735t.m19290m()), C14253c.f42083a);
    }

    /* renamed from: n0 */
    public static final ShopRedirectHandler m21421n0() {
        return new ShopRedirectHandler(AbstractC4595a.m19235a(C4603d.f16735t.m19289l()));
    }

    @Override // androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        C22991a c22991a = C22991a.f68269m;
        c22991a.m71814d(this.f18178k);
        c22991a.m71814d(this.f18177j);
    }

    /* renamed from: a0 */
    public final String m21422a0(String str, String str2) {
        Uri uri = Uri.parse(str2);
        Uri uri2 = Uri.parse(str);
        Uri.Builder builderBuildUpon = uri2.buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str3 : queryParameterNames) {
            if (uri2.getQueryParameter(str3) == null) {
                Intrinsics.checkNotNull(str3);
                if (m21430k0(str3)) {
                    builderBuildUpon.appendQueryParameter(str3, uri.getQueryParameter(str3));
                }
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: b0 */
    public final String m21423b0(String str, String str2) {
        boolean zM57842g = C17759a.m57842g();
        if (zM57842g) {
            return m21422a0(str, str2);
        }
        if (zM57842g) {
            throw new NoWhenBranchMatchedException();
        }
        return str;
    }

    /* renamed from: e0 */
    public final AdjustRedirectHandler m21424e0() {
        return (AdjustRedirectHandler) this.f18175h.getValue();
    }

    /* renamed from: f0 */
    public final AerNetworkRedirectHandler m21425f0() {
        return (AerNetworkRedirectHandler) this.f18174g.getValue();
    }

    /* renamed from: g0 */
    public final InterfaceC5263r m21426g0(String str) {
        Object next;
        Object value = this.f18177j.getValue();
        if (value == null) {
            throw new IllegalArgumentException("No clients found. Config fetch is required");
        }
        Map map = (Map) value;
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        if (host == null) {
            return null;
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String str2 = host + path;
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt.startsWith$default(str2, (String) ((Map.Entry) next).getKey(), false, 2, (Object) null)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (InterfaceC5263r) entry.getValue();
        }
        return null;
    }

    /* renamed from: h0 */
    public final AerNetworkRedirectHandler m21427h0() {
        return (AerNetworkRedirectHandler) this.f18173f.getValue();
    }

    /* renamed from: i0 */
    public final InterfaceC18308h1 m21428i0() {
        return this.f18172e;
    }

    /* renamed from: j0 */
    public final ShopRedirectHandler m21429j0() {
        return (ShopRedirectHandler) this.f18176i.getValue();
    }

    /* renamed from: k0 */
    public final boolean m21430k0(String str) {
        if (!C17759a.m57836c0()) {
            return true;
        }
        List listEmptyList = (List) this.f18178k.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return !listEmptyList.contains(str);
    }

    /* renamed from: m0 */
    public final Object m21431m0(String str, Continuation continuation) {
        InterfaceC5263r interfaceC5263rM21426g0 = m21426g0(str);
        if (interfaceC5263rM21426g0 != null) {
            return interfaceC5263rM21426g0.mo21335a(str, continuation);
        }
        return null;
    }

    /* renamed from: o0 */
    public final void m21432o0(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), C18527z0.m59437b(), null, new NetworkRedirectViewModel$startRedirect$1(this, url, null), 2, null);
    }
}
