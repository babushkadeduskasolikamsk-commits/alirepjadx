package k30;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import k30.InterfaceC17664j;

/* renamed from: k30.i */
/* loaded from: classes.dex */
public final class C17663i {

    /* renamed from: b */
    public static final Logger f52465b = Logger.getLogger(C17663i.class.getName());

    /* renamed from: c */
    public static final List f52466c;

    /* renamed from: d */
    public static final boolean f52467d;

    /* renamed from: e */
    public static final C17663i f52468e;

    /* renamed from: f */
    public static final C17663i f52469f;

    /* renamed from: g */
    public static final C17663i f52470g;

    /* renamed from: h */
    public static final C17663i f52471h;

    /* renamed from: i */
    public static final C17663i f52472i;

    /* renamed from: j */
    public static final C17663i f52473j;

    /* renamed from: k */
    public static final C17663i f52474k;

    /* renamed from: a */
    public final InterfaceC17664j f52475a;

    static {
        if (TinkFipsUtil.m41983c()) {
            f52466c = m57555b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt");
            f52467d = false;
        } else if (AbstractC17671q.m57577b()) {
            f52466c = m57555b("GmsCore_OpenSSL", "AndroidOpenSSL");
            f52467d = true;
        } else {
            f52466c = new ArrayList();
            f52467d = true;
        }
        f52468e = new C17663i(new InterfaceC17664j.a());
        f52469f = new C17663i(new InterfaceC17664j.e());
        f52470g = new C17663i(new InterfaceC17664j.g());
        f52471h = new C17663i(new InterfaceC17664j.f());
        f52472i = new C17663i(new InterfaceC17664j.b());
        f52473j = new C17663i(new InterfaceC17664j.d());
        f52474k = new C17663i(new InterfaceC17664j.c());
    }

    public C17663i(InterfaceC17664j interfaceC17664j) {
        this.f52475a = interfaceC17664j;
    }

    /* renamed from: b */
    public static List m57555b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            } else {
                f52465b.info(String.format("Provider %s not available", str));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public Object m57556a(String str) throws GeneralSecurityException {
        Iterator it = f52466c.iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return this.f52475a.mo57557a(str, (Provider) it.next());
            } catch (Exception e11) {
                if (exc == null) {
                    exc = e11;
                }
            }
        }
        if (f52467d) {
            return this.f52475a.mo57557a(str, null);
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }
}
