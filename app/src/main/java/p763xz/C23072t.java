package p763xz;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import w00.AbstractC22610a;
import w00.AbstractC22613d;

/* renamed from: xz.t */
/* loaded from: classes5.dex */
public final class C23072t extends AbstractC22610a implements IInterface {
    public C23072t(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    /* renamed from: C2 */
    public final void m73051C2(InterfaceC23071s interfaceC23071s, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelM72007u = m72007u();
        AbstractC22613d.m72013d(parcelM72007u, interfaceC23071s);
        AbstractC22613d.m72012c(parcelM72007u, googleSignInOptions);
        m72006B2(103, parcelM72007u);
    }

    /* renamed from: D2 */
    public final void m73052D2(InterfaceC23071s interfaceC23071s, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelM72007u = m72007u();
        AbstractC22613d.m72013d(parcelM72007u, interfaceC23071s);
        AbstractC22613d.m72012c(parcelM72007u, googleSignInOptions);
        m72006B2(102, parcelM72007u);
    }
}
