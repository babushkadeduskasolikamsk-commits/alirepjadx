package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.df */
/* loaded from: classes6.dex */
public final class C16208df implements Converter {

    /* renamed from: a */
    public final C16378ka f47537a;

    public C16208df() {
        this(new C16378ka(20, 100));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16135ai fromModel(@NonNull List<String> list) {
        C15780Lm c15780LmMo54208a = this.f47537a.mo54208a((List<Object>) list);
        List list2 = (List) c15780LmMo54208a.f46474a;
        C16426m8[] c16426m8Arr = new C16426m8[0];
        if (list2 != null) {
            c16426m8Arr = new C16426m8[list2.size()];
            for (int i11 = 0; i11 < list2.size(); i11++) {
                C16426m8 c16426m8 = new C16426m8();
                c16426m8Arr[i11] = c16426m8;
                c16426m8.f48152a = StringUtils.getUTF8Bytes((String) list2.get(i11));
            }
        }
        return new C16135ai(c16426m8Arr, c15780LmMo54208a.f46475b);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C16208df(@NonNull C16378ka c16378ka) {
        this.f47537a = c16378ka;
    }

    @NonNull
    /* renamed from: a */
    public final List<String> m54718a(@NonNull C16135ai c16135ai) {
        throw new UnsupportedOperationException();
    }
}
