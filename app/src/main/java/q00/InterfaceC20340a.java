package q00;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.common.AbstractBinderC9123j;

/* renamed from: q00.a */
/* loaded from: classes.dex */
public interface InterfaceC20340a extends IInterface {

    /* renamed from: q00.a$a */
    public static abstract class a extends AbstractBinderC9123j implements InterfaceC20340a {
        public a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        /* renamed from: B2 */
        public static InterfaceC20340a m65071B2(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return iInterfaceQueryLocalInterface instanceof InterfaceC20340a ? (InterfaceC20340a) iInterfaceQueryLocalInterface : new C20342c(iBinder);
        }
    }
}
