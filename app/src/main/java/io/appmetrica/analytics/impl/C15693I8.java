package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.I8 */
/* loaded from: classes6.dex */
public final class C15693I8 {

    /* renamed from: a */
    public final int f46235a;

    /* renamed from: b */
    public final C15814N8 f46236b;

    /* renamed from: c */
    public C15742K8 f46237c;

    public C15693I8(C15814N8 c15814n8, int i11) {
        this.f46235a = i11;
        this.f46236b = c15814n8;
    }

    /* renamed from: a */
    public final void m53882a() {
        C15742K8 c15742k8;
        C15814N8 c15814n8 = this.f46236b;
        c15814n8.getClass();
        try {
            byte[] bArr = c15814n8.f46580c.get("event_hashes");
            if (bArr == null || bArr.length == 0) {
                C15766L8 c15766l8 = c15814n8.f46578a;
                c15814n8.f46579b.getClass();
                C16527q9 c16527q9 = new C16527q9();
                c15766l8.getClass();
                c15742k8 = new C15742K8(c16527q9.f48386a, c16527q9.f48387b, c16527q9.f48388c, CollectionUtils.hashSetFromIntArray(c16527q9.f48389d));
            } else {
                C15766L8 c15766l82 = c15814n8.f46578a;
                C16527q9 state = c15814n8.f46579b.toState(bArr);
                c15766l82.getClass();
                c15742k8 = new C15742K8(state.f48386a, state.f48387b, state.f48388c, CollectionUtils.hashSetFromIntArray(state.f48389d));
            }
        } catch (Throwable unused) {
            C15766L8 c15766l83 = c15814n8.f46578a;
            c15814n8.f46579b.getClass();
            C16527q9 c16527q92 = new C16527q9();
            c15766l83.getClass();
            c15742k8 = new C15742K8(c16527q92.f48386a, c16527q92.f48387b, c16527q92.f48388c, CollectionUtils.hashSetFromIntArray(c16527q92.f48389d));
        }
        this.f46237c = c15742k8;
        int i11 = c15742k8.f46388c;
        int i12 = this.f46235a;
        if (i11 != i12) {
            c15742k8.f46388c = i12;
            c15742k8.f46389d = 0;
            C15814N8 c15814n82 = this.f46236b;
            IBinaryDataHelper iBinaryDataHelper = c15814n82.f46580c;
            C15790M8 c15790m8 = c15814n82.f46579b;
            c15814n82.f46578a.getClass();
            C16527q9 c16527q9M53985a = C15766L8.m53985a(c15742k8);
            c15790m8.getClass();
            iBinaryDataHelper.insert("event_hashes", MessageNano.toByteArray(c16527q9M53985a));
        }
    }
}
