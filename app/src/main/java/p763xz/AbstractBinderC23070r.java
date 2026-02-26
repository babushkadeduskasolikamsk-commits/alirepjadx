package p763xz;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import w00.AbstractBinderC22611b;
import w00.AbstractC22613d;

/* renamed from: xz.r */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC23070r extends AbstractBinderC22611b implements InterfaceC23071s {
    public AbstractBinderC23070r() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // w00.AbstractBinderC22611b
    /* renamed from: u */
    public final boolean mo72008u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        switch (i11) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) AbstractC22613d.m72010a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) AbstractC22613d.m72010a(parcel, Status.CREATOR);
                AbstractC22613d.m72011b(parcel);
                mo73038a0(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) AbstractC22613d.m72010a(parcel, Status.CREATOR);
                AbstractC22613d.m72011b(parcel);
                mo73037R1(status2);
                break;
            case 103:
                Status status3 = (Status) AbstractC22613d.m72010a(parcel, Status.CREATOR);
                AbstractC22613d.m72011b(parcel);
                mo73036C1(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
