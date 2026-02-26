package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;
import io.appmetrica.analytics.Revenue;
import java.util.Arrays;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.ki */
/* loaded from: classes6.dex */
public final class C16386ki implements InterfaceC16566rn {

    /* renamed from: a */
    public final C16541qn f48057a = new C16541qn();

    @Override // io.appmetrica.analytics.impl.InterfaceC16566rn
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16516pn mo53754a(@Nullable Revenue revenue) {
        C16516pn c16516pn;
        C16541qn c16541qn = this.f48057a;
        C16508pf c16508pf = new C16508pf();
        Integer num = revenue.quantity;
        if (num == null || num.intValue() > 0) {
            c16516pn = new C16516pn(c16508pf, true, "");
        } else {
            c16516pn = new C16516pn(c16508pf, false, "Invalid quantity value " + num);
        }
        List<C16516pn> listAsList = Arrays.asList(c16516pn);
        c16541qn.getClass();
        return c16541qn.mo53754a(listAsList);
    }
}
