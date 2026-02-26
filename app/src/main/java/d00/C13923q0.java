package d00;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;
import com.google.android.gms.internal.common.AbstractC9114a;
import com.google.android.gms.internal.common.AbstractC9124k;
import q00.InterfaceC20340a;

/* renamed from: d00.q0 */
/* loaded from: classes5.dex */
public final class C13923q0 extends AbstractC9114a implements InterfaceC13928s0 {
    public C13923q0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // d00.InterfaceC13928s0
    /* renamed from: f2 */
    public final zzr mo49355f2(zzp zzpVar) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34628c(parcelM34617B2, zzpVar);
        Parcel parcelM34618u = m34618u(6, parcelM34617B2);
        zzr zzrVar = (zzr) AbstractC9124k.m34627b(parcelM34618u, zzr.CREATOR);
        parcelM34618u.recycle();
        return zzrVar;
    }

    @Override // d00.InterfaceC13928s0
    /* renamed from: g */
    public final boolean mo49356g() {
        Parcel parcelM34618u = m34618u(7, m34617B2());
        boolean zM34626a = AbstractC9124k.m34626a(parcelM34618u);
        parcelM34618u.recycle();
        return zM34626a;
    }

    @Override // d00.InterfaceC13928s0
    /* renamed from: n0 */
    public final boolean mo49357n0(zzt zztVar, InterfaceC20340a interfaceC20340a) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34628c(parcelM34617B2, zztVar);
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a);
        Parcel parcelM34618u = m34618u(5, parcelM34617B2);
        boolean zM34626a = AbstractC9124k.m34626a(parcelM34618u);
        parcelM34618u.recycle();
        return zM34626a;
    }

    @Override // d00.InterfaceC13928s0
    /* renamed from: p2 */
    public final zzr mo49358p2(zzp zzpVar) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34628c(parcelM34617B2, zzpVar);
        Parcel parcelM34618u = m34618u(8, parcelM34617B2);
        zzr zzrVar = (zzr) AbstractC9124k.m34627b(parcelM34618u, zzr.CREATOR);
        parcelM34618u.recycle();
        return zzrVar;
    }
}
