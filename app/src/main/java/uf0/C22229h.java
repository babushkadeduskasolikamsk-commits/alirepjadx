package uf0;

import android.content.Context;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import gh0.C14855c;
import gh0.C14865m;
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil;

/* renamed from: uf0.h */
/* loaded from: classes6.dex */
public final class C22229h implements InterfaceC13997c {

    /* renamed from: a */
    public final C14855c f65924a;

    /* renamed from: b */
    public final C14865m f65925b;

    public C22229h(C14855c c14855c, C14865m c14865m) {
        this.f65924a = c14855c;
        this.f65925b = c14865m;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        C14855c c14855c = this.f65924a;
        Context context = (Context) this.f65925b.get();
        c14855c.getClass();
        return (PhoneNumberUtil) AbstractC13999e.m49569e(PhoneNumberUtil.m55725f(context));
    }
}
