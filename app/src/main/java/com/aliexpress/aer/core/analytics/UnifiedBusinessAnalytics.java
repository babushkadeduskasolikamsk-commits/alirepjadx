package com.aliexpress.aer.core.analytics;

import cf.C3675a;
import com.adjust.sdk.AdjustEvent;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import ne.C19431a;
import org.jetbrains.annotations.NotNull;
import p364kf.C17759a;
import p458oe.AbstractC19642d;
import p458oe.C19641c;
import p645ue.AbstractC22210a;
import p645ue.AbstractC22211b;
import pe.C20166c;
import pe.C20167d;
import pe.C20168e;
import s30.C21415i;

/* loaded from: classes.dex */
public final class UnifiedBusinessAnalytics implements InterfaceC4831v {

    /* renamed from: a */
    public final WeakReference f16983a;

    /* renamed from: b */
    public final InterfaceC4832w f16984b;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/UnifiedBusinessAnalytics$DeprecatedTrackerException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class DeprecatedTrackerException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeprecatedTrackerException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.UnifiedBusinessAnalytics$a */
    public static final class C4701a implements InterfaceC4832w {
        @Override // com.aliexpress.aer.core.analytics.InterfaceC4832w
        /* renamed from: a */
        public void mo19665a(AdjustEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            AbstractC19642d.m62732b(event);
        }

        @Override // com.aliexpress.aer.core.analytics.InterfaceC4832w
        /* renamed from: b */
        public void mo19666b(C3675a event) {
            Intrinsics.checkNotNullParameter(event, "event");
            AbstractC22210a.m70841a(event);
        }

        @Override // com.aliexpress.aer.core.analytics.InterfaceC4832w
        /* renamed from: c */
        public void mo19667c(C20166c event) {
            Intrinsics.checkNotNullParameter(event, "event");
            AbstractC4737k.m19788a(event);
        }

        @Override // com.aliexpress.aer.core.analytics.InterfaceC4832w
        /* renamed from: d */
        public void mo19668d(C20168e event) {
            Intrinsics.checkNotNullParameter(event, "event");
            AbstractC4737k.m19789b(event);
        }

        @Override // com.aliexpress.aer.core.analytics.InterfaceC4832w
        /* renamed from: e */
        public void mo19669e(C19431a event) {
            Intrinsics.checkNotNullParameter(event, "event");
            event.m62326a();
        }
    }

