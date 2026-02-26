package r00;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.common.AbstractC9114a;
import com.google.android.gms.internal.common.AbstractC9124k;
import q00.InterfaceC20340a;

/* renamed from: r00.h */
/* loaded from: classes5.dex */
public final class C20586h extends AbstractC9114a implements IInterface {
    public C20586h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    /* renamed from: C2 */
    public final InterfaceC20340a m65792C2(InterfaceC20340a interfaceC20340a, String str, int i11) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a);
        parcelM34617B2.writeString(str);
        parcelM34617B2.writeInt(i11);
        Parcel parcelM34618u = m34618u(2, parcelM34617B2);
        InterfaceC20340a interfaceC20340aM65071B2 = InterfaceC20340a.a.m65071B2(parcelM34618u.readStrongBinder());
        parcelM34618u.recycle();
        return interfaceC20340aM65071B2;
    }

    /* renamed from: D2 */
    public final int m65793D2(InterfaceC20340a interfaceC20340a, String str, boolean z11) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a);
        parcelM34617B2.writeString(str);
        parcelM34617B2.writeInt(z11 ? 1 : 0);
        Parcel parcelM34618u = m34618u(3, parcelM34617B2);
        int i11 = parcelM34618u.readInt();
        parcelM34618u.recycle();
        return i11;
    }

    /* renamed from: E2 */
    public final InterfaceC20340a m65794E2(InterfaceC20340a interfaceC20340a, String str, int i11) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a);
        parcelM34617B2.writeString(str);
        parcelM34617B2.writeInt(i11);
        Parcel parcelM34618u = m34618u(4, parcelM34617B2);
        InterfaceC20340a interfaceC20340aM65071B2 = InterfaceC20340a.a.m65071B2(parcelM34618u.readStrongBinder());
        parcelM34618u.recycle();
        return interfaceC20340aM65071B2;
    }

    /* renamed from: F2 */
    public final int m65795F2(InterfaceC20340a interfaceC20340a, String str, boolean z11) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a);
        parcelM34617B2.writeString(str);
        parcelM34617B2.writeInt(z11 ? 1 : 0);
        Parcel parcelM34618u = m34618u(5, parcelM34617B2);
        int i11 = parcelM34618u.readInt();
        parcelM34618u.recycle();
        return i11;
    }

    /* renamed from: G2 */
    public final int m65796G2() {
        Parcel parcelM34618u = m34618u(6, m34617B2());
        int i11 = parcelM34618u.readInt();
        parcelM34618u.recycle();
        return i11;
    }

    /* renamed from: H2 */
    public final InterfaceC20340a m65797H2(InterfaceC20340a interfaceC20340a, String str, boolean z11, long j11) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a);
        parcelM34617B2.writeString(str);
        parcelM34617B2.writeInt(z11 ? 1 : 0);
        parcelM34617B2.writeLong(j11);
        Parcel parcelM34618u = m34618u(7, parcelM34617B2);
        InterfaceC20340a interfaceC20340aM65071B2 = InterfaceC20340a.a.m65071B2(parcelM34618u.readStrongBinder());
        parcelM34618u.recycle();
        return interfaceC20340aM65071B2;
    }

    /* renamed from: I2 */
    public final InterfaceC20340a m65798I2(InterfaceC20340a interfaceC20340a, String str, int i11, InterfaceC20340a interfaceC20340a2) {
        Parcel parcelM34617B2 = m34617B2();
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a);
        parcelM34617B2.writeString(str);
        parcelM34617B2.writeInt(i11);
        AbstractC9124k.m34629d(parcelM34617B2, interfaceC20340a2);
        Parcel parcelM34618u = m34618u(8, parcelM34617B2);
        InterfaceC20340a interfaceC20340aM65071B2 = InterfaceC20340a.a.m65071B2(parcelM34618u.readStrongBinder());
        parcelM34618u.recycle();
        return interfaceC20340aM65071B2;
    }
}
