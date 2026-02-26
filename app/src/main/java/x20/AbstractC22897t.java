package x20;

import com.adjust.sdk.Constants;
import com.google.crypto.tink.proto.C11817a;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import j30.C17428z;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* renamed from: x20.t */
/* loaded from: classes.dex */
public abstract class AbstractC22897t {

    /* renamed from: a */
    public static final Charset f67807a = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public static C17428z.c m72549a(C11817a.c cVar) {
        return (C17428z.c) C17428z.c.m56949N().m56956B(cVar.m42040M().m42007N()).m56955A(cVar.m42043P()).m56958z(cVar.m42042O()).m56957y(cVar.m42041N()).m42182m();
    }

    /* renamed from: b */
    public static C17428z m72550b(C11817a c11817a) {
        C17428z.b bVarM56943z = C17428z.m56937N().m56943z(c11817a.m42026P());
        Iterator it = c11817a.m42025O().iterator();
        while (it.hasNext()) {
            bVarM56943z.m56942y(m72549a((C11817a.c) it.next()));
        }
        return (C17428z) bVarM56943z.m42182m();
    }

    /* renamed from: c */
    public static void m72551c(C11817a.c cVar) throws GeneralSecurityException {
        if (!cVar.m42044Q()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.m42041N())));
        }
        if (cVar.m42042O() == OutputPrefixType.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.m42041N())));
        }
        if (cVar.m42043P() == KeyStatusType.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.m42041N())));
        }
    }

    /* renamed from: d */
    public static void m72552d(C11817a c11817a) throws GeneralSecurityException {
        int iM42026P = c11817a.m42026P();
        int i11 = 0;
        boolean z11 = false;
        boolean z12 = true;
        for (C11817a.c cVar : c11817a.m42025O()) {
            if (cVar.m42043P() == KeyStatusType.ENABLED) {
                m72551c(cVar);
                if (cVar.m42041N() == iM42026P) {
                    if (z11) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z11 = true;
                }
                if (cVar.m42040M().m42006M() != KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC) {
                    z12 = false;
                }
                i11++;
            }
        }
        if (i11 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z11 && !z12) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
