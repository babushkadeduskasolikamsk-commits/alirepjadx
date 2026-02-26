package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.F3 */
/* loaded from: classes6.dex */
public final class C15613F3 implements ProtobufConverter {
    @NonNull
    /* renamed from: a */
    public final C15506Al m53793a(@NonNull C15563D3 c15563d3) {
        C15506Al c15506Al = new C15506Al();
        c15506Al.f45896a = c15563d3.f45984a;
        return c15506Al;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object fromModel(@NonNull Object obj) {
        C15506Al c15506Al = new C15506Al();
        c15506Al.f45896a = ((C15563D3) obj).f45984a;
        return c15506Al;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        return new C15563D3(((C15506Al) obj).f45896a);
    }

    @NonNull
    /* renamed from: a */
    public final C15563D3 m53794a(@NonNull C15506Al c15506Al) {
        return new C15563D3(c15506Al.f45896a);
    }
}
