package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* renamed from: io.appmetrica.analytics.impl.dd */
/* loaded from: classes6.dex */
public abstract class AbstractC16206dd implements InterfaceC16216dn, InterfaceC16520q2 {

    /* renamed from: a */
    public final String f47532a;

    /* renamed from: b */
    public final int f47533b;

    /* renamed from: c */
    public final InterfaceC16566rn f47534c;

    /* renamed from: d */
    public final AbstractC16120a3 f47535d;

    /* renamed from: e */
    public C16408lf f47536e = AbstractC15793Mb.m54011a();

    public AbstractC16206dd(int i11, String str, InterfaceC16566rn interfaceC16566rn, AbstractC16120a3 abstractC16120a3) {
        this.f47533b = i11;
        this.f47532a = str;
        this.f47534c = interfaceC16566rn;
        this.f47535d = abstractC16120a3;
    }

    @NonNull
    /* renamed from: a */
    public final C16241en m54708a() {
        C16241en c16241en = new C16241en();
        c16241en.f47626b = this.f47533b;
        c16241en.f47625a = this.f47532a.getBytes();
        c16241en.f47628d = new C16291gn();
        c16241en.f47627c = new C16266fn();
        return c16241en;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16216dn
    /* renamed from: a */
    public abstract /* synthetic */ void mo53939a(@NonNull C16191cn c16191cn);

    @NonNull
    /* renamed from: b */
    public final AbstractC16120a3 m54710b() {
        return this.f47535d;
    }

    @NonNull
    /* renamed from: c */
    public final String m54711c() {
        return this.f47532a;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: d */
    public final InterfaceC16566rn m54712d() {
        return this.f47534c;
    }

    /* renamed from: e */
    public final int m54713e() {
        return this.f47533b;
    }

    /* renamed from: f */
    public final boolean m54714f() {
        C16516pn c16516pnMo53754a = this.f47534c.mo53754a(this.f47532a);
        if (c16516pnMo53754a.f48365a) {
            return true;
        }
        if (!this.f47536e.f46585b) {
            return false;
        }
        this.f47536e.m54080a(5, "Attribute " + this.f47532a + " of type " + ((String) AbstractC15828Nm.f46609a.get(this.f47533b)) + " is skipped because " + c16516pnMo53754a.f48366b);
        return false;
    }

    /* renamed from: a */
    public final void m54709a(@NonNull C16408lf c16408lf) {
        this.f47536e = c16408lf;
    }
}
