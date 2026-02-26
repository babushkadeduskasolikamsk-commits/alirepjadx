package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.I3 */
/* loaded from: classes6.dex */
public final class C15688I3 implements InterfaceC16100Z7 {

    /* renamed from: a */
    public final C15713J3 f46230a;

    public C15688I3() {
        this(new C15713J3());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C16135ai> fromModel(@NonNull C15663H3 c15663h3) {
        C16576s8 c16576s8 = new C16576s8();
        c16576s8.f48542e = new C16151b8();
        C16135ai c16135aiFromModel = this.f46230a.fromModel(c15663h3.f46186b);
        c16576s8.f48542e.f47383a = (C16176c8) c16135aiFromModel.f47327a;
        c16576s8.f48538a = c15663h3.f46185a;
        return Collections.singletonList(new C16135ai(c16576s8, new C15488A3(C15488A3.m53622b(c16135aiFromModel))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C15688I3(C15713J3 c15713j3) {
        this.f46230a = c15713j3;
    }

    @NonNull
    /* renamed from: a */
    public final C15663H3 m53876a(@NonNull List<C16135ai> list) {
        throw new UnsupportedOperationException();
    }
}
