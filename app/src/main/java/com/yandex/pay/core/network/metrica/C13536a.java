package com.yandex.pay.core.network.metrica;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;

/* renamed from: com.yandex.pay.core.network.metrica.a */
/* loaded from: classes4.dex */
public final class C13536a extends AbstractC19579b {

    /* renamed from: a */
    public final String f40192a;

    /* renamed from: b */
    public final String f40193b;

    /* renamed from: c */
    public final Map f40194c;

    public C13536a(String traceName, long j11, long j12, boolean z11) {
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        this.f40192a = "trace_event_" + traceName;
        this.f40193b = "Информация о трейсинге определенного флоу";
        this.f40194c = MapsKt.mapOf(TuplesKt.m57998to("trace_start", String.valueOf(j11)), TuplesKt.m57998to("trace_end", String.valueOf(j12)), TuplesKt.m57998to("trace_total", String.valueOf(j12 - j11)), TuplesKt.m57998to("trace_success", String.valueOf(z11)));
    }

    @Override // o60.AbstractC19579b
    /* renamed from: a */
    public Map mo48054a() {
        return this.f40194c;
    }

    @Override // o60.AbstractC19579b
    /* renamed from: c */
    public String mo48055c() {
        return this.f40192a;
    }
}
