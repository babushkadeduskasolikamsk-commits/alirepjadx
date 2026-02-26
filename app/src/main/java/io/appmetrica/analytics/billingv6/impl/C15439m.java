package io.appmetrica.analytics.billingv6.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.billingv6.impl.m */
/* loaded from: classes5.dex */
public final class C15439m extends Lambda implements Function0 {

    /* renamed from: a */
    public final /* synthetic */ Map f45649a;

    /* renamed from: b */
    public final /* synthetic */ Map f45650b;

    /* renamed from: c */
    public final /* synthetic */ C15442p f45651c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15439m(LinkedHashMap linkedHashMap, Map map, C15442p c15442p) {
        super(0);
        this.f45649a = linkedHashMap;
        this.f45650b = map;
        this.f45651c = c15442p;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map map = this.f45649a;
        Map map2 = this.f45650b;
        C15442p c15442p = this.f45651c;
        C15446t.m53588a(map, map2, c15442p.f45660d, c15442p.f45659c.getBillingInfoManager());
        return Unit.INSTANCE;
    }
}
