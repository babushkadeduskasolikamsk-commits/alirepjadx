package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.pf */
/* loaded from: classes6.dex */
public final class C16508pf implements InterfaceC16566rn {
    @Override // io.appmetrica.analytics.impl.InterfaceC16566rn
    /* renamed from: a */
    public final C16516pn mo53754a(Object obj) {
        Integer num = (Integer) obj;
        if (num == null || num.intValue() > 0) {
            return new C16516pn(this, true, "");
        }
        return new C16516pn(this, false, "Invalid quantity value " + num);
    }
}
