package com.aliexpress.aer.core.analytics.aer.p069db;

import com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.C4758a;
import com.google.gson.C12364d;
import com.google.gson.Gson;
import com.google.gson.ToNumberPolicy;
import com.google.gson.typeadapters.RuntimeTypeAdapterFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import pe.AbstractC20164a;
import pe.C20166c;
import pe.C20168e;
import pe.C20169f;
import tf.C21853a;

/* renamed from: com.aliexpress.aer.core.analytics.aer.db.l */
/* loaded from: classes.dex */
public final class C4730l {

    /* renamed from: a */
    public static final C4730l f17050a = new C4730l();

    /* renamed from: b */
    public static final Lazy f17051b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.aer.db.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4730l.m19760d();
        }
    });

    /* renamed from: b */
    public static final String m19759b(AbstractC20164a abstractC20164a) {
        if (abstractC20164a != null) {
            return f17050a.m19764c().m44594x(abstractC20164a, AbstractC20164a.class);
        }
        return null;
    }

    /* renamed from: d */
    public static final Gson m19760d() {
        return new C12364d().m44621f(RuntimeTypeAdapterFactory.m44870f(AbstractC20164a.class, "type").m44871g(C20168e.class, "aer").m44871g(C20166c.class, "monetization").m44871g(C20169f.class, "temporary")).m44623h(ToNumberPolicy.LONG_OR_DOUBLE).m44622g(C21853a.f64909a).m44618c();
    }

    /* renamed from: e */
    public static final AbstractC20164a m19761e(String str) {
        if (str != null) {
            return (AbstractC20164a) f17050a.m19764c().m44585n(str, AbstractC20164a.class);
        }
        return null;
    }

    /* renamed from: f */
    public static final C4758a m19762f(String str) {
        if (str != null) {
            return (C4758a) f17050a.m19764c().m44585n(str, C4758a.class);
        }
        return null;
    }

    /* renamed from: g */
    public static final String m19763g(C4758a c4758a) {
        if (c4758a != null) {
            return f17050a.m19764c().m44594x(c4758a, C4758a.class);
        }
        return null;
    }

    /* renamed from: c */
    public final Gson m19764c() {
        return (Gson) f17051b.getValue();
    }
}
