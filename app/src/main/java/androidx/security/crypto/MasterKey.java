package androidx.security.crypto;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* loaded from: classes.dex */
public final class MasterKey {

    /* renamed from: a */
    public final String f9952a;

    /* renamed from: b */
    public final KeyGenParameterSpec f9953b;

    public enum KeyScheme {
        AES256_GCM
    }

    /* renamed from: androidx.security.crypto.MasterKey$a */
    public static /* synthetic */ class C2774a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9954a;

        static {
            int[] iArr = new int[KeyScheme.values().length];
            f9954a = iArr;
            try {
                iArr[KeyScheme.AES256_GCM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: androidx.security.crypto.MasterKey$b */
    public static final class C2775b {

        /* renamed from: a */
        public final String f9955a;

        /* renamed from: b */
        public KeyGenParameterSpec f9956b;

        /* renamed from: c */
        public KeyScheme f9957c;

        /* renamed from: d */
        public boolean f9958d;

        /* renamed from: e */
        public int f9959e;

        /* renamed from: f */
        public boolean f9960f;

        /* renamed from: g */
        public final Context f9961g;

        /* renamed from: androidx.security.crypto.MasterKey$b$a */
        public static class a {

            /* renamed from: androidx.security.crypto.MasterKey$b$a$a, reason: collision with other inner class name */
            /* loaded from: classes3.dex */
            public static class C23513a {
                /* renamed from: a */
                public static void m13103a(KeyGenParameterSpec.Builder builder) {
                    builder.setIsStrongBoxBacked(true);
                }
            }

            /* renamed from: androidx.security.crypto.MasterKey$b$a$b */
            /* loaded from: classes3.dex */
            public static class b {
                /* renamed from: a */
                public static void m13104a(KeyGenParameterSpec.Builder builder, int i11, int i12) {
                    builder.setUserAuthenticationParameters(i11, i12);
                }
            }

            /* renamed from: a */
            public static MasterKey m13102a(C2775b c2775b) {
                KeyScheme keyScheme = c2775b.f9957c;
                if (keyScheme == null && c2775b.f9956b == null) {
                    throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
                }
                if (keyScheme == KeyScheme.AES256_GCM) {
                    KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(c2775b.f9955a, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256);
                    if (c2775b.f9958d) {
                        keySize.setUserAuthenticationRequired(true);
                        if (Build.VERSION.SDK_INT >= 30) {
                            b.m13104a(keySize, c2775b.f9959e, 3);
                        } else {
                            keySize.setUserAuthenticationValidityDurationSeconds(c2775b.f9959e);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 28 && c2775b.f9960f && c2775b.f9961g.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
                        C23513a.m13103a(keySize);
                    }
                    c2775b.f9956b = keySize.build();
                }
                KeyGenParameterSpec keyGenParameterSpec = c2775b.f9956b;
                if (keyGenParameterSpec != null) {
                    return new MasterKey(AbstractC2778c.m13109c(keyGenParameterSpec), c2775b.f9956b);
                }
                throw new NullPointerException("KeyGenParameterSpec was null after build() check");
            }
        }

        public C2775b(Context context) {
            this(context, "_androidx_security_master_key_");
        }

        /* renamed from: a */
        public MasterKey m13100a() {
            return Build.VERSION.SDK_INT >= 23 ? a.m13102a(this) : new MasterKey(this.f9955a, null);
        }

        /* renamed from: b */
        public C2775b m13101b(KeyScheme keyScheme) {
            if (C2774a.f9954a[keyScheme.ordinal()] != 1) {
                throw new IllegalArgumentException("Unsupported scheme: " + keyScheme);
            }
            if (Build.VERSION.SDK_INT >= 23 && this.f9956b != null) {
                throw new IllegalArgumentException("KeyScheme set after setting a KeyGenParamSpec");
            }
            this.f9957c = keyScheme;
            return this;
        }

        public C2775b(Context context, String str) {
            this.f9961g = context.getApplicationContext();
            this.f9955a = str;
        }
    }

    public MasterKey(String str, Object obj) {
        this.f9952a = str;
        if (Build.VERSION.SDK_INT >= 23) {
            this.f9953b = C2776a.m13105a(obj);
        } else {
            this.f9953b = null;
        }
    }

    /* renamed from: a */
    public String m13098a() {
        return this.f9952a;
    }

    /* renamed from: b */
    public boolean m13099b() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.containsAlias(this.f9952a);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
            return false;
        }
    }

    public String toString() {
        return "MasterKey{keyAlias=" + this.f9952a + ", isKeyStoreBacked=" + m13099b() + "}";
    }
}
