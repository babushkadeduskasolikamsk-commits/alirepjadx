package d00;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.common.AbstractC9114a;
import q00.InterfaceC20340a;

/* renamed from: d00.n1 */
/* loaded from: classes.dex */
public final class C13915n1 extends AbstractC9114a implements InterfaceC13921p1 {
    public C13915n1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // d00.InterfaceC13921p1
    /* renamed from: d */
    public final InterfaceC20340a mo80d() {
        Parcel parcelM34618u = m34618u(1, m34617B2());
        InterfaceC20340a interfaceC20340aM65071B2 = InterfaceC20340a.a.m65071B2(parcelM34618u.readStrongBinder());
        parcelM34618u.recycle();
        return interfaceC20340aM65071B2;
    }

    @Override // d00.InterfaceC13921p1
    /* renamed from: e */
    public final int mo81e() {
        Parcel parcelM34618u = m34618u(2, m34617B2());
        int i11 = parcelM34618u.readInt();
        parcelM34618u.recycle();
        return i11;
    }
}
