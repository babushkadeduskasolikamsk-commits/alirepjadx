package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.n9 */
/* loaded from: classes6.dex */
public final class C16452n9 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16402l9 fromModel(@NonNull C16427m9 c16427m9) {
        C16402l9 c16402l9 = new C16402l9();
        String str = c16427m9.f48153a;
        if (str != null) {
            c16402l9.f48093a = str.getBytes();
        }
        return c16402l9;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16427m9 toModel(@NonNull C16402l9 c16402l9) {
        return new C16427m9(new String(c16402l9.f48093a));
    }
}
