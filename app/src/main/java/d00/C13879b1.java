package d00;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import d00.AbstractC13880c;
import p315j$.util.Objects;

/* renamed from: d00.b1 */
/* loaded from: classes.dex */
public final class C13879b1 extends AbstractC13917o0 {

    /* renamed from: g */
    public final IBinder f41231g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC13880c f41232h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13879b1(AbstractC13880c abstractC13880c, int i11, IBinder iBinder, Bundle bundle) {
        super(abstractC13880c, i11, bundle);
        Objects.requireNonNull(abstractC13880c);
        this.f41232h = abstractC13880c;
        this.f41231g = iBinder;
    }

    @Override // d00.AbstractC13917o0
    /* renamed from: e */
    public final boolean mo49192e() throws RemoteException {
        try {
            IBinder iBinder = this.f41231g;
            AbstractC13910m.m49335l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC13880c abstractC13880c = this.f41232h;
            if (!abstractC13880c.mo34340I().equals(interfaceDescriptor)) {
                new StringBuilder(String.valueOf(abstractC13880c.mo34340I()).length() + 34 + String.valueOf(interfaceDescriptor).length());
                return false;
            }
            IInterface iInterfaceMo34344w = abstractC13880c.mo34344w(this.f41231g);
            if (iInterfaceMo34344w == null) {
                return false;
            }
            if (!abstractC13880c.m49217c0(2, 4, iInterfaceMo34344w) && !abstractC13880c.m49217c0(3, 4, iInterfaceMo34344w)) {
                return false;
            }
            abstractC13880c.m49230l0(null);
            AbstractC13880c.a aVarM49226i0 = abstractC13880c.m49226i0();
            Bundle bundleM49195B = abstractC13880c.m49195B();
            if (aVarM49226i0 != null) {
                abstractC13880c.m49226i0().onConnected(bundleM49195B);
            }
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // d00.AbstractC13917o0
    /* renamed from: f */
    public final void mo49193f(ConnectionResult connectionResult) {
        AbstractC13880c abstractC13880c = this.f41232h;
        if (abstractC13880c.m49228j0() != null) {
            abstractC13880c.m49228j0().onConnectionFailed(connectionResult);
        }
        abstractC13880c.m49205P(connectionResult);
    }
}
