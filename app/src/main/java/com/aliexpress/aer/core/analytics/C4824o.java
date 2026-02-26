package com.aliexpress.aer.core.analytics;

import android.content.Context;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.framework.manager.shipTo.City;
import com.aliexpress.framework.manager.shipTo.Region;
import com.aliexpress.framework.pojo.MailingAddress;
import com.aliexpress.service.app.AbstractC8160a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p460og.C19661b;
import pg.InterfaceC20182a;

/* renamed from: com.aliexpress.aer.core.analytics.o */
/* loaded from: classes.dex */
public final class C4824o {

    /* renamed from: a */
    public static final C4824o f17287a = new C4824o();

    /* renamed from: b */
    public static final Lazy f17288b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4824o.m20132s();
        }
    });

    /* renamed from: c */
    public static final Lazy f17289c = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4824o.m20134u();
        }
    });

    /* renamed from: d */
    public static final Lazy f17290d = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4824o.m20130f();
        }
    });

    /* renamed from: e */
    public static final Lazy f17291e = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4824o.m20131g();
        }
    });

    /* renamed from: f */
    public static final Lazy f17292f = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4824o.m20133t();
        }
    });

    /* renamed from: f */
    public static final Context m20130f() {
        return AbstractC8160a.m30717b();
    }

    /* renamed from: g */
    public static final String m20131g() {
        C4825p c4825p = C4825p.f17293a;
        Context contextM20137j = f17287a.m20137j();
        Intrinsics.checkNotNullExpressionValue(contextM20137j, "<get-appContext>(...)");
        return c4825p.m20151c(contextM20137j);
    }

    /* renamed from: s */
    public static final InterfaceC20182a m20132s() {
        return C19661b.f57648a.m62785d();
    }

    /* renamed from: t */
    public static final String m20133t() {
        C4825p c4825p = C4825p.f17293a;
        Context contextM20137j = f17287a.m20137j();
        Intrinsics.checkNotNullExpressionValue(contextM20137j, "<get-appContext>(...)");
        return c4825p.m20156j(contextM20137j);
    }

    /* renamed from: u */
    public static final Map m20134u() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C4824o c4824o = f17287a;
        String strM20138k = c4824o.m20138k();
        if (strM20138k != null) {
        }
        String strM20138k2 = c4824o.m20138k();
        if (strM20138k2 != null) {
        }
        linkedHashMap.put("MyTrackerInstanceId", c4824o.m20142o());
        return linkedHashMap;
    }

    /* renamed from: h */
    public final String m20135h() {
        return C4825p.f17293a.m20150b();
    }

    /* renamed from: i */
    public final String m20136i() {
        return C4825p.f17293a.m20149a();
    }

    /* renamed from: j */
    public final Context m20137j() {
        return (Context) f17290d.getValue();
    }

    /* renamed from: k */
    public final String m20138k() {
        return (String) f17291e.getValue();
    }

    /* renamed from: l */
    public final Map m20139l() {
        String code;
        String code2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C4824o c4824o = f17287a;
        String strM20143p = c4824o.m20143p();
        linkedHashMap.put("pageId", strM20143p);
        String strM20140m = c4824o.m20140m();
        if (strM20140m != null) {
        }
        String strM20135h = c4824o.m20135h();
        if (strM20135h != null) {
        }
        String strM20144q = c4824o.m20144q(strM20143p);
        if (strM20144q != null) {
        }
        String strMo64656b = c4824o.m20141n().mo64656b();
        if (strMo64656b != null) {
        }
        C7940a c7940a = C7940a.f24493a;
        Region region = c7940a.mo29931b().getRegion();
        String str = "";
        if (region == null || (code = region.getCode()) == null) {
            code = "";
        }
        linkedHashMap.put(MailingAddress.NEED_UPDATE_PROVINCE, code);
        City city = c7940a.mo29931b().getCity();
        if (city != null && (code2 = city.getCode()) != null) {
            str = code2;
        }
        linkedHashMap.put(MailingAddress.NEED_UPDATE_CITY, str);
        String strM20136i = c4824o.m20136i();
        if (strM20136i != null) {
            linkedHashMap.put("AdjustID", strM20136i);
        }
        return linkedHashMap;
    }

    /* renamed from: m */
    public final String m20140m() {
        return C4825p.f17293a.m20155i();
    }

    /* renamed from: n */
    public final InterfaceC20182a m20141n() {
        return (InterfaceC20182a) f17288b.getValue();
    }

    /* renamed from: o */
    public final String m20142o() {
        return (String) f17292f.getValue();
    }

    /* renamed from: p */
    public final String m20143p() {
        return C4825p.f17293a.m20158l();
    }

    /* renamed from: q */
    public final String m20144q(String str) {
        return C4825p.f17293a.m20161o(str);
    }

    /* renamed from: r */
    public final Map m20145r() {
        return (Map) f17289c.getValue();
    }
}
