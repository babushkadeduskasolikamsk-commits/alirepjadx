package b00;

import android.os.DeadObjectException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC8917a;
import d00.AbstractC13910m;

/* renamed from: b00.e2 */
/* loaded from: classes5.dex */
public final class C3149e2 extends AbstractC3165i2 {

    /* renamed from: b */
    public final AbstractC8917a f11405b;

    public C3149e2(int i11, AbstractC8917a abstractC8917a) {
        super(i11);
        this.f11405b = (AbstractC8917a) AbstractC13910m.m49336m(abstractC8917a, "Null methods are not runnable.");
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: a */
    public final void mo14660a(Status status) {
        try {
            this.f11405b.m34088v(status);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: b */
    public final void mo14661b(Exception exc) {
        String simpleName = exc.getClass().getSimpleName();
        String localizedMessage = exc.getLocalizedMessage();
        StringBuilder sb2 = new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length());
        sb2.append(simpleName);
        sb2.append(": ");
        sb2.append(localizedMessage);
        try {
            this.f11405b.m34088v(new Status(10, sb2.toString()));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: c */
    public final void mo14668c(C3222x c3222x, boolean z11) {
        c3222x.m14877a(this.f11405b, z11);
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: d */
    public final void mo14662d(C3144d1 c3144d1) throws DeadObjectException {
        try {
            this.f11405b.m34086t(c3144d1.m14653t());
        } catch (RuntimeException e11) {
            mo14661b(e11);
        }
    }
}
