package p763xz;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* renamed from: xz.o */
/* loaded from: classes5.dex */
public final class C23067o {

    /* renamed from: d */
    public static C23067o f68444d;

    /* renamed from: a */
    public final C23054b f68445a;

    /* renamed from: b */
    public GoogleSignInAccount f68446b;

    /* renamed from: c */
    public GoogleSignInOptions f68447c;

    public C23067o(Context context) {
        C23054b c23054bM73027b = C23054b.m73027b(context);
        this.f68445a = c23054bM73027b;
        this.f68446b = c23054bM73027b.m73030c();
        this.f68447c = c23054bM73027b.m73031d();
    }

    /* renamed from: a */
    public static synchronized C23067o m73045a(Context context) {
        return m73046d(context.getApplicationContext());
    }

    /* renamed from: d */
    public static synchronized C23067o m73046d(Context context) {
        C23067o c23067o = f68444d;
        if (c23067o != null) {
            return c23067o;
        }
        C23067o c23067o2 = new C23067o(context);
        f68444d = c23067o2;
        return c23067o2;
    }

    /* renamed from: b */
    public final synchronized void m73047b() {
        this.f68445a.m73029a();
        this.f68446b = null;
        this.f68447c = null;
    }

    /* renamed from: c */
    public final synchronized void m73048c(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.f68445a.m73033f(googleSignInAccount, googleSignInOptions);
        this.f68446b = googleSignInAccount;
        this.f68447c = googleSignInOptions;
    }
}
