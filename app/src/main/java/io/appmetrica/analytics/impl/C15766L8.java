package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.L8 */
/* loaded from: classes6.dex */
public final class C15766L8 implements ProtobufConverter {
    /* renamed from: a */
    public static C16527q9 m53985a(C15742K8 c15742k8) {
        C16527q9 c16527q9 = new C16527q9();
        c16527q9.f48389d = new int[c15742k8.f46387b.size()];
        Iterator it = c15742k8.f46387b.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            c16527q9.f48389d[i11] = ((Integer) it.next()).intValue();
            i11++;
        }
        c16527q9.f48388c = c15742k8.f46389d;
        c16527q9.f48387b = c15742k8.f46388c;
        c16527q9.f48386a = c15742k8.f46386a;
        return c16527q9;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final /* bridge */ /* synthetic */ Object fromModel(Object obj) {
        return m53985a((C15742K8) obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        C16527q9 c16527q9 = (C16527q9) obj;
        return new C15742K8(c16527q9.f48386a, c16527q9.f48387b, c16527q9.f48388c, CollectionUtils.hashSetFromIntArray(c16527q9.f48389d));
    }
}
