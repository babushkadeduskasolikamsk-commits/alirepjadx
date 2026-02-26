package r20;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: r20.g */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC20631g extends AbstractBinderC20626b implements InterfaceC20632h {
    public AbstractBinderC20631g() {
        super("com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    @Override // r20.AbstractBinderC20626b
    /* renamed from: u */
    public final boolean mo66014u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 != 2) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC20627c.m66015a(parcel, Bundle.CREATOR);
        AbstractC20627c.m66016b(parcel);
        mo40429a(bundle);
        return true;
    }
}
