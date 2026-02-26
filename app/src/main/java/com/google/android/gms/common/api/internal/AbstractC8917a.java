package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import b00.InterfaceC3142d;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.InterfaceC8914h;
import com.google.android.gms.common.api.Status;
import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.common.api.internal.a */
/* loaded from: classes5.dex */
public abstract class AbstractC8917a extends BasePendingResult implements InterfaceC3142d {

    /* renamed from: n */
    public final C8907a.c f28197n;

    /* renamed from: o */
    public final C8907a f28198o;

    public AbstractC8917a(C8907a c8907a, AbstractC8910d abstractC8910d) {
        super((AbstractC8910d) AbstractC13910m.m49336m(abstractC8910d, "GoogleApiClient must not be null"));
        AbstractC13910m.m49336m(c8907a, "Api must not be null");
        this.f28197n = c8907a.m34017c();
        this.f28198o = c8907a;
    }

    /* renamed from: p */
    public abstract void mo34082p(C8907a.b bVar);

    /* renamed from: q */
    public final C8907a m34083q() {
        return this.f28198o;
    }

    /* renamed from: r */
    public final C8907a.c m34084r() {
        return this.f28197n;
    }

    /* renamed from: s */
    public void m34085s(InterfaceC8914h interfaceC8914h) {
    }

    /* renamed from: t */
    public final void m34086t(C8907a.b bVar) throws DeadObjectException {
        try {
            mo34082p(bVar);
        } catch (DeadObjectException e11) {
            m34087u(e11);
            throw e11;
        } catch (RemoteException e12) {
            m34087u(e12);
        }
    }

    /* renamed from: u */
    public final void m34087u(RemoteException remoteException) {
        m34088v(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    /* renamed from: v */
    public final void m34088v(Status status) {
        AbstractC13910m.m49325b(!status.m34007Q0(), "Failed result must not be success");
        InterfaceC8914h interfaceC8914hMo14833e = mo14833e(status);
        m34076i(interfaceC8914hMo14833e);
        m34085s(interfaceC8914hMo14833e);
    }
}
