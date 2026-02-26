package c30;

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
import x20.InterfaceC22881d;
import x20.InterfaceC22895r;

/* renamed from: c30.c */
/* loaded from: classes.dex */
public class C3590c implements InterfaceC22895r {

    /* renamed from: a */
    public static final Logger f12348a = Logger.getLogger(C3590c.class.getName());

    /* renamed from: c30.c$a */
    public static class a implements InterfaceC22881d {

        /* renamed from: a */
        public final C11781c f12349a;

        /* renamed from: b */
        public final InterfaceC15030b.a f12350b;

        /* renamed from: c */
        public final InterfaceC15030b.a f12351c;

        public a(C11781c c11781c) {
            this.f12349a = c11781c;
            if (!c11781c.m41967i()) {
                InterfaceC15030b.a aVar = AbstractC14130f.f41793a;
                this.f12350b = aVar;
                this.f12351c = aVar;
            } else {
                InterfaceC15030b interfaceC15030bM50022a = C14131g.m50021b().m50022a();
                C15031c c15031cM50017a = AbstractC14130f.m50017a(c11781c);
                this.f12350b = interfaceC15030bM50022a.mo50023a(c15031cM50017a, "daead", "encrypt");
                this.f12351c = interfaceC15030bM50022a.mo50023a(c15031cM50017a, "daead", "decrypt");
            }
        }

        @Override // x20.InterfaceC22881d
        /* renamed from: a */
        public byte[] mo15681a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrM57549a = AbstractC17660f.m57549a(this.f12349a.m41963e().m41973a(), ((InterfaceC22881d) this.f12349a.m41963e().m41978f()).mo15681a(bArr, bArr2));
                this.f12350b.mo50019a(this.f12349a.m41963e().m41975c(), bArr.length);
                return bArrM57549a;
            } catch (GeneralSecurityException e11) {
                this.f12350b.mo50020b();
                throw e11;
            }
        }

        @Override // x20.InterfaceC22881d
        /* renamed from: b */
        public byte[] mo15682b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (C11781c.c cVar : this.f12349a.m41964f(bArrCopyOf)) {
                    try {
                        byte[] bArrMo15682b = ((InterfaceC22881d) cVar.m41978f()).mo15682b(bArrCopyOfRange, bArr2);
                        this.f12351c.mo50019a(cVar.m41975c(), bArrCopyOfRange.length);
                        return bArrMo15682b;
                    } catch (GeneralSecurityException e11) {
                        C3590c.f12348a.info("ciphertext prefix matches a key, but cannot decrypt: " + e11);
                    }
                }
            }
            for (C11781c.c cVar2 : this.f12349a.m41966h()) {
                try {
                    byte[] bArrMo15682b2 = ((InterfaceC22881d) cVar2.m41978f()).mo15682b(bArr, bArr2);
                    this.f12351c.mo50019a(cVar2.m41975c(), bArr.length);
                    return bArrMo15682b2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f12351c.mo50020b();
            throw new GeneralSecurityException("decryption failed");
        }
    }

    /* renamed from: e */
    public static void m15676e() {
        AbstractC11786d.m41997m(new C3590c());
    }

    @Override // x20.InterfaceC22895r
    /* renamed from: b */
    public Class mo15678b() {
        return InterfaceC22881d.class;
    }

    @Override // x20.InterfaceC22895r
    /* renamed from: c */
    public Class mo15679c() {
        return InterfaceC22881d.class;
    }

    @Override // x20.InterfaceC22895r
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC22881d mo15677a(C11781c c11781c) {
        return new a(c11781c);
    }
}
