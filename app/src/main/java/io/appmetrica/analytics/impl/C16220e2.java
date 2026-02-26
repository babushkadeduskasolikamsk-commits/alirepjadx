package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.e2 */
/* loaded from: classes6.dex */
public final class C16220e2 extends AbstractC15975U2 {
    @Override // io.appmetrica.analytics.impl.AbstractC15975U2
    @NonNull
    /* renamed from: a */
    public final MessageNano defaultValue() {
        return new C16195d2();
    }

    @NonNull
    /* renamed from: b */
    public final C16195d2 m54726b() {
        return new C16195d2();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15975U2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    public final Object defaultValue() {
        return new C16195d2();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16195d2 toState(@NonNull byte[] bArr) throws IOException {
        return (C16195d2) MessageNano.mergeFrom(new C16195d2(), bArr);
    }
}
