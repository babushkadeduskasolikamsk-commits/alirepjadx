package p141d;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: d.b */
/* loaded from: classes3.dex */
public interface InterfaceC13867b extends IInterface {
    /* renamed from: N1 */
    int mo2558N1();

    /* renamed from: Q1 */
    Bundle mo2559Q1(Bundle bundle);

    /* renamed from: S */
    Bundle mo2560S(String str, Bundle bundle, IBinder iBinder);

    /* renamed from: b1 */
    Bundle mo2561b1();

    /* renamed from: e2 */
    void mo2562e2(Bundle bundle);

    /* renamed from: j0 */
    Bundle mo2563j0();

    /* renamed from: r0 */
    Bundle mo2564r0(Bundle bundle);

    /* renamed from: d.b$a */
    public static abstract class a extends Binder implements InterfaceC13867b {
        public a() {
            attachInterface(this, "android.support.customtabs.trusted.ITrustedWebActivityService");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 == 9) {
                parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                Bundle bundleMo2560S = mo2560S(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readStrongBinder());
                parcel2.writeNoException();
                if (bundleMo2560S != null) {
                    parcel2.writeInt(1);
                    bundleMo2560S.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i11 == 1598968902) {
                parcel2.writeString("android.support.customtabs.trusted.ITrustedWebActivityService");
                return true;
            }
            switch (i11) {
                case 2:
                    parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                    Bundle bundleMo2564r0 = mo2564r0(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo2564r0 != null) {
                        parcel2.writeInt(1);
                        bundleMo2564r0.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                    mo2562e2(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                    int iMo2558N1 = mo2558N1();
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo2558N1);
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                    Bundle bundleMo2561b1 = mo2561b1();
                    parcel2.writeNoException();
                    if (bundleMo2561b1 != null) {
                        parcel2.writeInt(1);
                        bundleMo2561b1.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                    Bundle bundleMo2559Q1 = mo2559Q1(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo2559Q1 != null) {
                        parcel2.writeInt(1);
                        bundleMo2559Q1.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                    Bundle bundleMo2563j0 = mo2563j0();
                    parcel2.writeNoException();
                    if (bundleMo2563j0 != null) {
                        parcel2.writeInt(1);
                        bundleMo2563j0.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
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
