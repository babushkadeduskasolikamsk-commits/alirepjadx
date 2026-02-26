package com.google.android.gms.internal.location;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.collection.C1390g0;
import b00.C3170k;
import b00.InterfaceC3146e;
import b00.InterfaceC3178m;
import c10.AbstractC3532c0;
import com.google.android.gms.common.Feature;
import com.google.android.gms.location.LocationRequest;
import d00.AbstractC13886e;
import d00.C13883d;
import i10.C15270j;

/* renamed from: com.google.android.gms.internal.location.z */
/* loaded from: classes5.dex */
public final class C9209z extends AbstractC13886e {

    /* renamed from: K */
    public final C1390g0 f28895K;

    /* renamed from: L */
    public final C1390g0 f28896L;

    /* renamed from: M */
    public final C1390g0 f28897M;

    public C9209z(Context context, Looper looper, C13883d c13883d, InterfaceC3146e interfaceC3146e, InterfaceC3178m interfaceC3178m) {
        super(context, looper, 23, c13883d, interfaceC3146e, interfaceC3178m);
        this.f28895K = new C1390g0();
        this.f28896L = new C1390g0();
        this.f28897M = new C1390g0();
    }

    @Override // d00.AbstractC13880c
    /* renamed from: I */
    public final String mo34340I() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: J */
    public final String mo34341J() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: Q */
    public final void mo34694Q(int i11) {
        super.mo34694Q(i11);
        synchronized (this.f28895K) {
            this.f28895K.clear();
        }
        synchronized (this.f28896L) {
            this.f28896L.clear();
        }
        synchronized (this.f28897M) {
            this.f28897M.clear();
        }
    }

    @Override // d00.AbstractC13880c
    /* renamed from: X */
    public final boolean mo34343X() {
        return true;
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: p */
    public final int mo34034p() {
        return 11717000;
    }

    /* renamed from: s0 */
    public final void m34695s0(C3170k.a aVar, boolean z11, C15270j c15270j) {
        synchronized (this.f28896L) {
            try {
                BinderC9208y binderC9208y = (BinderC9208y) this.f28896L.remove(aVar);
                if (binderC9208y == null) {
                    c15270j.m53169c(Boolean.FALSE);
                    return;
                }
                binderC9208y.m34693E2();
                if (!z11) {
                    c15270j.m53169c(Boolean.TRUE);
                } else if (m34696t0(AbstractC3532c0.f12217j)) {
                    ((InterfaceC9201u0) m49200H()).mo34689t2(zzdb.m34698i(null, binderC9208y, null, null), new BinderC9194r(this, Boolean.TRUE, c15270j));
                } else {
                    ((InterfaceC9201u0) m49200H()).mo34688h1(new zzdf(2, null, null, binderC9208y, null, new BinderC9196s(Boolean.TRUE, c15270j), null));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: t0 */
    public final boolean m34696t0(Feature feature) {
        Feature feature2;
        Feature[] featureArrM49235q = m49235q();
        if (featureArrM49235q == null) {
            return false;
        }
        int length = featureArrM49235q.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                feature2 = null;
                break;
            }
            feature2 = featureArrM49235q[i11];
            if (feature.getName().equals(feature2.getName())) {
                break;
            }
            i11++;
        }
        return feature2 != null && feature2.m33990i() >= feature.m33990i();
    }

    /* renamed from: u0 */
    public final void m34697u0(InterfaceC9200u interfaceC9200u, LocationRequest locationRequest, C15270j c15270j) {
        BinderC9208y binderC9208y;
        C3170k c3170kZza = interfaceC9200u.zza();
        C3170k.a aVarM14735b = c3170kZza.m14735b();
        aVarM14735b.getClass();
        boolean zM34696t0 = m34696t0(AbstractC3532c0.f12217j);
        synchronized (this.f28896L) {
            try {
                BinderC9208y binderC9208y2 = (BinderC9208y) this.f28896L.get(aVarM14735b);
                if (binderC9208y2 == null || zM34696t0) {
                    BinderC9208y binderC9208y3 = new BinderC9208y(interfaceC9200u);
                    this.f28896L.put(aVarM14735b, binderC9208y3);
                    binderC9208y = binderC9208y3;
                } else {
                    binderC9208y2.m34692D2(c3170kZza);
                    binderC9208y = binderC9208y2;
                    binderC9208y2 = null;
                }
                m49196C();
                String strM14738a = aVarM14735b.m14738a();
                if (zM34696t0) {
                    ((InterfaceC9201u0) m49200H()).mo34690u0(zzdb.m34698i(binderC9208y2, binderC9208y, null, strM14738a), locationRequest, new BinderC9194r(this, null, c15270j));
                } else {
                    InterfaceC9201u0 interfaceC9201u0 = (InterfaceC9201u0) m49200H();
                    LocationRequest.C10360a c10360a = new LocationRequest.C10360a(locationRequest);
                    c10360a.m36654f(null);
                    interfaceC9201u0.mo34688h1(new zzdf(1, zzdd.m34699i(null, c10360a.m36649a()), null, binderC9208y, null, new BinderC9198t(c15270j, binderC9208y), strM14738a));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // d00.AbstractC13880c
    /* renamed from: w */
    public final /* synthetic */ IInterface mo34344w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9201u0 ? (InterfaceC9201u0) iInterfaceQueryLocalInterface : new C9199t0(iBinder);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: z */
    public final Feature[] mo34345z() {
        return AbstractC3532c0.f12219l;
    }
}
