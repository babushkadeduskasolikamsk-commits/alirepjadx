package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.mk */
/* loaded from: classes6.dex */
public final class C16438mk implements InterfaceC16100Z7 {

    /* renamed from: a */
    public final C16107Ze f48165a;

    /* renamed from: b */
    public final C15575Df f48166b;

    public C16438mk() {
        this(new C16107Ze(), new C15575Df());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C16135ai> fromModel(@NonNull C16413lk c16413lk) {
        C16135ai c16135aiFromModel;
        C16576s8 c16576s8 = new C16576s8();
        c16576s8.f48538a = 3;
        c16576s8.f48541d = new C16526q8();
        C16135ai c16135aiFromModel2 = this.f48165a.fromModel(c16413lk.f48110a);
        c16576s8.f48541d.f48383a = (C16401l8) c16135aiFromModel2.f47327a;
        C16036Wf c16036Wf = c16413lk.f48111b;
        if (c16036Wf != null) {
            c16135aiFromModel = this.f48166b.fromModel(c16036Wf);
            c16576s8.f48541d.f48384b = (C16451n8) c16135aiFromModel.f47327a;
        } else {
            c16135aiFromModel = null;
        }
        return Collections.singletonList(new C16135ai(c16576s8, new C15488A3(C15488A3.m53622b(c16135aiFromModel2, c16135aiFromModel))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16438mk(C16107Ze c16107Ze, C15575Df c15575Df) {
        this.f48165a = c16107Ze;
        this.f48166b = c15575Df;
    }

    @NonNull
    /* renamed from: a */
    public final C16413lk m55110a(@NonNull List<C16135ai> list) {
        throw new UnsupportedOperationException();
    }
}
