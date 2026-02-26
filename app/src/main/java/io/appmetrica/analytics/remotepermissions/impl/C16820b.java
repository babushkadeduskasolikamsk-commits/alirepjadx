package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.remotepermissions.impl.b */
/* loaded from: classes6.dex */
public final class C16820b implements Converter {

    /* renamed from: a */
    public final C16821c f49166a = new C16821c();

    @NotNull
    /* renamed from: a */
    public final byte[] m55685a(@NotNull C16819a c16819a) {
        return MessageNano.toByteArray(this.f49166a.fromModel(c16819a));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.f49166a.fromModel((C16819a) obj));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16819a toModel(@NotNull byte[] bArr) {
        return this.f49166a.toModel((C16824f) MessageNano.mergeFrom(new C16824f(), bArr));
    }
}
