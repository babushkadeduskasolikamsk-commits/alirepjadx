package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.bb */
/* loaded from: classes6.dex */
public final class C16154bb implements Converter {

    /* renamed from: a */
    public final C16680wc f47388a;

    public C16154bb() {
        this(new C16680wc(new C15900Qm()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final byte[] fromModel(@NonNull C15876Pm c15876Pm) {
        return MessageNano.toByteArray((MessageNano) this.f47388a.f48822a.fromModel(c15876Pm));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16154bb(C16680wc c16680wc) {
        this.f47388a = c16680wc;
    }

    @NonNull
    /* renamed from: a */
    public final C15876Pm m54626a(@NonNull byte[] bArr) {
        throw new UnsupportedOperationException();
    }
}
