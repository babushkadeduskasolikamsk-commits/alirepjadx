package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.zg */
/* loaded from: classes6.dex */
public final class C16759zg extends AbstractC16534qg {

    /* renamed from: b */
    public final C15693I8 f48929b;

    public C16759zg(@NonNull C16348j5 c16348j5) {
        this(c16348j5, c16348j5.m54996i());
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        EnumC16030W9 enumC16030W9;
        if (!TextUtils.isEmpty(c15954t5.getName())) {
            C15693I8 c15693i8 = this.f48929b;
            String name = c15954t5.getName();
            if (c15693i8.f46237c == null) {
                c15693i8.m53882a();
            }
            int iHashCode = name.hashCode();
            if (c15693i8.f46237c.f46387b.contains(Integer.valueOf(iHashCode))) {
                enumC16030W9 = EnumC16030W9.NON_FIRST_OCCURENCE;
            } else {
                C15742K8 c15742k8 = c15693i8.f46237c;
                EnumC16030W9 enumC16030W92 = c15742k8.f46386a ? EnumC16030W9.FIRST_OCCURRENCE : EnumC16030W9.UNKNOWN;
                if (c15742k8.f46389d < 1000) {
                    c15742k8.f46387b.add(Integer.valueOf(iHashCode));
                    c15742k8.f46389d++;
                } else {
                    c15742k8.f46386a = false;
                }
                C15814N8 c15814n8 = c15693i8.f46236b;
                C15742K8 c15742k82 = c15693i8.f46237c;
                IBinaryDataHelper iBinaryDataHelper = c15814n8.f46580c;
                C15790M8 c15790m8 = c15814n8.f46579b;
                c15814n8.f46578a.getClass();
                C16527q9 c16527q9M53985a = C15766L8.m53985a(c15742k82);
                c15790m8.getClass();
                iBinaryDataHelper.insert("event_hashes", MessageNano.toByteArray(c16527q9M53985a));
                enumC16030W9 = enumC16030W92;
            }
            c15954t5.f46877k = enumC16030W9;
        }
        return false;
    }

    public C16759zg(C16348j5 c16348j5, C15693I8 c15693i8) {
        super(c16348j5);
        this.f48929b = c15693i8;
    }
}
