package v00;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: v00.e */
/* loaded from: classes.dex */
public abstract class AbstractBinderC22320e extends AbstractBinderC22317b implements InterfaceC22321f {
    /* renamed from: u */
    public static InterfaceC22321f m71208u(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC22321f ? (InterfaceC22321f) iInterfaceQueryLocalInterface : new C22319d(iBinder);
    }
}
