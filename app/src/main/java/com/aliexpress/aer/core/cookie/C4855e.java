package com.aliexpress.aer.core.cookie;

import android.content.Context;
import android.webkit.CookieManager;
import com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase;
import com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase;
import com.aliexpress.service.app.AbstractC8160a;
import dk.C14059a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.cookie.e */
/* loaded from: classes.dex */
public final class C4855e {

    /* renamed from: a */
    public static final C4855e f17346a = new C4855e();

    /* renamed from: b */
    public static final Lazy f17347b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.cookie.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4855e.m20247d();
        }
    });

    /* renamed from: c */
    public static final Lazy f17348c = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.cookie.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4855e.m20246c();
        }
    });

    /* renamed from: d */
    public static final InterfaceC4856f f17349d;

    static {
        C14059a c14059aM49704b = C14059a.m49704b();
        Intrinsics.checkNotNullExpressionValue(c14059aM49704b, "getInstance(...)");
        f17349d = new DomainsStorageImpl(c14059aM49704b);
    }

    /* renamed from: c */
    public static final AerCookieManager m20246c() {
        C4855e c4855e = f17346a;
        return new AerCookieManager(c4855e.m20249f(), c4855e.m20252i(), c4855e.m20251h());
    }

    /* renamed from: d */
    public static final CookieManager m20247d() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        return AbstractC4864n.m20260b(contextM30717b);
    }

    /* renamed from: e */
    public final AerCookieManager m20248e() {
        return (AerCookieManager) f17348c.getValue();
    }

    /* renamed from: f */
    public final CookieManager m20249f() {
        return (CookieManager) f17347b.getValue();
    }

    /* renamed from: g */
    public final AerCookieManager m20250g() {
        return m20248e();
    }

    /* renamed from: h */
    public final ClearUserCookiesUseCase m20251h() {
        return new ClearUserCookiesUseCase(m20249f(), f17349d);
    }

    /* renamed from: i */
    public final LoadChinaCookiesAndSetUseCase m20252i() {
        return new LoadChinaCookiesAndSetUseCase(m20249f(), new C4861k(), f17349d, null, 8, null);
    }
}
