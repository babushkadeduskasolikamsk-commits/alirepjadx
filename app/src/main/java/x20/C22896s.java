package x20;

import java.security.GeneralSecurityException;

/* renamed from: x20.s */
/* loaded from: classes.dex */
public final class C22896s {

    /* renamed from: a */
    public static final C22896s f67806a = new C22896s();

    /* renamed from: a */
    public static C22896s m72547a() {
        return f67806a;
    }

    /* renamed from: b */
    public static C22896s m72548b(C22896s c22896s) throws GeneralSecurityException {
        if (c22896s != null) {
            return c22896s;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
