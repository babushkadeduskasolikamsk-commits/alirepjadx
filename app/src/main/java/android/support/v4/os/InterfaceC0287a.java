package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.text.Typography;

/* renamed from: android.support.v4.os.a */
/* loaded from: classes3.dex */
public interface InterfaceC0287a extends IInterface {

    /* renamed from: b */
    public static final String f700b = "android$support$v4$os$IResultReceiver".replace(Typography.dollar, '.');

    /* renamed from: android.support.v4.os.a$a */
    public static abstract class a extends Binder implements InterfaceC0287a {

        /* renamed from: android.support.v4.os.a$a$a, reason: collision with other inner class name */
        public static class C23492a implements InterfaceC0287a {

            /* renamed from: a */
            public IBinder f701a;

            public C23492a(IBinder iBinder) {
                this.f701a = iBinder;
            }

            @Override // android.support.v4.os.InterfaceC0287a
            /* renamed from: P0 */
            public void mo896P0(int i11, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC0287a.f700b);
                    parcelObtain.writeInt(i11);
                    b.m901d(parcelObtain, bundle, 0);
                    this.f701a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f701a;
            }
        }

        public a() {
            attachInterface(this, InterfaceC0287a.f700b);
        }

        /* renamed from: u */
        public static InterfaceC0287a m897u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC0287a.f700b);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0287a)) ? new C23492a(iBinder) : (InterfaceC0287a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            String str = InterfaceC0287a.f700b;
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i11 != 1) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            mo896P0(parcel.readInt(), (Bundle) b.m900c(parcel, Bundle.CREATOR));
            return true;
        }
    }

    /* renamed from: android.support.v4.os.a$b */
    public static class b {
        /* renamed from: c */
        public static Object m900c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* renamed from: d */
        public static void m901d(Parcel parcel, Parcelable parcelable, int i11) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i11);
            }
        }
    }

    /* renamed from: P0 */
    void mo896P0(int i11, Bundle bundle);
}
