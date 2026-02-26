package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.room.InterfaceC2681j;
import kotlin.text.Typography;

/* renamed from: androidx.room.k */
/* loaded from: classes3.dex */
public interface InterfaceC2683k extends IInterface {

    /* renamed from: d */
    public static final String f9813d = "androidx$room$IMultiInstanceInvalidationService".replace(Typography.dollar, '.');

    /* renamed from: androidx.room.k$a */
    public static abstract class a extends Binder implements InterfaceC2683k {

        /* renamed from: androidx.room.k$a$a, reason: collision with other inner class name */
        public static class C23512a implements InterfaceC2683k {

            /* renamed from: a */
            public IBinder f9814a;

            public C23512a(IBinder iBinder) {
                this.f9814a = iBinder;
            }

            @Override // androidx.room.InterfaceC2683k
            /* renamed from: K0 */
            public void mo12583K0(int i11, String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2683k.f9813d);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStringArray(strArr);
                    this.f9814a.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f9814a;
            }

            @Override // androidx.room.InterfaceC2683k
            /* renamed from: k1 */
            public int mo12584k1(InterfaceC2681j interfaceC2681j, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2683k.f9813d);
                    parcelObtain.writeStrongInterface(interfaceC2681j);
                    parcelObtain.writeString(str);
                    this.f9814a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.InterfaceC2683k
            /* renamed from: w2 */
            public void mo12585w2(InterfaceC2681j interfaceC2681j, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2683k.f9813d);
                    parcelObtain.writeStrongInterface(interfaceC2681j);
                    parcelObtain.writeInt(i11);
                    this.f9814a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, InterfaceC2683k.f9813d);
        }

        /* renamed from: u */
        public static InterfaceC2683k m12904u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC2683k.f9813d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2683k)) ? new C23512a(iBinder) : (InterfaceC2683k) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            String str = InterfaceC2683k.f9813d;
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i11 == 1) {
                int iMo12584k1 = mo12584k1(InterfaceC2681j.a.m12903u(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iMo12584k1);
            } else if (i11 == 2) {
                mo12585w2(InterfaceC2681j.a.m12903u(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i11 != 3) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                mo12583K0(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }
    }

    /* renamed from: K0 */
    void mo12583K0(int i11, String[] strArr);

    /* renamed from: k1 */
    int mo12584k1(InterfaceC2681j interfaceC2681j, String str);

    /* renamed from: w2 */
    void mo12585w2(InterfaceC2681j interfaceC2681j, int i11);
}