    public UnifiedBusinessAnalytics(WeakReference analytics, InterfaceC4832w tracker) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.f16983a = analytics;
        this.f16984b = tracker;
    }

    /* renamed from: k */
    public static final CharSequence m19652k(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        return ((String) entry.getKey()) + "=" + entry.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.InterfaceC4831v
    /* renamed from: a */
    public void mo19653a(Map parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        try {
            Result.Companion companion = Result.INSTANCE;
            m19654c(parameters.get("tracker"), m19656e(parameters));
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* renamed from: c */
    public final void m19654c(Object obj, Map map) {
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m19658g((String) it.next(), map);
            }
        } else {
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                m19658g(str, map);
            } else {
                m19664n(map);
            }
        }
    }

    /* renamed from: d */
    public final C3675a m19655d(Map map) {
        String strM70843b = AbstractC22211b.m70843b(map, "name");
        if (strM70843b == null) {
            return null;
        }
        String strM70843b2 = AbstractC22211b.m70843b(map, "spmC");
        if (strM70843b2 == null) {
            strM70843b2 = "0";
        }
        String strM70843b3 = AbstractC22211b.m70843b(map, "spmD");
        String str = strM70843b3 != null ? strM70843b3 : "0";
        String strM70843b4 = AbstractC22211b.m70843b(map, "eventType");
        return Intrinsics.areEqual(strM70843b4, "2101") ? C3675a.f12542e.m15901a(strM70843b, strM70843b2, str, map) : Intrinsics.areEqual(strM70843b4, "2201") ? C3675a.f12542e.m15903d(strM70843b, strM70843b2, str, map) : C3675a.f12542e.m15902c(strM70843b, map);
    }

    /* renamed from: e */
    public final Map m19656e(Map map) {
        Map mutableMap = MapsKt.toMutableMap(map);
        C4777h c4777h = (C4777h) this.f16983a.get();
        if (c4777h != null) {
            AbstractC22211b.m70845d(mutableMap, DictionaryKeys.V2_PAGENAME, c4777h.m19967x());
            AbstractC22211b.m70845d(mutableMap, "pageId", c4777h.m19952B().mo17148S0());
        }
        mutableMap.remove("tracker");
        return mutableMap;
    }

    /* renamed from: f */
    public final Map m19657f(Map map) {
        C4777h c4777h = (C4777h) this.f16983a.get();
        if (c4777h != null) {
            Map mutableMap = MapsKt.toMutableMap(map);
            AbstractC22211b.m70845d(mutableMap, "spmB", c4777h.m19951A());
            AbstractC22211b.m70845d(mutableMap, DictionaryKeys.V2_PAGENAME, c4777h.m19967x());
            AbstractC22211b.m70845d(mutableMap, "pageId", c4777h.m19952B().mo17148S0());
            Map mapMo17146H0 = c4777h.m19952B().mo17146H0();
            Intrinsics.checkNotNullExpressionValue(mapMo17146H0, "getKvMap(...)");
            for (Map.Entry entry : mapMo17146H0.entrySet()) {
                AbstractC22211b.m70845d(mutableMap, (String) entry.getKey(), (String) entry.getValue());
            }
            if (mutableMap != null) {
                return mutableMap;
            }
        }
        return map;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: g */
    public final void m19658g(String str, Map map) {
        C4777h c4777h;
        InterfaceC18308h1 interfaceC18308h1M19966w;
        C20167d c20167d;
        Map mapM75830unboximpl = null;
        if (C17759a.m57817M() && (c4777h = (C4777h) this.f16983a.get()) != null && (interfaceC18308h1M19966w = c4777h.m19966w()) != null && (c20167d = (C20167d) interfaceC18308h1M19966w.getValue()) != null) {
            mapM75830unboximpl = c20167d.m75830unboximpl();
        }
        switch (str.hashCode()) {
            case -1422313585:
                if (str.equals("adjust")) {
                    m19659h(map);
                    return;
                }
                break;
            case -426874039:
                if (str.equals("monetization")) {
                    m19662l(map);
                    return;
                }
                break;
            case 3495:
                if (str.equals("mt")) {
                    m19663m(map);
                    return;
                }
                break;
            case 96462:
                if (str.equals("aer")) {
                    m19660i(map, mapM75830unboximpl);
                    return;
                }
                break;
            case 497130182:
                if (str.equals("facebook")) {
                    m19661j(map);
                    return;
                }
                break;
        }
        m19664n(map);
    }

    /* renamed from: h */
    public final void m19659h(Map map) {
        this.f16984b.mo19665a(C19641c.f57601a.m62726a(map));
    }

    /* renamed from: i */
    public final void m19660i(Map map, Map map2) {
        C20168e c20168eM75834build2lxih3k$core_analytics_release = C20168e.Companion.m75834build2lxih3k$core_analytics_release(map, map2);
        if (c20168eM75834build2lxih3k$core_analytics_release != null) {
            this.f16984b.mo19668d(c20168eM75834build2lxih3k$core_analytics_release);
        }
    }

    /* renamed from: j */
    public final void m19661j(Map map) {
        String strJoinToString$default = CollectionsKt.joinToString$default(map.entrySet(), null, null, null, 0, null, new Function1() { // from class: com.aliexpress.aer.core.analytics.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UnifiedBusinessAnalytics.m19652k((Map.Entry) obj);
            }
        }, 31, null);
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new DeprecatedTrackerException("Facebook analytics is deprecated. Parameters: " + strJoinToString$default), null, 2, null);
    }

    /* renamed from: l */
    public final void m19662l(Map map) {
        this.f16984b.mo19667c(C20166c.Companion.build(map));
    }

    /* renamed from: m */
    public final void m19663m(Map map) {
        this.f16984b.mo19669e(C19431a.f57043c.m62327a(map));
    }

    /* renamed from: n */
    public final void m19664n(Map map) {
        C3675a c3675aM19655d = m19655d(m19657f(map));
        if (c3675aM19655d != null) {
            this.f16984b.mo19666b(c3675aM19655d);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UnifiedBusinessAnalytics(WeakReference analytics) {
        this(analytics, new C4701a());
        Intrinsics.checkNotNullParameter(analytics, "analytics");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UnifiedBusinessAnalytics(C4777h analytics) {
        this(new WeakReference(analytics));
        Intrinsics.checkNotNullParameter(analytics, "analytics");
    }
}
