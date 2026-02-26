package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.ja */
/* loaded from: classes6.dex */
public class C16353ja extends AbstractC15927S2 {

    /* renamed from: b */
    public final InterfaceC16428ma f47991b;

    public C16353ja(int i11) {
        this(i11, null);
    }

    /* renamed from: b */
    public int mo54292b(@Nullable Object obj) {
        return 0;
    }

    public C16353ja(int i11, @Nullable InterfaceC16428ma interfaceC16428ma) {
        super(i11);
        this.f47991b = interfaceC16428ma;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15927S2, io.appmetrica.analytics.impl.InterfaceC16428ma
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15780Lm mo54208a(@Nullable List<Object> list) {
        int iMo54292b;
        int i11 = 0;
        if (list == null || (list.size() <= this.f46792a && this.f47991b == null)) {
            iMo54292b = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            iMo54292b = 0;
            int i12 = 0;
            for (Object obj : list) {
                if (i12 < this.f46792a) {
                    InterfaceC16428ma interfaceC16428ma = this.f47991b;
                    if (interfaceC16428ma != null) {
                        C15780Lm c15780LmMo54208a = interfaceC16428ma.mo54208a(obj);
                        Object obj2 = c15780LmMo54208a.f46474a;
                        iMo54292b += c15780LmMo54208a.f46475b.getBytesTruncated();
                        obj = obj2;
                    }
                    arrayList.add(obj);
                } else {
                    i11++;
                    iMo54292b += mo54292b(obj);
                }
                i12++;
            }
            list = arrayList;
        }
        return new C15780Lm(list, new C15589E4(i11, iMo54292b));
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: b */
    public final InterfaceC16428ma m55020b() {
        return this.f47991b;
    }
}
