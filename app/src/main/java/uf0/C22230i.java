package uf0;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import gh0.C14855c;
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil;
import jf0.C17499b;

/* renamed from: uf0.i */
/* loaded from: classes6.dex */
public final class C22230i implements InterfaceC13997c {

    /* renamed from: a */
    public final C14855c f65926a;

    /* renamed from: b */
    public final C22229h f65927b;

    public C22230i(C14855c c14855c, C22229h c22229h) {
        this.f65926a = c14855c;
        this.f65927b = c22229h;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        C14855c c14855c = this.f65926a;
        PhoneNumberUtil phoneNumberUtil = (PhoneNumberUtil) this.f65927b.get();
        c14855c.getClass();
        return (C17499b) AbstractC13999e.m49569e(new C17499b(phoneNumberUtil));
    }
}
