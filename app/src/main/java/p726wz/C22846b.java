package p726wz;

import a00.C0013d;
import android.content.Context;
import b00.C3128a;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.AbstractC8909c;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import d00.AbstractC13907l;
import p537qz.AbstractC20558a;
import p763xz.AbstractC23066n;

/* renamed from: wz.b */
/* loaded from: classes5.dex */
public class C22846b extends AbstractC8909c {

    /* renamed from: l */
    public static final C22852h f67775l = new C22852h(null);

    /* renamed from: m */
    public static int f67776m = 1;

    public C22846b(Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, AbstractC20558a.f60542c, googleSignInOptions, new AbstractC8909c.a.C23692a().m34059b(new C3128a()).m34058a());
    }

    /* renamed from: A */
    public Task m72492A() {
        return AbstractC13907l.m49323b(AbstractC23066n.m73042b(m34041j(), m34050s(), m72494C() == 3));
    }

    /* renamed from: B */
    public Task m72493B() {
        return AbstractC13907l.m49323b(AbstractC23066n.m73043c(m34041j(), m34050s(), m72494C() == 3));
    }

    /* renamed from: C */
    public final synchronized int m72494C() {
        int i11;
        try {
            i11 = f67776m;
            if (i11 == 1) {
                Context contextM34050s = m34050s();
                C0013d c0013dM8p = C0013d.m8p();
                int iMo13j = c0013dM8p.mo13j(contextM34050s, 12451000);
                if (iMo13j == 0) {
                    i11 = 4;
                    f67776m = 4;
                } else if (c0013dM8p.mo9d(contextM34050s, iMo13j, null) != null || DynamiteModule.m34207a(contextM34050s, "com.google.android.gms.auth.api.fallback") == 0) {
                    i11 = 2;
                    f67776m = 2;
                } else {
                    i11 = 3;
                    f67776m = 3;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return i11;
    }
}
