package io.appmetrica.analytics.identifiers.impl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: io.appmetrica.analytics.identifiers.impl.n */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC15476n extends Binder implements InterfaceC15477o {
    public AbstractBinderC15476n() {
        attachInterface(this, "com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
    }

    /* renamed from: a */
    public static InterfaceC15477o m53611a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC15477o)) ? new C15475m(iBinder) : (InterfaceC15477o) iInterfaceQueryLocalInterface;
    }

    /* renamed from: a */
    public abstract /* synthetic */ String m53612a() throws RemoteException;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    /* renamed from: b */
    public abstract /* synthetic */ boolean m53613b() throws RemoteException;

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            String strM53612a = m53612a();
            parcel2.writeNoException();
            parcel2.writeString(strM53612a);
            return true;
        }
        if (i11 != 2) {
            if (i11 != 1598968902) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            parcel2.writeString("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return true;
        }
        parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
        boolean zM53613b = m53613b();
        parcel2.writeNoException();
        parcel2.writeInt(zM53613b ? 1 : 0);
        return true;
    }
}
