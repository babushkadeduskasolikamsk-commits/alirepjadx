package p763xz;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.AbstractC8904a;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import n00.AbstractC19284r;
import p726wz.C22846b;

/* renamed from: xz.u */
/* loaded from: classes5.dex */
public final class BinderC23073u extends AbstractBinderC23068p {

    /* renamed from: a */
    public final Context f68448a;

    public BinderC23073u(Context context) {
        this.f68448a = context;
    }

    /* renamed from: B2 */
    public final void m73053B2() {
        if (AbstractC19284r.m61945a(this.f68448a, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException("Calling UID " + Binder.getCallingUid() + " is not Google Play services.");
    }

    @Override // p763xz.InterfaceC23069q
    /* renamed from: D */
    public final void mo73049D() {
        m73053B2();
        C23054b c23054bM73027b = C23054b.m73027b(this.f68448a);
        GoogleSignInAccount googleSignInAccountM73030c = c23054bM73027b.m73030c();
        GoogleSignInOptions googleSignInOptionsM73031d = GoogleSignInOptions.f28056l;
        if (googleSignInAccountM73030c != null) {
            googleSignInOptionsM73031d = c23054bM73027b.m73031d();
        }
        C22846b c22846bM33967a = AbstractC8904a.m33967a(this.f68448a, googleSignInOptionsM73031d);
        if (googleSignInAccountM73030c != null) {
            c22846bM33967a.m72492A();
        } else {
            c22846bM33967a.m72493B();
        }
    }

    @Override // p763xz.InterfaceC23069q
    /* renamed from: s */
    public final void mo73050s() {
        m73053B2();
        C23067o.m73045a(this.f68448a).m73047b();
    }
}
