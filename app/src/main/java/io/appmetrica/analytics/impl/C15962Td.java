package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.Td */
/* loaded from: classes6.dex */
public final class C15962Td implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15631Fl fromModel(@NonNull C15938Sd c15938Sd) {
        C15631Fl c15631Fl = new C15631Fl();
        c15631Fl.f46119a = c15938Sd.f46851a;
        c15631Fl.f46120b = c15938Sd.f46852b;
        return c15631Fl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        C15631Fl c15631Fl = (C15631Fl) obj;
        return new C15938Sd(c15631Fl.f46119a, c15631Fl.f46120b);
    }

    @NonNull
    /* renamed from: a */
    public final C15938Sd m54290a(@NonNull C15631Fl c15631Fl) {
        return new C15938Sd(c15631Fl.f46119a, c15631Fl.f46120b);
    }
}
