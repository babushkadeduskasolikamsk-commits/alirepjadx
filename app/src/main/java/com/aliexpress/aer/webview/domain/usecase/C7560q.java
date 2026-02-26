package com.aliexpress.aer.webview.domain.usecase;

import android.net.Uri;
import com.aliexpress.aer.webview.domain.entity.WindvaneRedirectConfig;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p248go.C14936a;
import p745xh.C22991a;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.q */
/* loaded from: classes4.dex */
public final class C7560q {

    /* renamed from: d */
    public static final a f23431d = new a(null);

    /* renamed from: e */
    public static final WindvaneRedirectConfig f23432e = new WindvaneRedirectConfig(SetsKt.setOf("https"), SetsKt.setOf((Object[]) new String[]{"trade.aliexpress.ru", "*.trade.aliexpress.ru"}));

    /* renamed from: a */
    public final C14936a f23433a;

    /* renamed from: b */
    public final C7556m f23434b;

    /* renamed from: c */
    public final Lazy f23435c;

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.q$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7560q(C14936a analyticsService) {
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.f23433a = analyticsService;
        this.f23434b = new C7556m();
        this.f23435c = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.webview.domain.usecase.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7560q.m28622b();
            }
        });
    }

    /* renamed from: b */
    public static final WindvaneRedirectConfig m28622b() {
        WindvaneRedirectConfig windvaneRedirectConfig = (WindvaneRedirectConfig) new Gson().m44585n(C22991a.f68269m.m72855n("windvane_redirect_config"), WindvaneRedirectConfig.class);
        return windvaneRedirectConfig == null ? f23432e : windvaneRedirectConfig;
    }

    /* renamed from: c */
    public final WindvaneRedirectConfig m28623c() {
        return (WindvaneRedirectConfig) this.f23435c.getValue();
    }

    /* renamed from: d */
    public final boolean m28624d(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            if (CollectionsKt.contains(m28623c().getSchemes(), uri.getScheme())) {
                C7556m c7556m = this.f23434b;
                String host = uri.getHost();
                Intrinsics.checkNotNull(host);
                if (c7556m.m28615a(host, m28623c().getHosts())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e11) {
            this.f23433a.m52291b(new Exception("Failed to check if windvane deeplink for uri={" + uri + "}", e11));
            return false;
        }
    }
}
