package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import anetwork.channel.aidl.InterfaceC3070f;

/* renamed from: anetwork.channel.aidl.b */
/* loaded from: classes3.dex */
public interface InterfaceC3066b extends IInterface {

    /* renamed from: anetwork.channel.aidl.b$a */
    public static abstract class a extends Binder implements InterfaceC3066b {

        /* renamed from: anetwork.channel.aidl.b$a$a, reason: collision with other inner class name */
        public static class C23520a implements InterfaceC3066b {

            /* renamed from: a */
            public IBinder f11214a;

            public C23520a(IBinder iBinder) {
                this.f11214a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11214a;
            }

            @Override // anetwork.channel.aidl.InterfaceC3066b
            public InterfaceC3070f get(int i11) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.IRemoteNetworkGetter");
                    parcelObtain.writeInt(i11);
                    this.f11214a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return InterfaceC3070f.a.m14430u(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "anetwork.channel.aidl.IRemoteNetworkGetter");
        }

        /* renamed from: u */
        public static InterfaceC3066b m14415u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("anetwork.channel.aidl.IRemoteNetworkGetter");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3066b)) ? new C23520a(iBinder) : (InterfaceC3066b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 != 1) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString("anetwork.channel.aidl.IRemoteNetworkGetter");
                return true;
            }
            parcel.enforceInterface("anetwork.channel.aidl.IRemoteNetworkGetter");
            InterfaceC3070f interfaceC3070f = get(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(interfaceC3070f != null ? interfaceC3070f.asBinder() : null);
            return true;
        }
    }

    InterfaceC3070f get(int i11);
}
