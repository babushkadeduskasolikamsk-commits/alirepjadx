package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.Sl */
/* loaded from: classes6.dex */
public final class C15946Sl implements ProtobufConverter {
    @NonNull
    /* renamed from: a */
    public final C15681Hl m54238a(@NonNull C15922Rl c15922Rl) {
        C15681Hl c15681Hl = new C15681Hl();
        c15681Hl.f46223a = c15922Rl.f46788a;
        return c15681Hl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object fromModel(@NonNull Object obj) {
        C15681Hl c15681Hl = new C15681Hl();
        c15681Hl.f46223a = ((C15922Rl) obj).f46788a;
        return c15681Hl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        return new C15922Rl(((C15681Hl) obj).f46223a);
    }

    @NonNull
    /* renamed from: a */
    public final C15922Rl m54239a(@NonNull C15681Hl c15681Hl) {
        return new C15922Rl(c15681Hl.f46223a);
    }
}
