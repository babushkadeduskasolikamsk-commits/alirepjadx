package v00;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: v00.d */
/* loaded from: classes.dex */
public final class C22319d extends AbstractC22316a implements InterfaceC22321f {
    public C22319d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // v00.InterfaceC22321f
    /* renamed from: c */
    public final String mo71205c() {
        Parcel parcelM71202B2 = m71202B2(1, m71203u());
        String string = parcelM71202B2.readString();
        parcelM71202B2.recycle();
        return string;
    }

    @Override // v00.InterfaceC22321f
    /* renamed from: d */
    public final boolean mo71206d() {
        Parcel parcelM71202B2 = m71202B2(6, m71203u());
        boolean zM71204a = AbstractC22318c.m71204a(parcelM71202B2);
        parcelM71202B2.recycle();
        return zM71204a;
    }

    @Override // v00.InterfaceC22321f
    /* renamed from: y */
    public final boolean mo71207y(boolean z11) {
        Parcel parcelM71203u = m71203u();
        int i11 = AbstractC22318c.f66367a;
        parcelM71203u.writeInt(1);
        Parcel parcelM71202B2 = m71202B2(2, parcelM71203u);
        boolean zM71204a = AbstractC22318c.m71204a(parcelM71202B2);
        parcelM71202B2.recycle();
        return zM71204a;
    }
}
