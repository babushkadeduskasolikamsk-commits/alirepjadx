package com.google.crypto.tink;

import com.google.crypto.tink.proto.C11817a;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import e30.AbstractC14140p;
import j30.C17426x;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* renamed from: com.google.crypto.tink.b */
/* loaded from: classes.dex */
public final class C11780b {

    /* renamed from: a */
    public final C11817a.b f35765a;

    public C11780b(C11817a.b bVar) {
        this.f35765a = bVar;
    }

    /* renamed from: i */
    public static C11780b m41948i() {
        return new C11780b(C11817a.m42019Q());
    }

    /* renamed from: j */
    public static C11780b m41949j(C11779a c11779a) {
        return new C11780b((C11817a.b) c11779a.m41942f().toBuilder());
    }

    /* renamed from: a */
    public synchronized C11780b m41950a(KeyTemplate keyTemplate) {
        m41951b(keyTemplate.m41934b(), false);
        return this;
    }

    /* renamed from: b */
    public synchronized int m41951b(C17426x c17426x, boolean z11) {
        C11817a.c cVarM41955f;
        try {
            cVarM41955f = m41955f(c17426x);
            this.f35765a.m42031y(cVarM41955f);
            if (z11) {
                this.f35765a.m42030C(cVarM41955f.m42041N());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return cVarM41955f.m42041N();
    }

    /* renamed from: c */
    public final synchronized C11817a.c m41952c(KeyData keyData, OutputPrefixType outputPrefixType) {
        int iM41956g;
        iM41956g = m41956g();
        if (outputPrefixType == OutputPrefixType.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        return (C11817a.c) C11817a.c.m42038R().m42050y(keyData).m42051z(iM41956g).m42049B(KeyStatusType.ENABLED).m42048A(outputPrefixType).m42182m();
    }

    /* renamed from: d */
    public synchronized C11779a m41953d() {
        return C11779a.m41939e((C11817a) this.f35765a.m42182m());
    }

    /* renamed from: e */
    public final synchronized boolean m41954e(int i11) {
        Iterator it = this.f35765a.m42029B().iterator();
        while (it.hasNext()) {
            if (((C11817a.c) it.next()).m42041N() == i11) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final synchronized C11817a.c m41955f(C17426x c17426x) {
        return m41952c(AbstractC11786d.m41994j(c17426x), c17426x.m56926M());
    }

    /* renamed from: g */
    public final synchronized int m41956g() {
        int iM50060b;
        iM50060b = AbstractC14140p.m50060b();
        while (m41954e(iM50060b)) {
            iM50060b = AbstractC14140p.m50060b();
        }
        return iM50060b;
    }

    /* renamed from: h */
    public synchronized C11780b m41957h(int i11) {
        for (int i12 = 0; i12 < this.f35765a.m42028A(); i12++) {
            C11817a.c cVarM42032z = this.f35765a.m42032z(i12);
            if (cVarM42032z.m42041N() == i11) {
                if (!cVarM42032z.m42043P().equals(KeyStatusType.ENABLED)) {
                    throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + i11);
                }
                this.f35765a.m42030C(i11);
            }
        }
        throw new GeneralSecurityException("key not found: " + i11);
        return this;
    }
}
