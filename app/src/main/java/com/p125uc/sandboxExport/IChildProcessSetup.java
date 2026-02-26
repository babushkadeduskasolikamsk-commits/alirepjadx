package com.p125uc.sandboxExport;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

@Api
/* loaded from: classes5.dex */
public interface IChildProcessSetup extends IInterface {

    @Api
    public static abstract class Stub extends Binder implements IChildProcessSetup {

        /* renamed from: com.uc.sandboxExport.IChildProcessSetup$Stub$a */
        public static class C13058a implements IChildProcessSetup {

            /* renamed from: a */
            private IBinder f38726a;

            public C13058a(IBinder iBinder) {
                this.f38726a = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f38726a;
            }

            @Override // com.p125uc.sandboxExport.IChildProcessSetup
            public final IBinder preSetupConnection(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.uc.sandboxExport.IChildProcessSetup");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f38726a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    IBinder strongBinder = parcelObtain2.readStrongBinder();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return strongBinder;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.uc.sandboxExport.IChildProcessSetup");
        }

        public static IChildProcessSetup asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.uc.sandboxExport.IChildProcessSetup");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IChildProcessSetup)) ? new C13058a(iBinder) : (IChildProcessSetup) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString("com.uc.sandboxExport.IChildProcessSetup");
                return true;
            }
            parcel.enforceInterface("com.uc.sandboxExport.IChildProcessSetup");
            IBinder iBinderPreSetupConnection = preSetupConnection(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeStrongBinder(iBinderPreSetupConnection);
            return true;
        }
    }

    IBinder preSetupConnection(Bundle bundle) throws RemoteException;
}
