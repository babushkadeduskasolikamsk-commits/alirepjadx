package r00;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.common.AbstractC9114a;
import com.google.android.gms.internal.common.AbstractC9124k;
import q00.InterfaceC20340a;

/* renamed from: r00.i */
/* loaded from: classes5.dex */
public final class C20587i extends AbstractC9114a implements IInterface {
    public C20587i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    /* renamed from: C2 */
    public final InterfaceC20340a m65799C2(InterfaceC20340a interfaceC20340a, String str, int i11, InterfaceC20340a interfaceC20340a2) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a);
        parcelM34617B2.writeString(str);
        parcelM34617B2.writeInt(i11);
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a2);
        Parcel parcelM34618u = m34618u(2, parcelM34617B2);
        InterfaceC20340a interfaceC20340aM65071B2 = InterfaceC20340a.a.m65071B2(parcelM34618u.readStrongBinder());
        parcelM34618u.recycle();
        return interfaceC20340aM65071B2;
    }

    /* renamed from: D2 */
    public final InterfaceC20340a m65800D2(InterfaceC20340a interfaceC20340a, String str, int i11, InterfaceC20340a interfaceC20340a2) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a);
        parcelM34617B2.writeString(str);
        parcelM34617B2.writeInt(i11);
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a2);
        Parcel parcelM34618u = m34618u(3, parcelM34617B2);
        InterfaceC20340a interfaceC20340aM65071B2 = InterfaceC20340a.a.m65071B2(parcelM34618u.readStrongBinder());
        parcelM34618u.recycle();
        return interfaceC20340aM65071B2;
    }
}
