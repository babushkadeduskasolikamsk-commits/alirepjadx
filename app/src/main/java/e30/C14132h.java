package e30;

import com.google.crypto.tink.internal.TinkBugException;
import e30.C14139o;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;
import x20.AbstractC22883f;
import x20.C22896s;

/* renamed from: e30.h */
/* loaded from: classes.dex */
public final class C14132h {

    /* renamed from: b */
    public static final C14132h f41798b = new C14132h();

    /* renamed from: a */
    public final AtomicReference f41799a = new AtomicReference(new C14139o.b().m50054e());

    /* renamed from: a */
    public static C14132h m50024a() {
        return f41798b;
    }

    /* renamed from: b */
    public AbstractC22883f m50025b(InterfaceC14138n interfaceC14138n, C22896s c22896s) {
        return ((C14139o) this.f41799a.get()).m50049e(interfaceC14138n, c22896s);
    }

    /* renamed from: c */
    public AbstractC22883f m50026c(C14136l c14136l, C22896s c22896s) {
        if (c22896s == null) {
            throw new NullPointerException("access cannot be null");
        }
        try {
            try {
                return m50025b(c14136l, c22896s);
            } catch (GeneralSecurityException unused) {
                return new C14129e(c14136l, c22896s);
            }
        } catch (GeneralSecurityException e11) {
            throw new TinkBugException("Creating a LegacyProtoKey failed", e11);
        }
    }

    /* renamed from: d */
    public synchronized void m50027d(AbstractC14126b abstractC14126b) {
        this.f41799a.set(new C14139o.b((C14139o) this.f41799a.get()).m50055f(abstractC14126b).m50054e());
    }

    /* renamed from: e */
    public synchronized void m50028e(AbstractC14127c abstractC14127c) {
        this.f41799a.set(new C14139o.b((C14139o) this.f41799a.get()).m50056g(abstractC14127c).m50054e());
    }

    /* renamed from: f */
    public synchronized void m50029f(AbstractC14133i abstractC14133i) {
        this.f41799a.set(new C14139o.b((C14139o) this.f41799a.get()).m50057h(abstractC14133i).m50054e());
    }

    /* renamed from: g */
    public synchronized void m50030g(AbstractC14134j abstractC14134j) {
        this.f41799a.set(new C14139o.b((C14139o) this.f41799a.get()).m50058i(abstractC14134j).m50054e());
    }
}
