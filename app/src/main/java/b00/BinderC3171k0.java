package b00;

import com.google.android.gms.signin.internal.zak;
import g10.AbstractBinderC14681c;
import java.lang.ref.WeakReference;

/* renamed from: b00.k0 */
/* loaded from: classes5.dex */
public final class BinderC3171k0 extends AbstractBinderC14681c {

    /* renamed from: a */
    public final WeakReference f11463a;

    public BinderC3171k0(C3183n0 c3183n0) {
        this.f11463a = new WeakReference(c3183n0);
    }

    @Override // g10.InterfaceC14683e
    /* renamed from: G */
    public final void mo14741G(zak zakVar) {
        C3183n0 c3183n0 = (C3183n0) this.f11463a.get();
        if (c3183n0 == null) {
            return;
        }
        c3183n0.m14771A().m14872k(new C3167j0(this, c3183n0, c3183n0, zakVar));
    }
}
