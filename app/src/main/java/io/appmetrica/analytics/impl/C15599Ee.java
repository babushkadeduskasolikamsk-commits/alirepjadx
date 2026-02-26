package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Ee */
/* loaded from: classes6.dex */
public final class C15599Ee extends AbstractC15975U2 {
    @Override // io.appmetrica.analytics.impl.AbstractC15975U2
    @NonNull
    /* renamed from: a */
    public final MessageNano defaultValue() {
        return new C15724Je();
    }

    @NonNull
    /* renamed from: b */
    public final C15724Je m53781b() {
        return new C15724Je();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15975U2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    public final Object defaultValue() {
        return new C15724Je();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15724Je toState(@NonNull byte[] bArr) throws IOException {
        return (C15724Je) MessageNano.mergeFrom(new C15724Je(), bArr);
    }
}
