package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.z9 */
/* loaded from: classes6.dex */
public final class C16752z9 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15556Cl fromModel(@Nullable C16727y9 c16727y9) {
        C15556Cl c15556Cl = new C15556Cl();
        if (c16727y9 != null) {
            c15556Cl.f45973a = c16727y9.f48894a;
        }
        return c15556Cl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new C16727y9(((C15556Cl) obj).f45973a);
    }

    @NotNull
    /* renamed from: a */
    public final C16727y9 m55614a(@NotNull C15556Cl c15556Cl) {
        return new C16727y9(c15556Cl.f45973a);
    }
}
