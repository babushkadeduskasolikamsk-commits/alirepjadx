package uf0;

import java.util.HashMap;
import java.util.Locale;
import rg0.InterfaceC20816a;

/* renamed from: uf0.n */
/* loaded from: classes6.dex */
public abstract class AbstractC22235n {

    /* renamed from: a */
    public final InterfaceC20816a f65940a;

    public AbstractC22235n(InterfaceC20816a interfaceC20816a) {
        this.f65940a = interfaceC20816a;
    }

    /* renamed from: a */
    public abstract HashMap mo70870a();

    /* renamed from: b */
    public final void m70871b(String str, Boolean bool) {
        if (bool == null) {
            return;
        }
        this.f65940a.mo50318b(str, bool.booleanValue() ? 1 : 0);
        mo70872c(str, bool.booleanValue());
    }

    /* renamed from: c */
    public abstract void mo70872c(String str, boolean z11);

    /* renamed from: d */
    public final boolean m70873d(String str) {
        Boolean bool = (Boolean) mo70870a().get(str);
        if (bool != null) {
            Integer numMo50319c = this.f65940a.mo50319c(str, null);
            return numMo50319c == null ? bool.booleanValue() : numMo50319c.intValue() == 1;
        }
        Locale locale = Locale.US;
        throw new IllegalArgumentException("Feature " + str + " is not defined");
    }
}
