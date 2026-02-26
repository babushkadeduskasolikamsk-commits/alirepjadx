package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import anetwork.channel.aidl.InterfaceC3065a;
import anetwork.channel.aidl.InterfaceC3067c;
import anetwork.channel.aidl.InterfaceC3069e;

/* renamed from: anetwork.channel.aidl.f */
/* loaded from: classes3.dex */
public interface InterfaceC3070f extends IInterface {

    /* renamed from: anetwork.channel.aidl.f$a */
    public static abstract class a extends Binder implements InterfaceC3070f {

        /* renamed from: anetwork.channel.aidl.f$a$a, reason: collision with other inner class name */
        public static class C23524a implements InterfaceC3070f {

            /* renamed from: a */
            public IBinder f11218a;

            public C23524a(IBinder iBinder) {
                this.f11218a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC3070f
            /* renamed from: A1 */
            public NetworkResponse mo14427A1(ParcelableRequest parcelableRequest) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.RemoteNetwork");
                    if (parcelableRequest != null) {
                        parcelObtain.writeInt(1);
                        parcelableRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f11218a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    NetworkResponse networkResponseCreateFromParcel = parcelObtain2.readInt() != 0 ? NetworkResponse.CREATOR.createFromParcel(parcelObtain2) : null;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return networkResponseCreateFromParcel;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3070f
            /* renamed from: G0 */
            public InterfaceC3065a mo14428G0(ParcelableRequest parcelableRequest) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.RemoteNetwork");
                    if (parcelableRequest != null) {
                        parcelObtain.writeInt(1);
                        parcelableRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f11218a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    InterfaceC3065a interfaceC3065aM14414B2 = InterfaceC3065a.a.m14414B2(parcelObtain2.readStrongBinder());
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return interfaceC3065aM14414B2;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC3070f
            /* renamed from: U */
            public InterfaceC3067c mo14429U(ParcelableRequest parcelableRequest, InterfaceC3069e interfaceC3069e) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.RemoteNetwork");
                    if (parcelableRequest != null) {
                        parcelObtain.writeInt(1);
                        parcelableRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(interfaceC3069e != null ? interfaceC3069e.asBinder() : null);
                    this.f11218a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    InterfaceC3067c interfaceC3067cM14417u = InterfaceC3067c.a.m14417u(parcelObtain2.readStrongBinder());
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return interfaceC3067cM14417u;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11218a;
            }
        }

        public a() {
            attachInterface(this, "anetwork.channel.aidl.RemoteNetwork");
        }

        /* renamed from: u */
        public static InterfaceC3070f m14430u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("anetwork.channel.aidl.RemoteNetwork");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3070f)) ? new C23524a(iBinder) : (InterfaceC3070f) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 == 1) {
                parcel.enforceInterface("anetwork.channel.aidl.RemoteNetwork");
                NetworkResponse networkResponseMo14427A1 = mo14427A1(parcel.readInt() != 0 ? ParcelableRequest.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (networkResponseMo14427A1 != null) {
                    parcel2.writeInt(1);
                    networkResponseMo14427A1.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i11 == 2) {
                parcel.enforceInterface("anetwork.channel.aidl.RemoteNetwork");
                InterfaceC3067c interfaceC3067cMo14429U = mo14429U(parcel.readInt() != 0 ? ParcelableRequest.CREATOR.createFromParcel(parcel) : null, InterfaceC3069e.a.m14426u(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeStrongBinder(interfaceC3067cMo14429U != null ? interfaceC3067cMo14429U.asBinder() : null);
                return true;
            }
            if (i11 != 3) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString("anetwork.channel.aidl.RemoteNetwork");
                return true;
            }
            parcel.enforceInterface("anetwork.channel.aidl.RemoteNetwork");
            InterfaceC3065a interfaceC3065aMo14428G0 = mo14428G0(parcel.readInt() != 0 ? ParcelableRequest.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeStrongBinder(interfaceC3065aMo14428G0 != null ? interfaceC3065aMo14428G0.asBinder() : null);
            return true;
        }
    }

    /* renamed from: A1 */
    NetworkResponse mo14427A1(ParcelableRequest parcelableRequest);

    /* renamed from: G0 */
    InterfaceC3065a mo14428G0(ParcelableRequest parcelableRequest);

    /* renamed from: U */
    InterfaceC3067c mo14429U(ParcelableRequest parcelableRequest, InterfaceC3069e interfaceC3069e);
}
