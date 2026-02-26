package ch;

import com.aliexpress.aer.core.network.model.request.Request;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import okhttp3.InterfaceC19723m;
import p220fh.C14496e;
import p519qh.AbstractC20482e;
import p555rh.C20821e;
import p744xg.InterfaceC22985a;
import p744xg.InterfaceC22986b;
import p744xg.InterfaceC22987c;
import p815zg.InterfaceC23407a;

/* renamed from: ch.a */
/* loaded from: classes.dex */
public final class C3687a implements InterfaceC23407a {

    /* renamed from: h */
    public static final a f12564h = new a(null);

    /* renamed from: a */
    public final InterfaceC22987c f12565a;

    /* renamed from: b */
    public final InterfaceC22986b f12566b;

    /* renamed from: c */
    public final C3689c f12567c;

    /* renamed from: d */
    public final C3691e f12568d;

    /* renamed from: e */
    public final C20821e f12569e;

    /* renamed from: f */
    public final C14496e f12570f;

    /* renamed from: g */
    public final Map f12571g;

    /* renamed from: ch.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: ch.a$b */
    public static final class b implements Function0 {

        /* renamed from: b */
        public final /* synthetic */ Request f12573b;

        public b(Request request) {
            this.f12573b = request;
        }

        /* renamed from: a */
        public final void m15946a() {
            C3687a.this.f12571g.remove(AbstractC20482e.m65484a(this.f12573b));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m15946a();
            return Unit.INSTANCE;
        }
    }

    public C3687a(File cacheDirectory, InterfaceC19723m cookieJar, InterfaceC22985a dataSerializer, InterfaceC22987c readerProvider, InterfaceC22986b mapperProvider, Set systemInterceptors) {
        Intrinsics.checkNotNullParameter(cacheDirectory, "cacheDirectory");
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        Intrinsics.checkNotNullParameter(dataSerializer, "dataSerializer");
        Intrinsics.checkNotNullParameter(readerProvider, "readerProvider");
        Intrinsics.checkNotNullParameter(mapperProvider, "mapperProvider");
        Intrinsics.checkNotNullParameter(systemInterceptors, "systemInterceptors");
        this.f12565a = readerProvider;
        this.f12566b = mapperProvider;
        this.f12567c = new C3689c(systemInterceptors);
        this.f12568d = new C3691e(cookieJar, cacheDirectory);
        this.f12569e = new C20821e(dataSerializer);
        this.f12570f = new C14496e(mo15942c());
        this.f12571g = new LinkedHashMap();
    }

    @Override // p815zg.InterfaceC23407a
    /* renamed from: a */
    public InterfaceC19693e mo15940a(Request request, InterfaceC19694f callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return m15943e(m15945g(this.f12568d.m15958e(request.getConfiguration()), request), request, this.f12570f.m51015a(request), callback);
    }

    @Override // p815zg.InterfaceC23407a
    /* renamed from: b */
    public Object mo15941b(Request request, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        mo15940a(request, new C3688b(safeContinuation, request, this.f12565a, this.f12566b.mo62788a(request), new b(request)));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // p815zg.InterfaceC23407a
    /* renamed from: c */
    public C20821e mo15942c() {
        return this.f12569e;
    }

    /* renamed from: e */
    public final InterfaceC19693e m15943e(C19769x c19769x, Request request, C19770y c19770y, InterfaceC19694f interfaceC19694f) {
        m15944f(request);
        InterfaceC19693e interfaceC19693eMo62955a = c19769x.mo62955a(c19770y);
        this.f12571g.put(AbstractC20482e.m65484a(request), interfaceC19693eMo62955a);
        FirebasePerfOkHttpClient.enqueue(interfaceC19693eMo62955a, interfaceC19694f);
        return interfaceC19693eMo62955a;
    }

    /* renamed from: f */
    public final void m15944f(Request request) {
        InterfaceC19693e interfaceC19693e = (InterfaceC19693e) this.f12571g.remove(AbstractC20482e.m65484a(request));
        if (interfaceC19693e != null) {
            interfaceC19693e.cancel();
            AbstractC20482e.m65484a(request);
        }
    }

    /* renamed from: g */
    public final C19769x m15945g(C19769x c19769x, Request request) {
        return this.f12567c.m15953c(c19769x, request);
    }
}
