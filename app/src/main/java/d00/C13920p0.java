package d00;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.GetServiceRequest;

/* renamed from: d00.p0 */
/* loaded from: classes.dex */
public final class C13920p0 implements InterfaceC13898i {

    /* renamed from: a */
    public final IBinder f41348a;

    public C13920p0(IBinder iBinder) {
        this.f41348a = iBinder;
    }

    @Override // d00.InterfaceC13898i
    /* renamed from: C0 */
    public final void mo49299C0(InterfaceC13895h interfaceC13895h, GetServiceRequest getServiceRequest) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(interfaceC13895h != null ? interfaceC13895h.asBinder() : null);
            if (getServiceRequest != null) {
                parcelObtain.writeInt(1);
                C13894g1.m49291a(getServiceRequest, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f41348a.transact(46, parcelObtain, parcelObtain2, 0);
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
    public final IBinder asBinder() {
        return this.f41348a;
    }
}
