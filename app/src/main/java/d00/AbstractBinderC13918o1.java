package d00;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.common.AbstractBinderC9123j;
import com.google.android.gms.internal.common.AbstractC9124k;
import q00.InterfaceC20340a;

/* renamed from: d00.o1 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC13918o1 extends AbstractBinderC9123j implements InterfaceC13921p1 {
    public AbstractBinderC13918o1() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    /* renamed from: B2 */
    public static InterfaceC13921p1 m49351B2(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof InterfaceC13921p1 ? (InterfaceC13921p1) iInterfaceQueryLocalInterface : new C13915n1(iBinder);
    }

    @Override // com.google.android.gms.internal.common.AbstractBinderC9123j
    /* renamed from: u */
    public final boolean mo34625u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 == 1) {
            InterfaceC20340a interfaceC20340aMo80d = mo80d();
            parcel2.writeNoException();
            AbstractC9124k.m34629d(parcel2, interfaceC20340aMo80d);
        } else {
            if (i11 != 2) {
                return false;
            }
            int iMo81e = mo81e();
            parcel2.writeNoException();
            parcel2.writeInt(iMo81e);
        }
        return true;
    }
}
