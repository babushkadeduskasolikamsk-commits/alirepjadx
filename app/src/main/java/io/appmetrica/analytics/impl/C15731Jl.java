package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Jl */
/* loaded from: classes6.dex */
public final class C15731Jl extends AbstractC15975U2 {
    @Override // io.appmetrica.analytics.impl.AbstractC15975U2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C15706Il defaultValue() {
        C15706Il c15706Il = new C15706Il();
        c15706Il.f46280i = new C15581Dl();
        return c15706Il;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15706Il toState(@NonNull byte[] bArr) throws IOException {
        return (C15706Il) MessageNano.mergeFrom(new C15706Il(), bArr);
    }
}
