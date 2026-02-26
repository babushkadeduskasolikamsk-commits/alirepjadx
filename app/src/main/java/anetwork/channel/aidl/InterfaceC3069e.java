package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import anetwork.channel.aidl.InterfaceC3068d;

/* renamed from: anetwork.channel.aidl.e */
/* loaded from: classes3.dex */
public interface InterfaceC3069e extends IInterface {

    /* renamed from: anetwork.channel.aidl.e$a */
    public static abstract class a extends Binder implements InterfaceC3069e {

        /* renamed from: anetwork.channel.aidl.e$a$a, reason: collision with other inner class name */
        public static class C23523a implements InterfaceC3069e {

            /* renamed from: a */
            public IBinder f11217a;

            public C23523a(IBinder iBinder) {
                this.f11217a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC3069e
            /* renamed from: B */
            public void mo14421B(InterfaceC3068d interfaceC3068d) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableNetworkListener");
                    parcelObtain.writeStrongBinder(interfaceC3068d != null ? interfaceC3068d.asBinder() : null);
                    this.f11217a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3069e
            /* renamed from: F */
            public void mo14422F(DefaultFinishEvent defaultFinishEvent) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableNetworkListener");
                    if (defaultFinishEvent != null) {
                        parcelObtain.writeInt(1);
                        defaultFinishEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f11217a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3069e
            /* renamed from: X */
            public byte mo14423X() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableNetworkListener");
                    this.f11217a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readByte();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3069e
            /* renamed from: X0 */
            public void mo14424X0(DefaultProgressEvent defaultProgressEvent) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableNetworkListener");
                    if (defaultProgressEvent != null) {
                        parcelObtain.writeInt(1);
                        defaultProgressEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f11217a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11217a;
            }

            @Override // anetwork.channel.aidl.InterfaceC3069e
            /* renamed from: v0 */
            public boolean mo14425v0(int i11, ParcelableHeader parcelableHeader) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableNetworkListener");
                    parcelObtain.writeInt(i11);
                    if (parcelableHeader != null) {
                        parcelObtain.writeInt(1);
                        parcelableHeader.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f11217a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    boolean z11 = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        public a() {
            attachInterface(this, "anetwork.channel.aidl.ParcelableNetworkListener");
        }

        /* renamed from: u */
        public static InterfaceC3069e m14426u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("anetwork.channel.aidl.ParcelableNetworkListener");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3069e)) ? new C23523a(iBinder) : (InterfaceC3069e) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 == 1) {
                parcel.enforceInterface("anetwork.channel.aidl.ParcelableNetworkListener");
                mo14424X0(parcel.readInt() != 0 ? DefaultProgressEvent.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 2) {
                parcel.enforceInterface("anetwork.channel.aidl.ParcelableNetworkListener");
                mo14422F(parcel.readInt() != 0 ? DefaultFinishEvent.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 3) {
                parcel.enforceInterface("anetwork.channel.aidl.ParcelableNetworkListener");
                boolean zMo14425v0 = mo14425v0(parcel.readInt(), parcel.readInt() != 0 ? (ParcelableHeader) ParcelableHeader.f11196c.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zMo14425v0 ? 1 : 0);
                return true;
            }
            if (i11 == 4) {
                parcel.enforceInterface("anetwork.channel.aidl.ParcelableNetworkListener");
                mo14421B(InterfaceC3068d.a.m14420u(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i11 != 5) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString("anetwork.channel.aidl.ParcelableNetworkListener");
                return true;
            }
            parcel.enforceInterface("anetwork.channel.aidl.ParcelableNetworkListener");
            byte bMo14423X = mo14423X();
            parcel2.writeNoException();
            parcel2.writeByte(bMo14423X);
            return true;
        }
    }

    /* renamed from: B */
    void mo14421B(InterfaceC3068d interfaceC3068d);

    /* renamed from: F */
    void mo14422F(DefaultFinishEvent defaultFinishEvent);

    /* renamed from: X */
    byte mo14423X();

    /* renamed from: X0 */
    void mo14424X0(DefaultProgressEvent defaultProgressEvent);

    /* renamed from: v0 */
    boolean mo14425v0(int i11, ParcelableHeader parcelableHeader);
}
