package n20;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: n20.l */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC19354l extends AbstractBinderC19349g implements InterfaceC19355m {
    public AbstractBinderC19354l() {
        super("com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
    }

    @Override // n20.AbstractBinderC19349g
    /* renamed from: u */
    public final boolean mo62088u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 == 2) {
            Bundle bundle = (Bundle) AbstractC19350h.m62089a(parcel, Bundle.CREATOR);
            AbstractC19350h.m62090b(parcel);
            mo40407I1(bundle);
            return true;
        }
        if (i11 != 3) {
            return false;
        }
        Bundle bundle2 = (Bundle) AbstractC19350h.m62089a(parcel, Bundle.CREATOR);
        AbstractC19350h.m62090b(parcel);
        mo40408a(bundle2);
        return true;
    }
}
