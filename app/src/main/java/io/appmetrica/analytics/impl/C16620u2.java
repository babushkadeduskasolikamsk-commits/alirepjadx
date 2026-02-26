package io.appmetrica.analytics.impl;

import android.util.Pair;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.impl.u2 */
/* loaded from: classes6.dex */
public final class C16620u2 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16739yl fromModel(@NonNull C16595t2 c16595t2) {
        C16689wl c16689wl;
        C16739yl c16739yl = new C16739yl();
        c16739yl.f48913a = new C16714xl[c16595t2.f48605a.size()];
        for (int i11 = 0; i11 < c16595t2.f48605a.size(); i11++) {
            C16714xl c16714xl = new C16714xl();
            Pair pair = (Pair) c16595t2.f48605a.get(i11);
            c16714xl.f48871a = (String) pair.first;
            if (pair.second != null) {
                c16714xl.f48872b = new C16689wl();
                C16570s2 c16570s2 = (C16570s2) pair.second;
                if (c16570s2 == null) {
                    c16689wl = null;
                } else {
                    C16689wl c16689wl2 = new C16689wl();
                    c16689wl2.f48833a = c16570s2.f48519a;
                    c16689wl = c16689wl2;
                }
                c16714xl.f48872b = c16689wl;
            }
            c16739yl.f48913a[i11] = c16714xl;
        }
        return c16739yl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16595t2 toModel(@NonNull C16739yl c16739yl) {
        ArrayList arrayList = new ArrayList();
        for (C16714xl c16714xl : c16739yl.f48913a) {
            String str = c16714xl.f48871a;
            C16689wl c16689wl = c16714xl.f48872b;
            arrayList.add(new Pair(str, c16689wl == null ? null : new C16570s2(c16689wl.f48833a)));
        }
        return new C16595t2(arrayList);
    }
}
