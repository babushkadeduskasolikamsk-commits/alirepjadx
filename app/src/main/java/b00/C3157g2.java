package b00;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import i10.C15270j;

/* renamed from: b00.g2 */
/* loaded from: classes.dex */
public final class C3157g2 extends AbstractC3196q1 {

    /* renamed from: b */
    public final AbstractC3210u f11438b;

    /* renamed from: c */
    public final C15270j f11439c;

    /* renamed from: d */
    public final InterfaceC3202s f11440d;

    public C3157g2(int i11, AbstractC3210u abstractC3210u, C15270j c15270j, InterfaceC3202s interfaceC3202s) {
        super(i11);
        this.f11439c = c15270j;
        this.f11438b = abstractC3210u;
        this.f11440d = interfaceC3202s;
        if (i11 == 2 && abstractC3210u.m14835c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: a */
    public final void mo14660a(Status status) {
        this.f11439c.m53170d(this.f11440d.mo14583a(status));
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: b */
    public final void mo14661b(Exception exc) {
        this.f11439c.m53170d(exc);
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: c */
    public final void mo14668c(C3222x c3222x, boolean z11) {
        c3222x.m14878b(this.f11439c, z11);
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: d */
    public final void mo14662d(C3144d1 c3144d1) throws DeadObjectException {
        try {
            this.f11438b.mo14585b(c3144d1.m14653t(), this.f11439c);
        } catch (DeadObjectException e11) {
            throw e11;
        } catch (RemoteException e12) {
            mo14660a(AbstractC3165i2.m14731e(e12));
        } catch (RuntimeException e13) {
            this.f11439c.m53170d(e13);
        }
    }

    @Override // b00.AbstractC3196q1
    /* renamed from: f */
    public final Feature[] mo14703f(C3144d1 c3144d1) {
        return this.f11438b.m14836d();
    }

    @Override // b00.AbstractC3196q1
    /* renamed from: g */
    public final boolean mo14704g(C3144d1 c3144d1) {
        return this.f11438b.m14835c();
    }
}
