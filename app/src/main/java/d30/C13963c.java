package d30;

import android.os.Build;
import androidx.security.crypto.AbstractC2777b;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import k30.AbstractC17670p;
import k30.AbstractC17672r;
import x20.InterfaceC22878a;
import x20.InterfaceC22891n;

/* renamed from: d30.c */
/* loaded from: classes.dex */
public final class C13963c implements InterfaceC22891n {

    /* renamed from: a */
    public final String f41435a;

    /* renamed from: b */
    public KeyStore f41436b;

    /* renamed from: d30.c$b */
    public static final class b {

        /* renamed from: a */
        public String f41437a = null;

        /* renamed from: b */
        public KeyStore f41438b;

        public b() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
            this.f41438b = null;
            if (!C13963c.m49452f()) {
                throw new IllegalStateException("need Android Keystore on Android M or newer");
            }
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f41438b = keyStore;
                keyStore.load(null);
            } catch (IOException | GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }

        /* renamed from: a */
        public C13963c m49457a() {
            return new C13963c(this);
        }

        /* renamed from: b */
        public b m49458b(KeyStore keyStore) {
            if (keyStore == null) {
                throw new IllegalArgumentException("val cannot be null");
            }
            this.f41438b = keyStore;
            return this;
        }
    }

    /* renamed from: d */
    public static void m49451d(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (new C13963c().m49456e(str)) {
            throw new IllegalArgumentException(String.format("cannot generate a new key %s because it already exists; please delete it with deleteKey() and try again", str));
        }
        String strM57579b = AbstractC17672r.m57579b("android-keystore://", str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(AbstractC2777b.m13106a(strM57579b, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    /* renamed from: f */
    public static boolean m49452f() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: g */
    public static InterfaceC22878a m49453g(InterfaceC22878a interfaceC22878a) throws KeyStoreException {
        byte[] bArrM57574c = AbstractC17670p.m57574c(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrM57574c, interfaceC22878a.mo378b(interfaceC22878a.mo377a(bArrM57574c, bArr), bArr))) {
            return interfaceC22878a;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
    @Override // x20.InterfaceC22891n
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean mo49454a(java.lang.String r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = r2.f41435a     // Catch: java.lang.Throwable -> Le
            r1 = 1
            if (r0 == 0) goto L10
            boolean r0 = r0.equals(r3)     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            monitor-exit(r2)
            return r1
        Le:
            r3 = move-exception
            goto L26
        L10:
            java.lang.String r0 = r2.f41435a     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L23
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> Le
            java.lang.String r3 = r3.toLowerCase(r0)     // Catch: java.lang.Throwable -> Le
            java.lang.String r0 = "android-keystore://"
            boolean r3 = r3.startsWith(r0)     // Catch: java.lang.Throwable -> Le
            if (r3 == 0) goto L23
            goto L24
        L23:
            r1 = 0
        L24:
            monitor-exit(r2)
            return r1
        L26:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d30.C13963c.mo49454a(java.lang.String):boolean");
    }

    @Override // x20.InterfaceC22891n
    /* renamed from: b */
    public synchronized InterfaceC22878a mo49455b(String str) {
        try {
            String str2 = this.f41435a;
            if (str2 != null && !str2.equals(str)) {
                throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.f41435a, str));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return m49453g(new C13962b(AbstractC17672r.m57579b("android-keystore://", str), this.f41436b));
    }

    /* renamed from: e */
    public synchronized boolean m49456e(String str) {
        String strM57579b;
        strM57579b = AbstractC17672r.m57579b("android-keystore://", str);
        try {
        } catch (NullPointerException unused) {
            try {
                Thread.sleep(20L);
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f41436b = keyStore;
                keyStore.load(null);
            } catch (IOException e11) {
                throw new GeneralSecurityException(e11);
            } catch (InterruptedException unused2) {
            }
            return this.f41436b.containsAlias(strM57579b);
        }
        return this.f41436b.containsAlias(strM57579b);
    }

    public C13963c() {
        this(new b());
    }

    public C13963c(b bVar) {
        this.f41435a = bVar.f41437a;
        this.f41436b = bVar.f41438b;
    }
}
