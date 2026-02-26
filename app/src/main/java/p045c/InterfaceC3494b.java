package p045c;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;
import p045c.InterfaceC3493a;

/* renamed from: c.b */
/* loaded from: classes3.dex */
public interface InterfaceC3494b extends IInterface {
    /* renamed from: A0 */
    boolean mo2527A0(InterfaceC3493a interfaceC3493a, Uri uri, Bundle bundle, List list);

    /* renamed from: E0 */
    int mo2530E0(InterfaceC3493a interfaceC3493a, String str, Bundle bundle);

    /* renamed from: N */
    boolean mo2531N(InterfaceC3493a interfaceC3493a);

    /* renamed from: P */
    Bundle mo2532P(String str, Bundle bundle);

    /* renamed from: c1 */
    boolean mo2533c1(InterfaceC3493a interfaceC3493a, int i11, Uri uri, Bundle bundle);

    /* renamed from: l */
    boolean mo2534l(InterfaceC3493a interfaceC3493a, Bundle bundle);

    /* renamed from: r */
    boolean mo2535r(InterfaceC3493a interfaceC3493a, Bundle bundle);

    /* renamed from: u2 */
    boolean mo2536u2(InterfaceC3493a interfaceC3493a, Uri uri, Bundle bundle);

    /* renamed from: y0 */
    boolean mo2537y0(InterfaceC3493a interfaceC3493a, Uri uri, int i11, Bundle bundle);

    /* renamed from: y1 */
    boolean mo2538y1(long j11);

    /* renamed from: z1 */
    boolean mo2539z1(InterfaceC3493a interfaceC3493a, Uri uri);

    /* renamed from: c.b$a */
    public static abstract class a extends Binder implements InterfaceC3494b {
        public a() {
            attachInterface(this, "android.support.customtabs.ICustomTabsService");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 == 1598968902) {
                parcel2.writeString("android.support.customtabs.ICustomTabsService");
                return true;
            }
            switch (i11) {
                case 2:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean zMo2538y1 = mo2538y1(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2538y1 ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean zMo2531N = mo2531N(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2531N ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean zMo2527A0 = mo2527A0(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.createTypedArrayList(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2527A0 ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    Bundle bundleMo2532P = mo2532P(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo2532P != null) {
                        parcel2.writeInt(1);
                        bundleMo2532P.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean zMo2535r = mo2535r(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2535r ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean zMo2539z1 = mo2539z1(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2539z1 ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    int iMo2530E0 = mo2530E0(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo2530E0);
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean zMo2533c1 = mo2533c1(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2533c1 ? 1 : 0);
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean zMo2534l = mo2534l(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2534l ? 1 : 0);
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean zMo2536u2 = mo2536u2(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2536u2 ? 1 : 0);
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean zMo2537y0 = mo2537y0(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo2537y0 ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i11, parcel, parcel2, i12);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
