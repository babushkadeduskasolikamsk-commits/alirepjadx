package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import anetwork.channel.aidl.InterfaceC3068d;
import anetwork.channel.statist.StatisticData;
import java.util.Map;

/* renamed from: anetwork.channel.aidl.a */
/* loaded from: classes3.dex */
public interface InterfaceC3065a extends IInterface {

    /* renamed from: anetwork.channel.aidl.a$a */
    public static abstract class a extends Binder implements InterfaceC3065a {

        /* renamed from: anetwork.channel.aidl.a$a$a, reason: collision with other inner class name */
        public static class C23519a implements InterfaceC3065a {

            /* renamed from: a */
            public IBinder f11213a;

            public C23519a(IBinder iBinder) {
                this.f11213a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC3065a
            /* renamed from: M1 */
            public InterfaceC3068d mo14410M1() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.Connection");
                    this.f11213a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return InterfaceC3068d.a.m14420u(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11213a;
            }

            @Override // anetwork.channel.aidl.InterfaceC3065a
            public void cancel() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.Connection");
                    this.f11213a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3065a
            public int getStatusCode() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.Connection");
                    this.f11213a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3065a
            /* renamed from: k */
            public Map mo14413k() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.Connection");
                    this.f11213a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "anetwork.channel.aidl.Connection");
        }

        /* renamed from: B2 */
        public static InterfaceC3065a m14414B2(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("anetwork.channel.aidl.Connection");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3065a)) ? new C23519a(iBinder) : (InterfaceC3065a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 == 1598968902) {
                parcel2.writeString("anetwork.channel.aidl.Connection");
                return true;
            }
            switch (i11) {
                case 1:
                    parcel.enforceInterface("anetwork.channel.aidl.Connection");
                    InterfaceC3068d interfaceC3068dMo14410M1 = mo14410M1();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(interfaceC3068dMo14410M1 != null ? interfaceC3068dMo14410M1.asBinder() : null);
                    return true;
                case 2:
                    parcel.enforceInterface("anetwork.channel.aidl.Connection");
                    int statusCode = getStatusCode();
                    parcel2.writeNoException();
                    parcel2.writeInt(statusCode);
                    return true;
                case 3:
                    parcel.enforceInterface("anetwork.channel.aidl.Connection");
                    String strMo14412j = mo14412j();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo14412j);
                    return true;
                case 4:
                    parcel.enforceInterface("anetwork.channel.aidl.Connection");
                    Map mapMo14413k = mo14413k();
                    parcel2.writeNoException();
                    parcel2.writeMap(mapMo14413k);
                    return true;
                case 5:
                    parcel.enforceInterface("anetwork.channel.aidl.Connection");
                    StatisticData statisticDataMo14411i = mo14411i();
                    parcel2.writeNoException();
                    if (statisticDataMo14411i != null) {
                        parcel2.writeInt(1);
                        parcel2.writeSerializable(statisticDataMo14411i);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 6:
                    parcel.enforceInterface("anetwork.channel.aidl.Connection");
                    cancel();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i11, parcel, parcel2, i12);
            }
        }
    }

    /* renamed from: M1 */
    InterfaceC3068d mo14410M1();

    void cancel();

    int getStatusCode();

    /* renamed from: i */
    StatisticData mo14411i();

    /* renamed from: j */
    String mo14412j();

    /* renamed from: k */
    Map mo14413k();
}
