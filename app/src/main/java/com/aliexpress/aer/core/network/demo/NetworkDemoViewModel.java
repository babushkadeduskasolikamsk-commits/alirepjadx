package com.aliexpress.aer.core.network.demo;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import p461oh.C19668d;
import p519qh.AbstractC20482e;
import p555rh.C20818b;
import p708wg.C22752a;
import p708wg.C22754c;
import p815zg.InterfaceC23407a;
import vg.C22498a;

/* loaded from: classes4.dex */
public final class NetworkDemoViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final InterfaceC23407a f18003d = C19668d.f57656a.m62792c();

    /* renamed from: e */
    public final InterfaceC18367v0 f18004e = AbstractC18290b1.m58764b(0, 0, null, 7, null);

    /* renamed from: f */
    public final InterfaceC18367v0 f18005f = AbstractC18290b1.m58764b(0, 0, null, 7, null);

    /* renamed from: g */
    public final List f18006g;

    /* renamed from: com.aliexpress.aer.core.network.demo.NetworkDemoViewModel$a */
    public static final class C5185a implements Function1 {

        /* renamed from: com.aliexpress.aer.core.network.demo.NetworkDemoViewModel$a$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f18008a;

            /* renamed from: b */
            public final /* synthetic */ NetworkDemoViewModel f18009b;

            public a(RequestBuilder requestBuilder, NetworkDemoViewModel networkDemoViewModel) {
                this.f18008a = requestBuilder;
                this.f18009b = networkDemoViewModel;
            }

            /* renamed from: a */
            public final void m21162a(C20818b interceptors) {
                Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
                this.f18008a.getInterceptorStorage().m66667b(new C22498a(new NetworkDemoViewModel$routes$1$1$1(this.f18009b)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21162a((C20818b) obj);
                return Unit.INSTANCE;
            }
        }

        public C5185a() {
        }

        /* renamed from: a */
        public final void m21161a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.interceptors(new a(configure, NetworkDemoViewModel.this));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21161a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.demo.NetworkDemoViewModel$b */
    public static final class C5186b implements Function1 {

        /* renamed from: com.aliexpress.aer.core.network.demo.NetworkDemoViewModel$b$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f18011a;

            /* renamed from: b */
            public final /* synthetic */ NetworkDemoViewModel f18012b;

            public a(RequestBuilder requestBuilder, NetworkDemoViewModel networkDemoViewModel) {
                this.f18011a = requestBuilder;
                this.f18012b = networkDemoViewModel;
            }

            /* renamed from: a */
            public final void m21164a(C20818b interceptors) {
                Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
                this.f18011a.getInterceptorStorage().m66667b(new C22498a(new NetworkDemoViewModel$routes$2$1$1(this.f18012b)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21164a((C20818b) obj);
                return Unit.INSTANCE;
            }
        }

        public C5186b() {
        }

        /* renamed from: a */
        public final void m21163a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.interceptors(new a(configure, NetworkDemoViewModel.this));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21163a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public NetworkDemoViewModel() {
        C22754c c22754c = new C22754c();
        c22754c.m52098a(new C5185a());
        Unit unit = Unit.INSTANCE;
        C22752a c22752a = new C22752a();
        c22752a.m52098a(new C5186b());
        this.f18006g = CollectionsKt.listOf((Object[]) new Request[]{c22754c, c22752a});
    }

    /* renamed from: T */
    public final void m21155T(Request request) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), C18527z0.m59437b(), null, new NetworkDemoViewModel$call$1(request, this, null), 2, null);
    }

    /* renamed from: U */
    public final InterfaceC18367v0 m21156U() {
        return this.f18004e;
    }

    /* renamed from: V */
    public final InterfaceC18367v0 m21157V() {
        return this.f18005f;
    }

    /* renamed from: W */
    public final List m21158W() {
        return this.f18006g;
    }

    /* renamed from: X */
    public final String[] m21159X() {
        List list = this.f18006g;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) CollectionsKt.last(StringsKt.split$default((CharSequence) AbstractC20482e.m65484a((Request) it.next()), new String[]{"."}, false, 0, 6, (Object) null)));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: Y */
    public final InterfaceC18512v1 m21160Y(String str) {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new NetworkDemoViewModel$postOkHttpResponseData$1(this, str, null), 3, null);
    }
}
