package com.aliexpress.aer.aernetwork.core;

import android.content.Context;
import bd.C3350a;
import bd.C3351b;
import bd.C3352c;
import bd.C3353d;
import cd.C3658c;
import cd.C3661f;
import cd.C3664i;
import com.aliexpress.aer.aernetwork.core.C4606g;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.C4597c;
import com.aliexpress.aer.aernetwork.core.compatibility.C4602h;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.cookie.C4851a;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5205d;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.AbIdInterceptor;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.RetryInterceptor;
import com.aliexpress.aer.core.security.C5271a;
import com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b;
import com.aliexpress.service.app.AbstractC8160a;
import gd.C14812a;
import java.io.File;
import java.util.Collection;
import java.util.List;
import jd0.C17493a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.InterfaceC19766u;
import p155dd.C14011a;
import p298ih.C15397e;
import p333jh.C17509a;
import p333jh.C17510b;
import p333jh.C17511c;
import p461oh.C19668d;
import p652un.C22269a;
import p815zg.InterfaceC23407a;
import sh.C21545a;
import th.C21861a;

/* renamed from: com.aliexpress.aer.aernetwork.core.d */
/* loaded from: classes.dex */
public final class C4603d {

    /* renamed from: t */
    public static final a f16735t = new a(null);

    /* renamed from: u */
    public static C4603d f16736u;

    /* renamed from: a */
    public final List f16737a;

    /* renamed from: b */
    public final InterfaceC19766u f16738b;

    /* renamed from: c */
    public final InterfaceC19766u f16739c;

    /* renamed from: d */
    public final List f16740d;

    /* renamed from: e */
    public final List f16741e;

    /* renamed from: f */
    public final List f16742f;

    /* renamed from: g */
    public final List f16743g;

    /* renamed from: h */
    public final List f16744h;

    /* renamed from: i */
    public AERNetworkClient f16745i;

    /* renamed from: j */
    public AERNetworkClient f16746j;

    /* renamed from: k */
    public AERNetworkClient f16747k;

    /* renamed from: l */
    public AERNetworkClient f16748l;

    /* renamed from: m */
    public AERNetworkClient f16749m;

    /* renamed from: n */
    public AERNetworkClient f16750n;

    /* renamed from: o */
    public final AERNetworkClient f16751o;

    /* renamed from: p */
    public final AERNetworkClient f16752p;

    /* renamed from: q */
    public AERNetworkClient f16753q;

    /* renamed from: r */
    public final Lazy f16754r;

    /* renamed from: s */
    public final InterfaceC23407a f16755s;

