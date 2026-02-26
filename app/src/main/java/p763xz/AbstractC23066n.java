package p763xz;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import b00.C3150f;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.api.AbstractC8912f;
import com.google.android.gms.common.api.AbstractC8913g;
import com.google.android.gms.common.api.Status;
import g00.C14674a;
import java.util.Iterator;

/* renamed from: xz.n */
/* loaded from: classes5.dex */
public abstract class AbstractC23066n {

    /* renamed from: a */
    public static final C14674a f68443a = new C14674a("GoogleSignInCommon", new String[0]);

    /* renamed from: a */
    public static Intent m73041a(Context context, GoogleSignInOptions googleSignInOptions) {
        f68443a.m51756a("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), googleSignInOptions);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("config", signInConfiguration);
        intent.putExtra("config", bundle);
        return intent;
    }

    /* renamed from: b */
    public static AbstractC8912f m73042b(AbstractC8910d abstractC8910d, Context context, boolean z11) {
        f68443a.m51756a("Revoking access", new Object[0]);
        String strM73032e = C23054b.m73027b(context).m73032e();
        m73044d(context);
        return z11 ? RunnableC23057e.m73039a(strM73032e) : abstractC8910d.mo14732g(new C23064l(abstractC8910d));
    }

    /* renamed from: c */
    public static AbstractC8912f m73043c(AbstractC8910d abstractC8910d, Context context, boolean z11) {
        f68443a.m51756a("Signing out", new Object[0]);
        m73044d(context);
        return z11 ? AbstractC8913g.m34070b(Status.f28133f, abstractC8910d) : abstractC8910d.mo14732g(new C23062j(abstractC8910d));
    }

    /* renamed from: d */
    public static void m73044d(Context context) {
        C23067o.m73045a(context).m73047b();
        Iterator it = AbstractC8910d.m34060h().iterator();
        while (it.hasNext()) {
            ((AbstractC8910d) it.next()).mo14823k();
        }
        C3150f.m14672a();
    }
}
