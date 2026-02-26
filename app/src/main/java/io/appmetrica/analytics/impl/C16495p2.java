package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.HashSet;

/* renamed from: io.appmetrica.analytics.impl.p2 */
/* loaded from: classes6.dex */
public final class C16495p2 extends AbstractC16534qg {

    /* renamed from: b */
    public final C16741yn f48319b;

    /* renamed from: c */
    public final C16562rj f48320c;

    public C16495p2(@NonNull C16348j5 c16348j5) {
        this(c16348j5, c16348j5.m55008u(), C16562rj.m55356c());
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        C16348j5 c16348j5 = this.f48404a;
        if (!this.f48319b.m55604c() && !this.f48319b.m55605d()) {
            if (((C15798Mg) c16348j5.f47963l.m55468a()).f46523f) {
                this.f48320c.m55360b();
            }
            C15693I8 c15693i8 = this.f48404a.f47964m;
            if (c15693i8.f46237c == null) {
                c15693i8.m53882a();
            }
            C15742K8 c15742k8 = c15693i8.f46237c;
            c15742k8.getClass();
            c15742k8.f46387b = new HashSet();
            c15742k8.f46389d = 0;
            C15742K8 c15742k82 = c15693i8.f46237c;
            c15742k82.f46386a = true;
            C15814N8 c15814n8 = c15693i8.f46236b;
            IBinaryDataHelper iBinaryDataHelper = c15814n8.f46580c;
            C15790M8 c15790m8 = c15814n8.f46579b;
            c15814n8.f46578a.getClass();
            C16527q9 c16527q9M53985a = C15766L8.m53985a(c15742k82);
            c15790m8.getClass();
            iBinaryDataHelper.insert("event_hashes", MessageNano.toByteArray(c16527q9M53985a));
        }
        return false;
    }

    public C16495p2(C16348j5 c16348j5, C16741yn c16741yn, C16562rj c16562rj) {
        super(c16348j5);
        this.f48319b = c16741yn;
        this.f48320c = c16562rj;
    }
}
