package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: anetwork.channel.aidl.c */
/* loaded from: classes3.dex */
public interface InterfaceC3067c extends IInterface {

    /* renamed from: anetwork.channel.aidl.c$a */
    public static abstract class a extends Binder implements InterfaceC3067c {

        /* renamed from: anetwork.channel.aidl.c$a$a, reason: collision with other inner class name */
        public static class C23521a implements InterfaceC3067c {

            /* renamed from: a */
            public IBinder f11215a;

            public C23521a(IBinder iBinder) {
                this.f11215a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11215a;
            }

            @Override // anetwork.channel.aidl.InterfaceC3067c
            public boolean cancel(boolean z11) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableFuture");
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    this.f11215a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3067c
            public boolean isCancelled() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableFuture");
                    this.f11215a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3067c
            public boolean isDone() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableFuture");
                    this.f11215a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3067c
            /* renamed from: v2 */
            public NetworkResponse mo14416v2(long j11) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableFuture");
                    parcelObtain.writeLong(j11);
                    this.f11215a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? NetworkResponse.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "anetwork.channel.aidl.ParcelableFuture");
        }

        /* renamed from: u */
        public static InterfaceC3067c m14417u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("anetwork.channel.aidl.ParcelableFuture");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3067c)) ? new C23521a(iBinder) : (InterfaceC3067c) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 == 1) {
                parcel.enforceInterface("anetwork.channel.aidl.ParcelableFuture");
                boolean zCancel = cancel(parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeInt(zCancel ? 1 : 0);
                return true;
            }
            if (i11 == 2) {
                parcel.enforceInterface("anetwork.channel.aidl.ParcelableFuture");
                boolean zIsCancelled = isCancelled();
                parcel2.writeNoException();
                parcel2.writeInt(zIsCancelled ? 1 : 0);
                return true;
            }
            if (i11 == 3) {
                parcel.enforceInterface("anetwork.channel.aidl.ParcelableFuture");
                boolean zIsDone = isDone();
                parcel2.writeNoException();
                parcel2.writeInt(zIsDone ? 1 : 0);
                return true;
            }
            if (i11 != 4) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString("anetwork.channel.aidl.ParcelableFuture");
                return true;
            }
            parcel.enforceInterface("anetwork.channel.aidl.ParcelableFuture");
            NetworkResponse networkResponseMo14416v2 = mo14416v2(parcel.readLong());
            parcel2.writeNoException();
            if (networkResponseMo14416v2 != null) {
                parcel2.writeInt(1);
                networkResponseMo14416v2.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }
    }

    boolean cancel(boolean z11);

    boolean isCancelled();

    boolean isDone();

    /* renamed from: v2 */
    NetworkResponse mo14416v2(long j11);
}
