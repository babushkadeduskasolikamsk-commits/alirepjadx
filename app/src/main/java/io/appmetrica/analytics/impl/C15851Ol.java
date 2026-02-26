package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Ol */
/* loaded from: classes6.dex */
public final class C15851Ol implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15656Gl fromModel(@NotNull C15827Nl c15827Nl) {
        C15656Gl c15656Gl = new C15656Gl();
        c15656Gl.f46161a = c15827Nl.f46608a;
        return c15656Gl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new C15827Nl(((C15656Gl) obj).f46161a);
    }

    @NotNull
    /* renamed from: a */
    public final C15827Nl m54133a(@NotNull C15656Gl c15656Gl) {
        return new C15827Nl(c15656Gl.f46161a);
    }
}
