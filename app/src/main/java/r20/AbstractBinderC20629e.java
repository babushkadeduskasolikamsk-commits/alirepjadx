package r20;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: r20.e */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC20629e extends AbstractBinderC20626b implements InterfaceC20630f {
    /* renamed from: B2 */
    public static InterfaceC20630f m66020B2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC20630f ? (InterfaceC20630f) iInterfaceQueryLocalInterface : new C20628d(iBinder);
    }
}
