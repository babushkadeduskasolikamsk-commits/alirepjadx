package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.MessageNano;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Sj */
/* loaded from: classes6.dex */
public final class C15944Sj extends AbstractC15975U2 {
    @Override // io.appmetrica.analytics.impl.AbstractC15975U2
    /* renamed from: a */
    public final MessageNano defaultValue() {
        return new C15897Qj();
    }

    @NotNull
    /* renamed from: b */
    public final C15897Qj m54237b() {
        return new C15897Qj();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15975U2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    public final Object defaultValue() {
        return new C15897Qj();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15897Qj toState(@NotNull byte[] bArr) {
        return (C15897Qj) MessageNano.mergeFrom(new C15897Qj(), bArr);
    }
}
