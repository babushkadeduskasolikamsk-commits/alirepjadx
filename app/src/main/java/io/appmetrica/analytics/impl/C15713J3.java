package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* renamed from: io.appmetrica.analytics.impl.J3 */
/* loaded from: classes6.dex */
public final class C15713J3 implements Converter {

    /* renamed from: a */
    public final C16107Ze f46306a;

    /* renamed from: b */
    public final C16675w7 f46307b;

    /* renamed from: c */
    public final C15939Se f46308c;

    /* renamed from: d */
    public final C15575Df f46309d;

    public C15713J3() {
        this(new C16107Ze(), new C16675w7(), new C15939Se(), new C15575Df());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16135ai fromModel(@NonNull C15737K3 c15737k3) {
        C16135ai c16135aiM53739a;
        C16176c8 c16176c8 = new C16176c8();
        C16135ai c16135aiM54531a = this.f46306a.fromModel(c15737k3.f46376a);
        c16176c8.f47420a = (C16401l8) c16135aiM54531a.f47327a;
        c16176c8.f47422c = this.f46307b.fromModel(c15737k3.f46377b);
        C16135ai c16135aiM54234a = this.f46308c.fromModel(c15737k3.f46378c);
        c16176c8.f47423d = (C16376k8) c16135aiM54234a.f47327a;
        C16036Wf c16036Wf = c15737k3.f46379d;
        if (c16036Wf != null) {
            c16135aiM53739a = this.f46309d.fromModel(c16036Wf);
            c16176c8.f47421b = (C16451n8) c16135aiM53739a.f47327a;
        } else {
            c16135aiM53739a = null;
        }
        return new C16135ai(c16176c8, new C15488A3(C15488A3.m53622b(c16135aiM54531a, c16135aiM54234a, c16135aiM53739a)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C15713J3(C16107Ze c16107Ze, C16675w7 c16675w7, C15939Se c15939Se, C15575Df c15575Df) {
        this.f46306a = c16107Ze;
        this.f46307b = c16675w7;
        this.f46308c = c15939Se;
        this.f46309d = c15575Df;
    }

    @NonNull
    /* renamed from: a */
    public final C15737K3 m53916a(@NonNull C16135ai c16135ai) {
        throw new UnsupportedOperationException();
    }
}
