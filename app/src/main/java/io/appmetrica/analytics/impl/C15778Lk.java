package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* renamed from: io.appmetrica.analytics.impl.Lk */
/* loaded from: classes6.dex */
public final class C15778Lk implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16199d6 fromModel(@NonNull C15802Mk c15802Mk) {
        C16199d6 c16199d6 = new C16199d6();
        c16199d6.f47512a = (String) WrapUtils.getOrDefault(c15802Mk.f46552a, c16199d6.f47512a);
        c16199d6.f47513b = (String) WrapUtils.getOrDefault(c15802Mk.f46553b, c16199d6.f47513b);
        c16199d6.f47514c = ((Integer) WrapUtils.getOrDefault(c15802Mk.f46554c, Integer.valueOf(c16199d6.f47514c))).intValue();
        c16199d6.f47517f = ((Integer) WrapUtils.getOrDefault(c15802Mk.f46555d, Integer.valueOf(c16199d6.f47517f))).intValue();
        c16199d6.f47515d = (String) WrapUtils.getOrDefault(c15802Mk.f46556e, c16199d6.f47515d);
        c16199d6.f47516e = ((Boolean) WrapUtils.getOrDefault(c15802Mk.f46557f, Boolean.valueOf(c16199d6.f47516e))).booleanValue();
        return c16199d6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    /* renamed from: a */
    public final C15802Mk m53999a(@NonNull C16199d6 c16199d6) {
        throw new UnsupportedOperationException();
    }
}
