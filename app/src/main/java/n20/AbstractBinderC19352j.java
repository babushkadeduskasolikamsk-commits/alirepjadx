package n20;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: n20.j */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC19352j extends AbstractBinderC19349g implements InterfaceC19353k {
    /* renamed from: B2 */
    public static InterfaceC19353k m62093B2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC19353k ? (InterfaceC19353k) iInterfaceQueryLocalInterface : new C19351i(iBinder);
    }
}
