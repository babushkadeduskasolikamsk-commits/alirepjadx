package y20;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.C11781c;
import e30.AbstractC14130f;
import e30.C14131g;
import h30.C15031c;
import h30.InterfaceC15030b;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;
import k30.AbstractC17660f;
import x20.InterfaceC22878a;
import x20.InterfaceC22895r;

/* renamed from: y20.b */
/* loaded from: classes.dex */
public class C23112b implements InterfaceC22895r {

    /* renamed from: a */
    public static final Logger f68549a = Logger.getLogger(C23112b.class.getName());

    /* renamed from: y20.b$b */
    public static class b implements InterfaceC22878a {

        /* renamed from: a */
        public final C11781c f68550a;

        /* renamed from: b */
        public final InterfaceC15030b.a f68551b;

        /* renamed from: c */
        public final InterfaceC15030b.a f68552c;

        @Override // x20.InterfaceC22878a
        /* renamed from: a */
        public byte[] mo377a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrM57549a = AbstractC17660f.m57549a(this.f68550a.m41963e().m41973a(), ((InterfaceC22878a) this.f68550a.m41963e().m41978f()).mo377a(bArr, bArr2));
                this.f68551b.mo50019a(this.f68550a.m41963e().m41975c(), bArr.length);
                return bArrM57549a;
            } catch (GeneralSecurityException e11) {
                this.f68551b.mo50020b();
                throw e11;
            }
        }

        @Override // x20.InterfaceC22878a
        /* renamed from: b */
        public byte[] mo378b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (C11781c.c cVar : this.f68550a.m41964f(bArrCopyOf)) {
                    try {
                        byte[] bArrMo378b = ((InterfaceC22878a) cVar.m41978f()).mo378b(bArrCopyOfRange, bArr2);
                        this.f68552c.mo50019a(cVar.m41975c(), bArrCopyOfRange.length);
                        return bArrMo378b;
                    } catch (GeneralSecurityException e11) {
                        C23112b.f68549a.info("ciphertext prefix matches a key, but cannot decrypt: " + e11);
                    }
                }
            }
            for (C11781c.c cVar2 : this.f68550a.m41966h()) {
                try {
                    byte[] bArrMo378b2 = ((InterfaceC22878a) cVar2.m41978f()).mo378b(bArr, bArr2);
                    this.f68552c.mo50019a(cVar2.m41975c(), bArr.length);
                    return bArrMo378b2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f68552c.mo50020b();
            throw new GeneralSecurityException("decryption failed");
        }

        public b(C11781c c11781c) {
            this.f68550a = c11781c;
            if (!c11781c.m41967i()) {
                InterfaceC15030b.a aVar = AbstractC14130f.f41793a;
                this.f68551b = aVar;
                this.f68552c = aVar;
            } else {
                InterfaceC15030b interfaceC15030bM50022a = C14131g.m50021b().m50022a();
                C15031c c15031cM50017a = AbstractC14130f.m50017a(c11781c);
                this.f68551b = interfaceC15030bM50022a.mo50023a(c15031cM50017a, "aead", "encrypt");
                this.f68552c = interfaceC15030bM50022a.mo50023a(c15031cM50017a, "aead", "decrypt");
            }
        }
    }

    /* renamed from: e */
    public static void m73115e() {
        AbstractC11786d.m41997m(new C23112b());
    }

    @Override // x20.InterfaceC22895r
    /* renamed from: b */
    public Class mo15678b() {
        return InterfaceC22878a.class;
    }

    @Override // x20.InterfaceC22895r
    /* renamed from: c */
    public Class mo15679c() {
        return InterfaceC22878a.class;
    }

    @Override // x20.InterfaceC22895r
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC22878a mo15677a(C11781c c11781c) {
        return new b(c11781c);
    }
}
