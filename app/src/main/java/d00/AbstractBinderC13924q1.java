package d00;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.internal.common.AbstractBinderC9123j;
import com.google.android.gms.internal.common.AbstractC9124k;

/* renamed from: d00.q1 */
/* loaded from: classes.dex */
public abstract class AbstractBinderC13924q1 extends AbstractBinderC9123j implements InterfaceC13895h {
    public AbstractBinderC13924q1() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.AbstractBinderC9123j
    /* renamed from: u */
    public final boolean mo34625u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 == 1) {
            int i13 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) AbstractC9124k.m34627b(parcel, Bundle.CREATOR);
            AbstractC9124k.m34630e(parcel);
            mo49293c0(i13, strongBinder, bundle);
        } else if (i11 == 2) {
            int i14 = parcel.readInt();
            Bundle bundle2 = (Bundle) AbstractC9124k.m34627b(parcel, Bundle.CREATOR);
            AbstractC9124k.m34630e(parcel);
            mo49294o1(i14, bundle2);
        } else {
            if (i11 != 3) {
                return false;
            }
            int i15 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) AbstractC9124k.m34627b(parcel, zzj.CREATOR);
            AbstractC9124k.m34630e(parcel);
            mo49292P1(i15, strongBinder2, zzjVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
