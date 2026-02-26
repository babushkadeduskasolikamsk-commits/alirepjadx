package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.ok */
/* loaded from: classes6.dex */
public final class C16488ok implements InterfaceC16100Z7 {

    /* renamed from: a */
    public final C16661vi f48304a;

    public C16488ok() {
        this(new C16661vi());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C16135ai> fromModel(@NonNull C16463nk c16463nk) {
        C16576s8 c16576s8 = new C16576s8();
        c16576s8.f48538a = 1;
        c16576s8.f48539b = new C16551r8();
        C16135ai c16135aiFromModel = this.f48304a.fromModel(c16463nk.f48246a);
        c16576s8.f48539b.f48469a = (C16476o8) c16135aiFromModel.f47327a;
        return Collections.singletonList(new C16135ai(c16576s8, new C15488A3(C15488A3.m53622b(c16135aiFromModel))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16488ok(C16661vi c16661vi) {
        this.f48304a = c16661vi;
    }

    @NonNull
    /* renamed from: a */
    public final C16463nk m55210a(@NonNull List<C16135ai> list) {
        throw new UnsupportedOperationException();
    }
}
