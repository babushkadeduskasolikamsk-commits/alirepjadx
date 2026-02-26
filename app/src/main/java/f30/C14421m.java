package f30;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.C11781c;
import com.google.crypto.tink.proto.OutputPrefixType;
import e30.AbstractC14130f;
import e30.C14131g;
import h30.C15031c;
import h30.InterfaceC15030b;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import k30.AbstractC17660f;
import l30.C18849a;
import x20.InterfaceC22893p;
import x20.InterfaceC22895r;

/* renamed from: f30.m */
/* loaded from: classes.dex */
public class C14421m implements InterfaceC22895r {

    /* renamed from: a */
    public static final Logger f42669a = Logger.getLogger(C14421m.class.getName());

    /* renamed from: b */
    public static final byte[] f42670b = {0};

    /* renamed from: f30.m$b */
    /* loaded from: classes5.dex */
    public static class b implements InterfaceC22893p {

        /* renamed from: a */
        public final C11781c f42671a;

        /* renamed from: b */
        public final InterfaceC15030b.a f42672b;

        /* renamed from: c */
        public final InterfaceC15030b.a f42673c;

        @Override // x20.InterfaceC22893p
        /* renamed from: a */
        public void mo50824a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                this.f42673c.mo50020b();
                throw new GeneralSecurityException("tag too short");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            for (C11781c.c cVar : this.f42671a.m41964f(bArrCopyOf)) {
                try {
                    ((InterfaceC22893p) cVar.m41978f()).mo50824a(bArrCopyOfRange, cVar.m41976d().equals(OutputPrefixType.LEGACY) ? AbstractC17660f.m57549a(bArr2, C14421m.f42670b) : bArr2);
                    this.f42673c.mo50019a(cVar.m41975c(), r3.length);
                    return;
                } catch (GeneralSecurityException e11) {
                    C14421m.f42669a.info("tag prefix matches a key, but cannot verify: " + e11);
                }
            }
            for (C11781c.c cVar2 : this.f42671a.m41966h()) {
                try {
                    ((InterfaceC22893p) cVar2.m41978f()).mo50824a(bArr, bArr2);
                    this.f42673c.mo50019a(cVar2.m41975c(), bArr2.length);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f42673c.mo50020b();
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // x20.InterfaceC22893p
        /* renamed from: b */
        public byte[] mo50825b(byte[] bArr) throws GeneralSecurityException {
            if (this.f42671a.m41963e().m41976d().equals(OutputPrefixType.LEGACY)) {
                bArr = AbstractC17660f.m57549a(bArr, C14421m.f42670b);
            }
            try {
                byte[] bArrM57549a = AbstractC17660f.m57549a(this.f42671a.m41963e().m41973a(), ((InterfaceC22893p) this.f42671a.m41963e().m41978f()).mo50825b(bArr));
                this.f42672b.mo50019a(this.f42671a.m41963e().m41975c(), bArr.length);
                return bArrM57549a;
            } catch (GeneralSecurityException e11) {
                this.f42672b.mo50020b();
                throw e11;
            }
        }

        public b(C11781c c11781c) {
            this.f42671a = c11781c;
            if (!c11781c.m41967i()) {
                InterfaceC15030b.a aVar = AbstractC14130f.f41793a;
                this.f42672b = aVar;
                this.f42673c = aVar;
            } else {
                InterfaceC15030b interfaceC15030bM50022a = C14131g.m50021b().m50022a();
                C15031c c15031cM50017a = AbstractC14130f.m50017a(c11781c);
                this.f42672b = interfaceC15030bM50022a.mo50023a(c15031cM50017a, "mac", "compute");
                this.f42673c = interfaceC15030bM50022a.mo50023a(c15031cM50017a, "mac", "verify");
            }
        }
    }

    /* renamed from: f */
    public static void m50821f() {
        AbstractC11786d.m41997m(new C14421m());
    }

    @Override // x20.InterfaceC22895r
    /* renamed from: b */
    public Class mo15678b() {
        return InterfaceC22893p.class;
    }

    @Override // x20.InterfaceC22895r
    /* renamed from: c */
    public Class mo15679c() {
        return InterfaceC22893p.class;
    }

    /* renamed from: g */
    public final void m50822g(C11781c c11781c) throws GeneralSecurityException {
        Iterator it = c11781c.m41961c().iterator();
        while (it.hasNext()) {
            for (C11781c.c cVar : (List) it.next()) {
                if (cVar.m41974b() instanceof AbstractC14419k) {
                    AbstractC14419k abstractC14419k = (AbstractC14419k) cVar.m41974b();
                    C18849a c18849aM60574a = C18849a.m60574a(cVar.m41973a());
                    if (!c18849aM60574a.equals(abstractC14419k.mo50779b())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + abstractC14419k.mo50780c() + " has wrong output prefix (" + abstractC14419k.mo50779b() + ") instead of (" + c18849aM60574a + ")");
                    }
                }
            }
        }
    }

    @Override // x20.InterfaceC22895r
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public InterfaceC22893p mo15677a(C11781c c11781c) throws GeneralSecurityException {
        m50822g(c11781c);
        return new b(c11781c);
    }
}
