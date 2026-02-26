package n20;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: n20.i */
/* loaded from: classes5.dex */
public final class C19351i extends AbstractC19341a implements InterfaceC19353k {
    public C19351i(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.appupdate.protocol.IAppUpdateService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n20.InterfaceC19353k
    /* renamed from: L */
    public final void mo62092L(String str, Bundle bundle, InterfaceC19355m interfaceC19355m) {
        Parcel parcelM62059u = m62059u();
        parcelM62059u.writeString(str);
        AbstractC19350h.m62091c(parcelM62059u, bundle);
        parcelM62059u.writeStrongBinder(interfaceC19355m);
        m62058B2(2, parcelM62059u);
    }
}
