package p763xz;

import android.os.Parcel;
import w00.AbstractBinderC22611b;

/* renamed from: xz.p */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC23068p extends AbstractBinderC22611b implements InterfaceC23069q {
    public AbstractBinderC23068p() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // w00.AbstractBinderC22611b
    /* renamed from: u */
    public final boolean mo72008u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 == 1) {
            mo73049D();
        } else {
            if (i11 != 2) {
                return false;
            }
            mo73050s();
        }
        return true;
    }
}
