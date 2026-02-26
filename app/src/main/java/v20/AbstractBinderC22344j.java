package v20;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: v20.j */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC22344j extends AbstractBinderC22339e implements InterfaceC22345k {
    /* renamed from: B2 */
    public static InterfaceC22345k m71250B2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC22345k ? (InterfaceC22345k) iInterfaceQueryLocalInterface : new C22343i(iBinder);
    }
}
