package d00;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.common.AbstractBinderC9123j;

/* renamed from: d00.r0 */
/* loaded from: classes.dex */
public abstract class AbstractBinderC13926r0 extends AbstractBinderC9123j implements InterfaceC13928s0 {
    /* renamed from: B2 */
    public static InterfaceC13928s0 m49363B2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return iInterfaceQueryLocalInterface instanceof InterfaceC13928s0 ? (InterfaceC13928s0) iInterfaceQueryLocalInterface : new C13923q0(iBinder);
    }
}
