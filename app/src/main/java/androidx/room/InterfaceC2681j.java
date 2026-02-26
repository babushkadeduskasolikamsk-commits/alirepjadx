package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.text.Typography;

/* renamed from: androidx.room.j */
/* loaded from: classes3.dex */
public interface InterfaceC2681j extends IInterface {

    /* renamed from: c */
    public static final String f9809c = "androidx$room$IMultiInstanceInvalidationCallback".replace(Typography.dollar, '.');

    /* renamed from: androidx.room.j$a */
    public static abstract class a extends Binder implements InterfaceC2681j {

        /* renamed from: androidx.room.j$a$a, reason: collision with other inner class name */
        public static class C23511a implements InterfaceC2681j {

            /* renamed from: a */
            public IBinder f9810a;

            public C23511a(IBinder iBinder) {
                this.f9810a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f9810a;
            }

            @Override // androidx.room.InterfaceC2681j
            /* renamed from: x */
            public void mo12578x(String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2681j.f9809c);
                    parcelObtain.writeStringArray(strArr);
                    this.f9810a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, InterfaceC2681j.f9809c);
        }

        /* renamed from: u */
        public static InterfaceC2681j m12903u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC2681j.f9809c);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2681j)) ? new C23511a(iBinder) : (InterfaceC2681j) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            String str = InterfaceC2681j.f9809c;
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
            mo12578x(parcel.createStringArray());
            return true;
        }
    }

    /* renamed from: x */
    void mo12578x(String[] strArr);
}
