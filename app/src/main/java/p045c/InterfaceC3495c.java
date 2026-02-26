package p045c;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p045c.InterfaceC3493a;

/* renamed from: c.c */
/* loaded from: classes3.dex */
public interface InterfaceC3495c extends IInterface {
    /* renamed from: S1 */
    void mo2540S1(InterfaceC3493a interfaceC3493a, String str, Bundle bundle);

    /* renamed from: w */
    void mo2541w(InterfaceC3493a interfaceC3493a, Bundle bundle);

    /* renamed from: c.c$a */
    public static abstract class a extends Binder implements InterfaceC3495c {
        public a() {
            attachInterface(this, "android.support.customtabs.IPostMessageService");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 == 2) {
                parcel.enforceInterface("android.support.customtabs.IPostMessageService");
                mo2541w(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i11 != 3) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString("android.support.customtabs.IPostMessageService");
                return true;
            }
            parcel.enforceInterface("android.support.customtabs.IPostMessageService");
            mo2540S1(InterfaceC3493a.a.m15462u(parcel.readStrongBinder()), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
