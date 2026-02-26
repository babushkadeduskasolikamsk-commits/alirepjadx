package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: anetwork.channel.aidl.d */
/* loaded from: classes3.dex */
public interface InterfaceC3068d extends IInterface {

    /* renamed from: anetwork.channel.aidl.d$a */
    public static abstract class a extends Binder implements InterfaceC3068d {

        /* renamed from: anetwork.channel.aidl.d$a$a, reason: collision with other inner class name */
        public static class C23522a implements InterfaceC3068d {

            /* renamed from: a */
            public IBinder f11216a;

            public C23522a(IBinder iBinder) {
                this.f11216a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11216a;
            }

            @Override // anetwork.channel.aidl.InterfaceC3068d
            public void close() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableInputStream");
                    this.f11216a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3068d
            public int length() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableInputStream");
                    this.f11216a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3068d
            public int read(byte[] bArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableInputStream");
                    if (bArr == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(bArr.length);
                    }
                    this.f11216a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i11 = parcelObtain2.readInt();
                    parcelObtain2.readByteArray(bArr);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        public a() {
            attachInterface(this, "anetwork.channel.aidl.ParcelableInputStream");
        }

        /* renamed from: u */
        public static InterfaceC3068d m14420u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("anetwork.channel.aidl.ParcelableInputStream");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3068d)) ? new C23522a(iBinder) : (InterfaceC3068d) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            byte[] bArr;
            if (i11 == 1598968902) {
                parcel2.writeString("anetwork.channel.aidl.ParcelableInputStream");
                return true;
            }
            switch (i11) {
                case 1:
                    parcel.enforceInterface("anetwork.channel.aidl.ParcelableInputStream");
                    int iAvailable = available();
                    parcel2.writeNoException();
                    parcel2.writeInt(iAvailable);
                    return true;
                case 2:
                    parcel.enforceInterface("anetwork.channel.aidl.ParcelableInputStream");
                    close();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("anetwork.channel.aidl.ParcelableInputStream");
                    int i13 = readByte();
                    parcel2.writeNoException();
                    parcel2.writeInt(i13);
                    return true;
                case 4:
                    parcel.enforceInterface("anetwork.channel.aidl.ParcelableInputStream");
                    int i14 = parcel.readInt();
                    bArr = i14 >= 0 ? new byte[i14] : null;
                    int iMo14418D1 = mo14418D1(bArr, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo14418D1);
                    parcel2.writeByteArray(bArr);
                    return true;
                case 5:
                    parcel.enforceInterface("anetwork.channel.aidl.ParcelableInputStream");
                    int i15 = parcel.readInt();
                    bArr = i15 >= 0 ? new byte[i15] : null;
                    int i16 = read(bArr);
                    parcel2.writeNoException();
                    parcel2.writeInt(i16);
                    parcel2.writeByteArray(bArr);
                    return true;
                case 6:
                    parcel.enforceInterface("anetwork.channel.aidl.ParcelableInputStream");
                    long jMo14419b = mo14419b(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeLong(jMo14419b);
                    return true;
                case 7:
                    parcel.enforceInterface("anetwork.channel.aidl.ParcelableInputStream");
                    int length = length();
                    parcel2.writeNoException();
                    parcel2.writeInt(length);
                    return true;
                default:
                    return super.onTransact(i11, parcel, parcel2, i12);
            }
        }
    }

    /* renamed from: D1 */
    int mo14418D1(byte[] bArr, int i11, int i12);

    int available();

    /* renamed from: b */
    long mo14419b(int i11);

    void close();

    int length();

    int read(byte[] bArr);

    int readByte();
}
