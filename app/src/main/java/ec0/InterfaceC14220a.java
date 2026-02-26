package ec0;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: ec0.a */
/* loaded from: classes3.dex */
public interface InterfaceC14220a extends IInterface {
    /* renamed from: U1 */
    void mo50277U1();

    String getValue(String str);

    void init();

    /* renamed from: m0 */
    void mo50278m0(String str, String str2);

    /* renamed from: x0 */
    String mo50279x0(String str);

    /* renamed from: ec0.a$a */
    /* loaded from: classes6.dex */
    public static abstract class a extends Binder implements InterfaceC14220a {
        public a() {
            attachInterface(this, "mtopsdk.xstate.aidl.IXState");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 == 1) {
                parcel.enforceInterface("mtopsdk.xstate.aidl.IXState");
                String value = getValue(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(value);
                return true;
            }
            if (i11 == 2) {
                parcel.enforceInterface("mtopsdk.xstate.aidl.IXState");
                String strMo50279x0 = mo50279x0(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo50279x0);
                return true;
            }
            if (i11 == 3) {
                parcel.enforceInterface("mtopsdk.xstate.aidl.IXState");
                mo50278m0(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 4) {
                parcel.enforceInterface("mtopsdk.xstate.aidl.IXState");
                init();
                parcel2.writeNoException();
                return true;
            }
            if (i11 != 5) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString("mtopsdk.xstate.aidl.IXState");
                return true;
            }
            parcel.enforceInterface("mtopsdk.xstate.aidl.IXState");
            mo50277U1();
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
