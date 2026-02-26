package v20;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: v20.l */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC22346l extends AbstractBinderC22339e implements InterfaceC22347m {
    public AbstractBinderC22346l() {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
    }

    @Override // v20.AbstractBinderC22339e
    /* renamed from: u */
    public final boolean mo71241u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 != 2) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC22340f.m71242a(parcel, Bundle.CREATOR);
        AbstractC22340f.m71243b(parcel);
        mo64322W(bundle);
        return true;
    }
}
