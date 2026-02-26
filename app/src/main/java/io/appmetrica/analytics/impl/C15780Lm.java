package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Lm */
/* loaded from: classes6.dex */
public final class C15780Lm implements InterfaceC15513B3 {

    /* renamed from: a */
    @Nullable
    public final Object f46474a;

    /* renamed from: b */
    @NonNull
    public final InterfaceC15513B3 f46475b;

    public C15780Lm(@Nullable Object obj, @NonNull InterfaceC15513B3 interfaceC15513B3) {
        this.f46474a = obj;
        this.f46475b = interfaceC15513B3;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15513B3
    public final int getBytesTruncated() {
        return this.f46475b.getBytesTruncated();
    }

    @NonNull
    public final String toString() {
        return "TrimmingResult{value=" + this.f46474a + ", metaInfo=" + this.f46475b + '}';
    }
}
