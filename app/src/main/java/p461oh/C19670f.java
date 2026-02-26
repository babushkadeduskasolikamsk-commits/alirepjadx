package p461oh;

import com.aliexpress.aer.core.network.gson.NullSafetyTypeAdapterFactory;
import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.google.gson.C12364d;
import com.google.gson.Gson;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p220fh.C14493b;
import p744xg.InterfaceC22985a;
import p744xg.InterfaceC22986b;
import p744xg.InterfaceC22987c;

/* renamed from: oh.f */
/* loaded from: classes.dex */
public final class C19670f {

    /* renamed from: b */
    public static AerInterceptor f57659b;

    /* renamed from: c */
    public static AerInterceptor f57660c;

    /* renamed from: a */
    public static final C19670f f57658a = new C19670f();

    /* renamed from: d */
    public static final Lazy f57661d = LazyKt.lazy(new Function0() { // from class: oh.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C19670f.m62794c();
        }
    });

    /* renamed from: c */
    public static final Gson m62794c() {
        return new C12364d().m44621f(NullSafetyTypeAdapterFactory.f18037a).m44618c();
    }

    /* renamed from: d */
    public static final void m62795d(AerInterceptor authorizationInterceptor, AerInterceptor antiAttackInterceptor) {
        Intrinsics.checkNotNullParameter(authorizationInterceptor, "authorizationInterceptor");
        Intrinsics.checkNotNullParameter(antiAttackInterceptor, "antiAttackInterceptor");
        f57659b = authorizationInterceptor;
        f57660c = antiAttackInterceptor;
    }

    /* renamed from: b */
    public final Gson m62796b() {
        return (Gson) f57661d.getValue();
    }

    /* renamed from: e */
    public final AerInterceptor m62797e() {
        AerInterceptor aerInterceptor = f57660c;
        if (aerInterceptor != null) {
            return aerInterceptor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("antiAttackInterceptor");
        return null;
    }

    /* renamed from: f */
    public final AerInterceptor m62798f() {
        AerInterceptor aerInterceptor = f57659b;
        if (aerInterceptor != null) {
            return aerInterceptor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authorizationInterceptor");
        return null;
    }

    /* renamed from: g */
    public final Gson m62799g() {
        Gson gsonM62796b = m62796b();
        Intrinsics.checkNotNullExpressionValue(gsonM62796b, "<get-gson>(...)");
        return gsonM62796b;
    }

    /* renamed from: h */
    public final Set m62800h() {
        return C19665a.f57651a.m62787a();
    }

    /* renamed from: i */
    public final InterfaceC22986b m62801i() {
        return new C19666b(m62799g());
    }

    /* renamed from: j */
    public final InterfaceC22987c m62802j() {
        return new C19671g();
    }

    /* renamed from: k */
    public final InterfaceC22985a m62803k() {
        return new C14493b(m62799g());
    }
}
