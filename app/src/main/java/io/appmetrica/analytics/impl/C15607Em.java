package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Em */
/* loaded from: classes6.dex */
public final class C15607Em implements ProtobufConverter {

    /* renamed from: a */
    public final C15754Kk f46074a;

    public C15607Em() {
        this(new C15754Kk());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16249f6 fromModel(@NonNull C15632Fm c15632Fm) {
        C16249f6 c16249f6 = new C16249f6();
        c16249f6.f47648a = (String) WrapUtils.getOrDefault(c15632Fm.f46121a, "");
        c16249f6.f47649b = (String) WrapUtils.getOrDefault(c15632Fm.f46122b, "");
        c16249f6.f47650c = this.f46074a.fromModel(c15632Fm.f46123c);
        C15632Fm c15632Fm2 = c15632Fm.f46124d;
        if (c15632Fm2 != null) {
            c16249f6.f47651d = fromModel(c15632Fm2);
        }
        List list = c15632Fm.f46125e;
        int i11 = 0;
        if (list == null) {
            c16249f6.f47652e = new C16249f6[0];
            return c16249f6;
        }
        c16249f6.f47652e = new C16249f6[list.size()];
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c16249f6.f47652e[i11] = fromModel((C15632Fm) it.next());
            i11++;
        }
        return c16249f6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C15607Em(C15754Kk c15754Kk) {
        this.f46074a = c15754Kk;
    }

    @NonNull
    /* renamed from: a */
    public final C15632Fm m53790a(@NonNull C16249f6 c16249f6) {
        throw new UnsupportedOperationException();
    }
}
