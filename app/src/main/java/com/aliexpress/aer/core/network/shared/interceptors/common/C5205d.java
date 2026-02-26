package com.aliexpress.aer.core.network.shared.interceptors.common;

import com.aliexpress.aer.core.analytics.C4826q;
import com.aliexpress.aer.core.analytics.aer.configs.AerAnalyticsOmitConfig;
import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import okhttp3.AbstractC19771z;
import okhttp3.C19770y;
import okio.C19781e;
import p709wh.AbstractC22757b;
import p745xh.C22991a;
import va0.AbstractC22443a;
import va0.AbstractC22454i;
import va0.AbstractC22465t;
import va0.C22449d;

/* renamed from: com.aliexpress.aer.core.network.shared.interceptors.common.d */
/* loaded from: classes.dex */
public final class C5205d extends AerInterceptor {

    /* renamed from: f */
    public static final a f18071f = new a(null);

    /* renamed from: a */
    public final boolean f18072a;

    /* renamed from: b */
    public final Lazy f18073b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.network.shared.interceptors.common.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5205d.m21235j();
        }
    });

    /* renamed from: c */
    public final Lazy f18074c = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.network.shared.interceptors.common.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5205d.m21233d(this.f18070a);
        }
    });

    /* renamed from: d */
    public final AbstractC22443a f18075d = AbstractC22465t.m71739b(null, new Function1() { // from class: com.aliexpress.aer.core.network.shared.interceptors.common.c
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C5205d.m21234i((C22449d) obj);
        }
    }, 1, null);

    /* renamed from: e */
    public final List f18076e = CollectionsKt.listOf((Object[]) new String[]{"/v1/collect/aer", "/event"});

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.common.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5205d(boolean z11) {
        this.f18072a = z11;
    }

    /* renamed from: d */
    public static final C4826q m21233d(C5205d c5205d) {
        AerAnalyticsOmitConfig aerAnalyticsOmitConfigM21238g = c5205d.m21238g();
        Map omitFields = aerAnalyticsOmitConfigM21238g != null ? aerAnalyticsOmitConfigM21238g.getOmitFields() : null;
        if (omitFields == null) {
            omitFields = MapsKt.emptyMap();
        }
        return new C4826q(omitFields);
    }

    /* renamed from: i */
    public static final Unit m21234i(C22449d Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m71675e(true);
        return Unit.INSTANCE;
    }

    /* renamed from: j */
    public static final AerAnalyticsOmitConfig m21235j() {
        return (AerAnalyticsOmitConfig) AbstractC22757b.m72411b(C22991a.f68269m, "analytics_field_omit", AerAnalyticsOmitConfig.INSTANCE.serializer());
    }

    /* renamed from: e */
    public final String m21236e(C19770y c19770y) {
        C19781e c19781e = new C19781e();
        AbstractC19771z abstractC19771zM63655a = c19770y.m63655a();
        if (abstractC19771zM63655a != null) {
            abstractC19771zM63655a.writeTo(c19781e);
        }
        return c19781e.m63801U();
    }

    /* renamed from: f */
    public final C4826q m21237f() {
        return (C4826q) this.f18074c.getValue();
    }

    /* renamed from: g */
    public final AerAnalyticsOmitConfig m21238g() {
        return (AerAnalyticsOmitConfig) this.f18073b.getValue();
    }

    /* renamed from: h */
    public final boolean m21239h(C19770y c19770y) {
        return this.f18076e.contains(c19770y.m63666l().m63312x().getPath());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.C19687a0 intercept(okhttp3.InterfaceC19766u.a r10) {
        /*
            r9 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            okhttp3.y r0 = r10.mo57731b()
            com.aliexpress.aer.core.analytics.aer.configs.AerAnalyticsOmitConfig r1 = r9.m21238g()
            r2 = 0
            if (r1 == 0) goto L1b
            java.lang.Boolean r1 = r1.getEnabled()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            goto L1c
        L1b:
            r1 = 0
        L1c:
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L36
            com.aliexpress.aer.core.analytics.aer.configs.AerAnalyticsOmitConfig r1 = r9.m21238g()
            if (r1 == 0) goto L2b
            java.util.Map r1 = r1.getOmitFields()
            goto L2c
        L2b:
            r1 = r4
        L2c:
            if (r1 == 0) goto L36
            boolean r1 = r9.m21239h(r0)
            if (r1 == 0) goto L36
            r1 = 1
            goto L37
        L36:
            r1 = 0
        L37:
            if (r1 != 0) goto L3e
            okhttp3.a0 r10 = r10.mo57730a(r0)
            return r10
        L3e:
            java.lang.String r1 = r9.m21236e(r0)
            kotlinx.serialization.json.JsonObject r1 = r9.m21240k(r1)
            if (r1 != 0) goto L4d
            okhttp3.a0 r10 = r10.mo57730a(r0)
            return r10
        L4d:
            boolean r5 = r9.f18072a
            if (r5 == 0) goto L5a
            com.aliexpress.aer.core.analytics.q r2 = r9.m21237f()
            kotlinx.serialization.json.JsonObject r1 = r2.m20167a(r1, r3)
            goto Laa
        L5a:
            java.lang.String r3 = "events"
            java.lang.Object r1 = r1.get(r3)
            kotlinx.serialization.json.JsonElement r1 = (kotlinx.serialization.json.JsonElement) r1
            if (r1 == 0) goto Ld3
            kotlinx.serialization.json.JsonArray r1 = va0.AbstractC22454i.m71708k(r1)
            if (r1 == 0) goto Ld3
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r6)
            r5.<init>(r6)
            java.util.Iterator r1 = r1.iterator()
        L79:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L98
            java.lang.Object r6 = r1.next()
            kotlinx.serialization.json.JsonElement r6 = (kotlinx.serialization.json.JsonElement) r6
            boolean r7 = r6 instanceof kotlinx.serialization.json.JsonObject
            if (r7 == 0) goto L94
            com.aliexpress.aer.core.analytics.q r7 = r9.m21237f()
            kotlinx.serialization.json.JsonObject r6 = (kotlinx.serialization.json.JsonObject) r6
            r8 = 2
            kotlinx.serialization.json.JsonObject r6 = com.aliexpress.aer.core.analytics.C4826q.m20166b(r7, r6, r2, r8, r4)
        L94:
            r5.add(r6)
            goto L79
        L98:
            kotlinx.serialization.json.JsonObject r1 = new kotlinx.serialization.json.JsonObject
            kotlinx.serialization.json.JsonArray r2 = new kotlinx.serialization.json.JsonArray
            r2.<init>(r5)
            kotlin.Pair r2 = kotlin.TuplesKt.m57998to(r3, r2)
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r2)
            r1.<init>(r2)
        Laa:
            okhttp3.z$a r2 = okhttp3.AbstractC19771z.Companion
            java.lang.String r1 = r1.toString()
            okhttp3.z r3 = r0.m63655a()
            if (r3 == 0) goto Lba
            okhttp3.v r4 = r3.contentType()
        Lba:
            okhttp3.z r1 = r2.m63684b(r1, r4)
            okhttp3.y$a r2 = r0.m63663i()
            java.lang.String r0 = r0.m63662h()
            okhttp3.y$a r0 = r2.m63673g(r0, r1)
            okhttp3.y r0 = r0.m63668b()
            okhttp3.a0 r10 = r10.mo57730a(r0)
            return r10
        Ld3:
            okhttp3.a0 r10 = r10.mo57730a(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.network.shared.interceptors.common.C5205d.intercept(okhttp3.u$a):okhttp3.a0");
    }

    /* renamed from: k */
    public final JsonObject m21240k(String str) {
        try {
            return AbstractC22454i.m71709l(this.f18075d.m71661h(str));
        } catch (Exception unused) {
            return null;
        }
    }
}
