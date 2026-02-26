package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.MessageNano;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Y3 */
/* loaded from: classes6.dex */
public final class C16072Y3 extends AbstractC15975U2 {
    @Override // io.appmetrica.analytics.impl.AbstractC15975U2
    /* renamed from: a */
    public final MessageNano defaultValue() {
        return new C16048X3();
    }

    @NotNull
    /* renamed from: b */
    public final C16048X3 m54483b() {
        return new C16048X3();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15975U2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    public final Object defaultValue() {
        return new C16048X3();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16048X3 toState(@NotNull byte[] bArr) {
        return (C16048X3) MessageNano.mergeFrom(new C16048X3(), bArr);
    }
}
