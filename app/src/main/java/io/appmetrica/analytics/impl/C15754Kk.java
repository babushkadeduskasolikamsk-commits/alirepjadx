package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ListConverter;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Kk */
/* loaded from: classes6.dex */
public final class C15754Kk implements ListConverter {

    /* renamed from: a */
    public final C15778Lk f46408a = new C15778Lk();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16199d6[] fromModel(@NonNull List<C15802Mk> list) {
        C16199d6[] c16199d6Arr = new C16199d6[list.size()];
        Iterator<C15802Mk> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            c16199d6Arr[i11] = this.f46408a.fromModel(it.next());
            i11++;
        }
        return c16199d6Arr;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    /* renamed from: a */
    public final List<C15802Mk> m53955a(C16199d6[] c16199d6Arr) {
        throw new UnsupportedOperationException();
    }
}
