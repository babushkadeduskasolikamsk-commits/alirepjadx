package r20;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: r20.d */
/* loaded from: classes5.dex */
public final class C20628d extends AbstractC20625a implements InterfaceC20630f {
    public C20628d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // r20.InterfaceC20630f
    /* renamed from: X1 */
    public final void mo66019X1(String str, Bundle bundle, InterfaceC20632h interfaceC20632h) {
        Parcel parcelM66013u = m66013u();
        parcelM66013u.writeString(str);
        AbstractC20627c.m66017c(parcelM66013u, bundle);
        AbstractC20627c.m66018d(parcelM66013u, interfaceC20632h);
        m66012B2(2, parcelM66013u);
    }
}
