package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.b0 */
/* loaded from: classes6.dex */
public final class C16143b0 implements ProtobufConverter {

    /* renamed from: a */
    public final C16044X f47344a;

    /* renamed from: b */
    public final C16374k6 f47345b;

    public C16143b0() {
        this(new C16044X(new C16740ym()), new C16374k6());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16026W5 fromModel(@NonNull C16117a0 c16117a0) {
        C16026W5 c16026w5 = new C16026W5();
        c16026w5.f47001a = this.f47344a.fromModel(c16117a0.f47268a);
        String str = c16117a0.f47269b;
        if (str != null) {
            c16026w5.f47002b = str;
        }
        c16026w5.f47003c = this.f47345b.m53924a(c16117a0.f47270c);
        return c16026w5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16143b0(C16044X c16044x, C16374k6 c16374k6) {
        this.f47344a = c16044x;
        this.f47345b = c16374k6;
    }

    @NonNull
    /* renamed from: a */
    public final C16117a0 m54604a(@NonNull C16026W5 c16026w5) {
        throw new UnsupportedOperationException();
    }
}
