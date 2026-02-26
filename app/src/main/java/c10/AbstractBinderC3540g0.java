package c10;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.location.AbstractBinderC9174h;
import com.google.android.gms.internal.location.AbstractC9190p;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* renamed from: c10.g0 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC3540g0 extends AbstractBinderC9174h implements InterfaceC3542h0 {
    public AbstractBinderC3540g0() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    /* renamed from: B2 */
    public static InterfaceC3542h0 m15516B2(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof InterfaceC3542h0 ? (InterfaceC3542h0) iInterfaceQueryLocalInterface : new C3538f0(iBinder);
    }

    @Override // com.google.android.gms.internal.location.AbstractBinderC9174h
    /* renamed from: u */
    public final boolean mo15517u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 == 1) {
            LocationResult locationResult = (LocationResult) AbstractC9190p.m34680a(parcel, LocationResult.CREATOR);
            AbstractC9190p.m34681b(parcel);
            mo15518E1(locationResult);
        } else if (i11 == 2) {
            LocationAvailability locationAvailability = (LocationAvailability) AbstractC9190p.m34680a(parcel, LocationAvailability.CREATOR);
            AbstractC9190p.m34681b(parcel);
            mo15519q0(locationAvailability);
        } else {
            if (i11 != 3) {
                return false;
            }
            mo15514f();
        }
        return true;
    }
}
