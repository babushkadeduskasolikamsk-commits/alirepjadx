package p637u5;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: u5.a */
/* loaded from: classes3.dex */
public interface InterfaceC22003a extends IInterface {
    /* renamed from: h */
    boolean mo70192h();

    int read(byte[] bArr);

    /* renamed from: u5.a$a */
    public static abstract class a extends Binder implements InterfaceC22003a {

        /* renamed from: u5.a$a$a, reason: collision with other inner class name */
        public static class C23831a implements InterfaceC22003a {

            /* renamed from: a */
            public IBinder f65468a;

            public C23831a(IBinder iBinder) {
                this.f65468a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f65468a;
            }

            @Override // p637u5.InterfaceC22003a
            /* renamed from: h */
            public boolean mo70192h() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableBodyHandler");
                    this.f65468a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p637u5.InterfaceC22003a
            public int read(byte[] bArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableBodyHandler");
                    parcelObtain.writeByteArray(bArr);
                    this.f65468a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i11 = parcelObtain2.readInt();
                    parcelObtain2.readByteArray(bArr);
                    return i11;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "anetwork.channel.aidl.ParcelableBodyHandler");
        }

        /* renamed from: u */
        public static InterfaceC22003a m70193u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("anetwork.channel.aidl.ParcelableBodyHandler");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC22003a)) ? new C23831a(iBinder) : (InterfaceC22003a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 == 1) {
                parcel.enforceInterface("anetwork.channel.aidl.ParcelableBodyHandler");
                byte[] bArrCreateByteArray = parcel.createByteArray();
                int i13 = read(bArrCreateByteArray);
                parcel2.writeNoException();
                parcel2.writeInt(i13);
                parcel2.writeByteArray(bArrCreateByteArray);
                return true;
            }
            if (i11 != 2) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString("anetwork.channel.aidl.ParcelableBodyHandler");
                return true;
            }
            parcel.enforceInterface("anetwork.channel.aidl.ParcelableBodyHandler");
            boolean zMo70192h = mo70192h();
            parcel2.writeNoException();
            parcel2.writeInt(zMo70192h ? 1 : 0);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
