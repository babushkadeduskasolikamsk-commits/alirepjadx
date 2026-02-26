package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.yg */
/* loaded from: classes6.dex */
public final class C16734yg extends AbstractC16534qg {

    /* renamed from: b */
    public final C16741yn f48900b;

    public C16734yg(@NonNull C16348j5 c16348j5) {
        this(c16348j5, c16348j5.m55008u());
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        C16348j5 c16348j5 = this.f48404a;
        if (this.f48900b.m55604c()) {
            return false;
        }
        if (!this.f48900b.m55605d()) {
            C16327i9 c16327i9 = c16348j5.f47966o;
            c16327i9.f47893c.m54452b(C15954T5.m54250a(c15954t5, EnumC15935Sa.EVENT_TYPE_FIRST_ACTIVATION));
        }
        C16741yn c16741yn = this.f48900b;
        synchronized (c16741yn) {
            C16766zn c16766zn = c16741yn.f48915a;
            c16766zn.m55624a(c16766zn.m55623a().put("first_event_done", true));
        }
        return false;
    }

    public C16734yg(C16348j5 c16348j5, C16741yn c16741yn) {
        super(c16348j5);
        this.f48900b = c16741yn;
    }
}
