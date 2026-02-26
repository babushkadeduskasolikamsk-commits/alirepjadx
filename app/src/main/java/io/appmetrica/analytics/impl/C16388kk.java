package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.kk */
/* loaded from: classes6.dex */
public final class C16388kk implements InterfaceC16100Z7 {

    /* renamed from: a */
    public final C16661vi f48060a;

    /* renamed from: b */
    public final C16107Ze f48061b;

    public C16388kk() {
        this(new C16661vi(), new C16107Ze());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C16135ai> fromModel(@NonNull C16363jk c16363jk) {
        C16576s8 c16576s8 = new C16576s8();
        c16576s8.f48538a = 2;
        c16576s8.f48540c = new C16501p8();
        C16135ai c16135aiFromModel = this.f48060a.fromModel(c16363jk.f48019b);
        c16576s8.f48540c.f48346b = (C16476o8) c16135aiFromModel.f47327a;
        C16135ai c16135aiFromModel2 = this.f48061b.fromModel(c16363jk.f48018a);
        c16576s8.f48540c.f48345a = (C16401l8) c16135aiFromModel2.f47327a;
        return Collections.singletonList(new C16135ai(c16576s8, new C15488A3(C15488A3.m53622b(c16135aiFromModel, c16135aiFromModel2))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16388kk(C16661vi c16661vi, C16107Ze c16107Ze) {
        this.f48060a = c16661vi;
        this.f48061b = c16107Ze;
    }

    @NonNull
    /* renamed from: a */
    public final C16363jk m55048a(@NonNull List<C16135ai> list) {
        throw new UnsupportedOperationException();
    }
}
