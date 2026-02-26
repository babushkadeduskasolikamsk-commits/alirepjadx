package b00;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.support.v4.media.AbstractC0272a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC8917a;
import d00.AbstractC13910m;
import java.util.Iterator;
import java.util.Set;

/* renamed from: b00.c0 */
/* loaded from: classes.dex */
public final class C3139c0 implements InterfaceC3207t0 {

    /* renamed from: a */
    public final C3219w0 f11379a;

    /* renamed from: b */
    public boolean f11380b = false;

    public C3139c0(C3219w0 c3219w0) {
        this.f11379a = c3219w0;
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: a */
    public final boolean mo14611a() {
        if (this.f11380b) {
            return false;
        }
        C3219w0 c3219w0 = this.f11379a;
        Set set = c3219w0.f11605s.f11556w;
        if (set == null || set.isEmpty()) {
            c3219w0.m14871j(null);
            return true;
        }
        this.f11380b = true;
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return false;
        }
        AbstractC0272a.m854a(it.next());
        throw null;
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: b */
    public final void mo14612b() {
        if (this.f11380b) {
            this.f11380b = false;
            this.f11379a.m14872k(new C3134b0(this, this));
        }
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: c */
    public final AbstractC8917a mo14613c(AbstractC8917a abstractC8917a) {
        try {
            C3219w0 c3219w0 = this.f11379a;
            C3203s0 c3203s0 = c3219w0.f11605s;
            c3203s0.f11557x.m14620a(abstractC8917a);
            C8907a.f fVar = (C8907a.f) c3203s0.f11548o.get(abstractC8917a.m34084r());
            AbstractC13910m.m49336m(fVar, "Appropriate Api was not requested.");
            if (fVar.m34023b() || !c3219w0.f11598l.containsKey(abstractC8917a.m34084r())) {
                abstractC8917a.m34086t(fVar);
                return abstractC8917a;
            }
            abstractC8917a.m34088v(new Status(17));
            return abstractC8917a;
        } catch (DeadObjectException unused) {
            this.f11379a.m14872k(new C3129a0(this, this));
            return abstractC8917a;
        }
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: f */
    public final void mo14616f(int i11) {
        C3219w0 c3219w0 = this.f11379a;
        c3219w0.m14871j(null);
        c3219w0.f11606t.mo14754c(i11, this.f11380b);
    }

    /* renamed from: h */
    public final /* synthetic */ C3219w0 m14618h() {
        return this.f11379a;
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: e */
    public final void mo14615e() {
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: d */
    public final void mo14614d(Bundle bundle) {
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: g */
    public final void mo14617g(ConnectionResult connectionResult, C8907a c8907a, boolean z11) {
    }
}
