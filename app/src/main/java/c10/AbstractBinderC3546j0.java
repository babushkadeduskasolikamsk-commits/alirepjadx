package c10;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.location.AbstractBinderC9174h;

/* renamed from: c10.j0 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC3546j0 extends AbstractBinderC9174h implements InterfaceC3548k0 {
    /* renamed from: B2 */
    public static InterfaceC3548k0 m15522B2(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        return iInterfaceQueryLocalInterface instanceof InterfaceC3548k0 ? (InterfaceC3548k0) iInterfaceQueryLocalInterface : new C3544i0(iBinder);
    }
}
