package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.L3 */
/* loaded from: classes6.dex */
public final class C15761L3 implements Converter {

    /* renamed from: a */
    public final C16378ka f46424a;

    public C15761L3() {
        this(new C16378ka(20, 100));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16135ai fromModel(@NonNull List<String> list) {
        C15780Lm c15780LmMo54208a = this.f46424a.mo54208a((List<Object>) list);
        C16201d8 c16201d8 = new C16201d8();
        c16201d8.f47520a = StringUtils.getUTF8Bytes((List<String>) c15780LmMo54208a.f46474a);
        return new C16135ai(c16201d8, c15780LmMo54208a.f46475b);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C15761L3(@NonNull C16378ka c16378ka) {
        this.f46424a = c16378ka;
    }

    @NonNull
    /* renamed from: a */
    public final List<String> m53963a(@NonNull C16135ai c16135ai) {
        throw new UnsupportedOperationException();
    }
}
