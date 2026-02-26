package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.X */
/* loaded from: classes6.dex */
public final class C16044X implements ProtobufConverter {

    /* renamed from: a */
    public final C16740ym f47052a;

    public C16044X(@NonNull C16740ym c16740ym) {
        this.f47052a = c16740ym;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16002V5 fromModel(@NonNull C16020W c16020w) {
        C16002V5 c16002v5 = new C16002V5();
        C16715xm c16715xm = c16020w.f46990a;
        if (c16715xm != null) {
            c16002v5.f46958a = this.f47052a.fromModel(c16715xm);
        }
        c16002v5.f46959b = new C16224e6[c16020w.f46991b.size()];
        Iterator it = c16020w.f46991b.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            c16002v5.f46959b[i11] = this.f47052a.fromModel((C16715xm) it.next());
            i11++;
        }
        String str = c16020w.f46992c;
        if (str != null) {
            c16002v5.f46960c = str;
        }
        return c16002v5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    /* renamed from: a */
    public final C16020W m54408a(@NonNull C16002V5 c16002v5) {
        throw new UnsupportedOperationException();
    }
}
