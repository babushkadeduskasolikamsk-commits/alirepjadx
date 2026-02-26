package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.w6 */
/* loaded from: classes6.dex */
public final class C16674w6 implements ProtobufConverter {

    /* renamed from: a */
    public final C16209dg f48809a;

    public C16674w6() {
        this(new C16209dg());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16149b6 fromModel(@NonNull C16649v6 c16649v6) {
        C16149b6 c16149b6FromModel = this.f48809a.fromModel(c16649v6.f48756a);
        c16149b6FromModel.f47375g = 1;
        C16123a6 c16123a6 = new C16123a6();
        c16149b6FromModel.f47376h = c16123a6;
        c16123a6.f47284a = c16649v6.f48757b;
        return c16149b6FromModel;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16674w6(C16209dg c16209dg) {
        this.f48809a = c16209dg;
    }

    @NonNull
    /* renamed from: a */
    public final C16649v6 m55539a(@NonNull C16149b6 c16149b6) {
        throw new UnsupportedOperationException();
    }
}