    /* renamed from: com.aliexpress.aer.aernetwork.core.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AERNetworkClient m19278a() {
            AERNetworkClient aERNetworkClient;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (aERNetworkClient = c4603d.f16745i) == null) {
                throw m19287j();
            }
            return aERNetworkClient;
        }

        /* renamed from: b */
        public final AERNetworkClient m19279b() {
            AERNetworkClient aERNetworkClient;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (aERNetworkClient = c4603d.f16752p) == null) {
                throw m19287j();
            }
            return aERNetworkClient;
        }

        /* renamed from: c */
        public final C4851a m19280c() {
            return C4851a.f17343c;
        }

        /* renamed from: d */
        public final AERNetworkClient m19281d() {
            AERNetworkClient aERNetworkClient;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (aERNetworkClient = c4603d.f16747k) == null) {
                throw m19287j();
            }
            return aERNetworkClient;
        }

        /* renamed from: e */
        public final AERNetworkClient m19282e() {
            AERNetworkClient aERNetworkClient;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (aERNetworkClient = c4603d.f16748l) == null) {
                throw m19287j();
            }
            return aERNetworkClient;
        }

        /* renamed from: f */
        public final List m19283f() {
            List list;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (list = c4603d.f16740d) == null) {
                throw m19287j();
            }
            return list;
        }

        /* renamed from: g */
        public final List m19284g() {
            List list;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (list = c4603d.f16744h) == null) {
                throw m19287j();
            }
            return list;
        }

        /* renamed from: h */
        public final List m19285h() {
            List list;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (list = c4603d.f16743g) == null) {
                throw m19287j();
            }
            return list;
        }

        /* renamed from: i */
        public final IllegalStateException m19286i() {
            return new IllegalStateException("AERNetworkServiceLocator already initialized");
        }

        /* renamed from: j */
        public final IllegalStateException m19287j() {
            return new IllegalStateException("AERNetworkServiceLocator was not initialized. First call AERNetworkServiceLocator.init()");
        }

        /* renamed from: k */
        public final ClientCompat m19288k() {
            ClientCompat clientCompatM19277u;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (clientCompatM19277u = c4603d.m19277u()) == null) {
                throw m19287j();
            }
            return clientCompatM19277u;
        }

        /* renamed from: l */
        public final AERNetworkClient m19289l() {
            AERNetworkClient aERNetworkClient;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (aERNetworkClient = c4603d.f16750n) == null) {
                throw m19287j();
            }
            return aERNetworkClient;
        }

        /* renamed from: m */
        public final AERNetworkClient m19290m() {
            AERNetworkClient aERNetworkClient;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (aERNetworkClient = c4603d.f16751o) == null) {
                throw m19287j();
            }
            return aERNetworkClient;
        }

        /* renamed from: n */
        public final AERNetworkClient m19291n() {
            AERNetworkClient aERNetworkClient;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (aERNetworkClient = c4603d.f16746j) == null) {
                throw m19287j();
            }
            return aERNetworkClient;
        }

        /* renamed from: o */
        public final AERNetworkClient m19292o() {
            AERNetworkClient aERNetworkClient;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (aERNetworkClient = c4603d.f16753q) == null) {
                throw m19287j();
            }
            return aERNetworkClient;
        }

        /* renamed from: p */
        public final InterfaceC23407a m19293p() {
            InterfaceC23407a interfaceC23407a;
            C4603d c4603d = C4603d.f16736u;
            if (c4603d == null || (interfaceC23407a = c4603d.f16755s) == null) {
                throw m19287j();
            }
            return interfaceC23407a;
        }

        /* renamed from: q */
        public final void m19294q(Context context, List interceptors, InterfaceC19766u antiAttackInterceptor, InterfaceC19766u authorizationInterceptor, InterfaceC7476b analytics) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(interceptors, "interceptors");
            Intrinsics.checkNotNullParameter(antiAttackInterceptor, "antiAttackInterceptor");
            Intrinsics.checkNotNullParameter(authorizationInterceptor, "authorizationInterceptor");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            if (C4603d.f16736u != null) {
                throw m19286i();
            }
            C4603d.f16736u = new C4603d(interceptors, antiAttackInterceptor, authorizationInterceptor, null);
            C5271a.f18243a.m21477c(context);
            C22269a.f66101a.m70925c(new C14011a(m19292o()), analytics);
        }

        public a() {
        }
    }

    public /* synthetic */ C4603d(List list, InterfaceC19766u interfaceC19766u, InterfaceC19766u interfaceC19766u2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, interfaceC19766u, interfaceC19766u2);
    }

    /* renamed from: s */
    public static final Unit m19274s(C4606g.a NetworkClientBuilder) {
        Intrinsics.checkNotNullParameter(NetworkClientBuilder, "$this$NetworkClientBuilder");
        NetworkClientBuilder.m19306c(new File(AbstractC8160a.m30717b().getCacheDir(), "MixerCache"));
        return Unit.INSTANCE;
    }

    /* renamed from: t */
    public static final Unit m19275t(C4606g.a NetworkClientBuilder) {
        Intrinsics.checkNotNullParameter(NetworkClientBuilder, "$this$NetworkClientBuilder");
        NetworkClientBuilder.m19306c(new File(AbstractC8160a.m30717b().getCacheDir(), "MixerCache"));
        return Unit.INSTANCE;
    }

    /* renamed from: v */
    public static final ClientCompat m19276v() {
        return AbstractC4595a.m19235a(new C4606g(C21545a.m69153a("aeMetrics"), new C14812a(), C21545a.m69153a("trackerDev"), C21545a.m69153a("aeMetrics"), C21545a.m69153a("trackerStg"), null, null, null, 224, null).m19300c(CollectionsKt.listOf(new C17511c())).m19299b(new C5205d(false)).m19302f(C4597c.f16697a).m19301d());
    }

    /* renamed from: u */
    public final ClientCompat m19277u() {
        return (ClientCompat) this.f16754r.getValue();
    }

    public C4603d(List list, InterfaceC19766u interfaceC19766u, InterfaceC19766u interfaceC19766u2) {
        this.f16737a = list;
        this.f16738b = interfaceC19766u;
        this.f16739c = interfaceC19766u2;
        AbIdInterceptor abIdInterceptor = new AbIdInterceptor();
        C17511c c17511c = new C17511c();
        C15397e c15397e = C15397e.f45480a;
        int i11 = 1;
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new InterfaceC19766u[]{abIdInterceptor, c17511c, c15397e, new C17509a(), new RetryInterceptor(null, i11, 0 == true ? 1 : 0), interfaceC19766u, interfaceC19766u2, new C3352c(), new C3350a()}), (Iterable) list);
        this.f16740d = listPlus;
        List listPlus2 = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new InterfaceC19766u[]{new AbIdInterceptor(), new C17511c(), c15397e, new C17509a(), interfaceC19766u, interfaceC19766u2, new C3352c(), new C3350a()}), (Iterable) list);
        this.f16741e = listPlus2;
        List listPlus3 = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new InterfaceC19766u[]{new AbIdInterceptor(), new C17511c(), c15397e, new C17509a(), new RetryInterceptor(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0), interfaceC19766u, new C17510b(), new C3352c()}), (Iterable) list);
        this.f16742f = listPlus3;
        this.f16743g = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new InterfaceC19766u[]{new AbIdInterceptor(), new C17511c(), new C3353d(), new C17509a(), new RetryInterceptor(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0), interfaceC19766u, interfaceC19766u2, new C3352c(), new C3350a()}), (Iterable) list);
        this.f16744h = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new InterfaceC19766u[]{new AbIdInterceptor(), new C17511c(), c15397e, new C17509a(), interfaceC19766u, interfaceC19766u2, new C17510b(), new C3352c(), new C3350a()}), (Iterable) list);
        C21861a c21861a = C21861a.f64931a;
        int i12 = 224;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Function1 function1 = null;
        Long l11 = null;
        Protocol protocol = null;
        this.f16745i = new C4606g(c21861a.m69870e(), new C3658c(), c21861a.m69866a(), c21861a.m69868c(), c21861a.m69872g(), function1, l11, protocol, i12, defaultConstructorMarker).m19300c(listPlus).m19301d();
        this.f16746j = new C4606g(c21861a.m69870e(), new C3664i(), c21861a.m69866a(), c21861a.m69868c(), c21861a.m69872g(), function1, l11, protocol, i12, defaultConstructorMarker).m19300c(listPlus).m19301d();
        long j11 = 30000L;
        this.f16747k = new C4606g(c21861a.m69870e(), new C3661f(), c21861a.m69866a(), c21861a.m69868c(), c21861a.m69872g(), new Function1() { // from class: com.aliexpress.aer.aernetwork.core.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4603d.m19274s((C4606g.a) obj);
            }
        }, j11, protocol, 128, defaultConstructorMarker).m19300c(CollectionsKt.plus((Collection) CollectionsKt.listOf(new C17493a("network_service_old")), (Iterable) listPlus)).m19301d();
        this.f16748l = new C4606g(c21861a.m69870e(), new C3661f(), c21861a.m69866a(), c21861a.m69868c(), c21861a.m69872g(), new Function1() { // from class: com.aliexpress.aer.aernetwork.core.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4603d.m19275t((C4606g.a) obj);
            }
        }, j11, null, 128, null).m19300c(listPlus2).m19301d();
        int i13 = 224;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        Function1 function12 = null;
        Long l12 = null;
        Protocol protocol2 = null;
        this.f16749m = new C4606g(C21545a.m69153a("payment"), new C3664i(), C21545a.m69153a("paymentDev"), c21861a.m69868c(), c21861a.m69872g(), function12, l12, protocol2, i13, defaultConstructorMarker2).m19300c(listPlus).m19301d();
        this.f16750n = new C4606g(c21861a.m69871f(), new C3664i(), c21861a.m69867b(), c21861a.m69869d(), c21861a.m69873h(), function12, l12, protocol2, i13, defaultConstructorMarker2).m19300c(listPlus).m19301d();
        this.f16751o = new C4606g(c21861a.m69871f(), new C3664i(), c21861a.m69867b(), c21861a.m69869d(), c21861a.m69873h(), function12, l12, protocol2, i13, defaultConstructorMarker2).m19300c(listPlus).m19303g(false).m19301d();
        this.f16752p = new C4606g(c21861a.m69871f(), new C3664i(), c21861a.m69867b(), c21861a.m69869d(), c21861a.m69873h(), function12, l12, protocol2, i13, defaultConstructorMarker2).m19300c(CollectionsKt.listOf(new C3351b())).m19303g(false).m19302f(C4602h.f16730a).m19301d();
        this.f16753q = new C4606g(c21861a.m69870e(), new C3664i(), c21861a.m69866a(), c21861a.m69868c(), c21861a.m69872g(), null, null, null, 224, null).m19300c(listPlus3).m19301d();
        this.f16754r = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.aernetwork.core.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4603d.m19276v();
            }
        });
        this.f16755s = C19668d.f57656a.m62792c();
    }
}
