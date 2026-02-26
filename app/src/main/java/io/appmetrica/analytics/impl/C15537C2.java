package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.C2 */
/* loaded from: classes6.dex */
public final class C15537C2 extends AbstractC15975U2 {
    @Override // io.appmetrica.analytics.impl.AbstractC15975U2
    @NonNull
    /* renamed from: a */
    public final MessageNano defaultValue() {
        return new C15512B2();
    }

    @NonNull
    /* renamed from: b */
    public final C15512B2 m53699b() {
        return new C15512B2();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15975U2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    public final Object defaultValue() {
        return new C15512B2();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15512B2 toState(@NonNull byte[] bArr) throws IOException {
        return (C15512B2) MessageNano.mergeFrom(new C15512B2(), bArr);
    }
}
