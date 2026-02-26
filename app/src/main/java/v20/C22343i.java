package v20;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: v20.i */
/* loaded from: classes5.dex */
public final class C22343i extends AbstractC22333a implements InterfaceC22345k {
    public C22343i(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    @Override // v20.InterfaceC22345k
    /* renamed from: J */
    public final void mo71249J(Bundle bundle, InterfaceC22347m interfaceC22347m) {
        Parcel parcelM71237u = m71237u();
        AbstractC22340f.m71244c(parcelM71237u, bundle);
        AbstractC22340f.m71245d(parcelM71237u, interfaceC22347m);
        m71236B2(2, parcelM71237u);
    }
}
