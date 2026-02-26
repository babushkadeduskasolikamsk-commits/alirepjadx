package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.M8 */
/* loaded from: classes6.dex */
public final class C15790M8 extends AbstractC15975U2 {
    @Override // io.appmetrica.analytics.impl.AbstractC15975U2
    @NonNull
    /* renamed from: a */
    public final MessageNano defaultValue() {
        return new C16527q9();
    }

    @NonNull
    /* renamed from: b */
    public final C16527q9 m54010b() {
        return new C16527q9();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15975U2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    public final Object defaultValue() {
        return new C16527q9();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16527q9 toState(@NonNull byte[] bArr) throws IOException {
        return (C16527q9) MessageNano.mergeFrom(new C16527q9(), bArr);
    }
}
