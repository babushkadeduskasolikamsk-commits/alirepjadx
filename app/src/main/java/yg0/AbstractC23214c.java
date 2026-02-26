package yg0;

import android.content.Context;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import androidx.security.crypto.AbstractC2777b;
import com.adjust.sdk.Constants;
import com.yandex.runtime.attestation_storage.internal.AbstractC13793a;
import eg0.AbstractC14243c;
import hh0.AbstractC15131a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.UnrecoverableKeyException;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.UUID;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.security.auth.x500.X500Principal;
import ru.mail.libverify.p578l0.C21153d;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21225i;
import ru.mail.libverify.p582o0.AbstractC21229m;

/* renamed from: yg0.c */
/* loaded from: classes6.dex */
public abstract class AbstractC23214c extends AbstractC14243c {

    /* renamed from: b */
    public static String f69169b;

    /* renamed from: c */
    public static C23215d f69170c;

    /* renamed from: d */
    public static volatile String f69171d;

    /* renamed from: b */
    public static String m73546b(Context context, byte[] bArr) {
        if (m73549e(context).m73555b()) {
            return new String(bArr, Constants.ENCODING);
        }
        try {
            KeyPair keyPairM73550f = m73550f(context);
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1PADDING");
            cipher.init(2, keyPairM73550f.getPrivate());
            return new String(cipher.doFinal(bArr), Constants.ENCODING);
        } catch (IllegalArgumentException e11) {
            AbstractC15131a.m52858g("Installation", "Failed to decrypt installation id (unsupported system locale)", e11);
            return null;
        } catch (IllegalStateException e12) {
            AbstractC15131a.m52858g("Installation", "Failed to decrypt installation id (credentials storage locked)", e12);
            return null;
        } catch (InvalidKeyException e13) {
            e = e13;
            AbstractC15131a.m52858g("Installation", "Failed to decrypt installation id, no such algorithm", e);
            return null;
        } catch (NoSuchAlgorithmException e14) {
            e = e14;
            AbstractC15131a.m52858g("Installation", "Failed to decrypt installation id, no such algorithm", e);
            return null;
        } catch (UnrecoverableKeyException e15) {
            AbstractC15131a.m52858g("Installation", "Failed to decrypt installation id (private key error)", e15);
            return null;
        } catch (BadPaddingException e16) {
            e = e16;
            AbstractC15131a.m52858g("Installation", "Failed to decrypt installation id, bad key", e);
            return null;
        } catch (IllegalBlockSizeException e17) {
            e = e17;
            AbstractC15131a.m52858g("Installation", "Failed to decrypt installation id, bad key", e);
            return null;
        } catch (NoSuchPaddingException e18) {
            e = e18;
            AbstractC15131a.m52858g("Installation", "Failed to decrypt installation id, no such algorithm", e);
            return null;
        } catch (Throwable th2) {
            AbstractC21222f.m68250c("Installation", "Failed to decrypt installation id", th2);
            return null;
        }
    }

    /* renamed from: c */
    public static void m73547c(Context context, String str, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.write(m73548d(context, str));
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th;
        }
    }

    /* renamed from: d */
    public static byte[] m73548d(Context context, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
        byte[] bytes = str.getBytes(Constants.ENCODING);
        if (m73549e(context).m73555b()) {
            return bytes;
        }
        try {
            KeyPair keyPairM73550f = m73550f(context);
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1PADDING");
            cipher.init(1, keyPairM73550f.getPublic());
            return cipher.doFinal(bytes);
        } catch (IllegalArgumentException e11) {
            e = e11;
            AbstractC15131a.m52858g("Installation", "Failed to encrypt installation id (unsupported system locale)", e);
            m73549e(context).m73554a(context, true);
            return bytes;
        } catch (IllegalStateException e12) {
            AbstractC15131a.m52858g("Installation", "Failed to encrypt installation id (credentials storage locked)", e12);
            m73549e(context).m73554a(context, true);
            return bytes;
        } catch (InvalidKeyException e13) {
            e = e13;
            AbstractC15131a.m52858g("Installation", "Failed to encrypt installation id, no such algorithm", e);
            m73549e(context).m73554a(context, true);
            return bytes;
        } catch (NoSuchAlgorithmException e14) {
            e = e14;
            AbstractC15131a.m52858g("Installation", "Failed to encrypt installation id, no such algorithm", e);
            m73549e(context).m73554a(context, true);
            return bytes;
        } catch (ProviderException e15) {
            e = e15;
            AbstractC15131a.m52858g("Installation", "Failed to encrypt installation id (unsupported system locale)", e);
            m73549e(context).m73554a(context, true);
            return bytes;
        } catch (UnrecoverableKeyException e16) {
            AbstractC15131a.m52858g("Installation", "Failed to encrypt installation id (private key error)", e16);
            m73549e(context).m73554a(context, true);
            return bytes;
        } catch (BadPaddingException e17) {
            e = e17;
            AbstractC15131a.m52858g("Installation", "Failed to encrypt installation id (use plain text one)", e);
            m73549e(context).m73554a(context, true);
            return bytes;
        } catch (IllegalBlockSizeException e18) {
            e = e18;
            AbstractC15131a.m52858g("Installation", "Failed to encrypt installation id (use plain text one)", e);
            m73549e(context).m73554a(context, true);
            return bytes;
        } catch (NoSuchPaddingException e19) {
            e = e19;
            AbstractC15131a.m52858g("Installation", "Failed to encrypt installation id, no such algorithm", e);
            m73549e(context).m73554a(context, true);
            return bytes;
        } catch (Exception e21) {
            AbstractC21222f.m68250c("Installation", "Failed to encrypt installation id (use plain text one)", e21);
            m73549e(context).m73554a(context, true);
            return bytes;
        }
    }

    /* renamed from: e */
    public static C23215d m73549e(Context context) {
        if (f69170c == null) {
            f69170c = new C23215d(context);
        }
        return f69170c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.security.KeyStore$LoadStoreParameter, java.security.KeyStore$ProtectionParameter] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.security.KeyStore$Entry] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.security.KeyStore] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.security.KeyStore] */
    /* renamed from: f */
    public static KeyPair m73550f(Context context) throws Exception {
        ?? entry = 0;
        Exception exc = null;
        int i11 = 0;
        while (i11 < 5) {
            try {
                String strM73551g = m73551g(context);
                ?? keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(entry);
                entry = keyStore.getEntry(strM73551g, entry);
            } catch (NullPointerException e11) {
                AbstractC15131a.m52858g("Installation", "error raised during key search", e11);
                try {
                    AbstractC15131a.m52861j("Installation", "try to remove key");
                    String strM73551g2 = m73551g(context);
                    ?? keyStore2 = KeyStore.getInstance("AndroidKeyStore");
                    keyStore2.load(entry);
                    keyStore2.deleteEntry(strM73551g2);
                } catch (Throwable th2) {
                    AbstractC15131a.m52858g("Installation", "failed to clear key", th2);
                }
            } catch (Exception e12) {
                AbstractC15131a.m52860i("Installation", e12, "error raised during key search on attempt %s", Integer.valueOf(i11));
                i11++;
                try {
                    AbstractC15131a.m52855d("Installation", "failed to get extract key during attempt %s", Integer.valueOf(i11));
                    synchronized (AbstractC23214c.class) {
                        AbstractC23214c.class.wait(i11 * i11 * 100);
                        exc = e12;
                        entry = entry;
                    }
                } catch (InterruptedException e13) {
                    AbstractC15131a.m52860i("Installation", e13, "failed to wait timeout before next attempt", new Object[0]);
                }
            }
            if (entry != 0) {
                KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) entry;
                return new KeyPair(privateKeyEntry.getCertificate().getPublicKey(), privateKeyEntry.getPrivateKey());
            }
            Locale locale = Locale.US;
            GregorianCalendar gregorianCalendar = new GregorianCalendar(locale);
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(locale);
            gregorianCalendar2.add(1, 5);
            if (Build.VERSION.SDK_INT >= 23) {
                AbstractC13793a.m49050a();
                KeyGenParameterSpec keyGenParameterSpecBuild = AbstractC2777b.m13106a(m73551g(context), 3).setDigests("SHA-256", "SHA-512").setSignaturePaddings("PKCS1").setEncryptionPaddings("PKCS1Padding").setKeyValidityStart(gregorianCalendar.getTime()).setKeyValidityEnd(gregorianCalendar2.getTime()).build();
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                keyPairGenerator.initialize(keyGenParameterSpecBuild);
                return keyPairGenerator.generateKeyPair();
            }
            KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(context).setAlias(m73551g(context)).setSubject(new X500Principal("CN=" + m73551g(context))).setSerialNumber(BigInteger.valueOf(1337L)).setStartDate(gregorianCalendar.getTime()).setEndDate(gregorianCalendar2.getTime()).build();
            KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            keyPairGenerator2.initialize(keyPairGeneratorSpecBuild);
            return keyPairGenerator2.generateKeyPair();
        }
        throw exc;
    }

    /* renamed from: g */
    public static String m73551g(Context context) {
        if (f69169b == null) {
            Locale locale = Locale.US;
            f69169b = context.getPackageName() + "_libverify_installation_key";
        }
        return f69169b;
    }

    /* renamed from: h */
    public static String m73552h(Context context) {
        C21153d.b bVar;
        RandomAccessFile randomAccessFile;
        if (f69171d == null) {
            synchronized (AbstractC23214c.class) {
                if (f69171d == null) {
                    C21153d c21153d = AbstractC14243c.f42071a;
                    c21153d.m68031a(C21153d.b.INITIALIZING);
                    try {
                        File file = new File(AbstractC21229m.m68285o(context), "VERIFY_INSTALLATION");
                        if (file.exists()) {
                            try {
                                randomAccessFile = new RandomAccessFile(file, "r");
                            } catch (Throwable th2) {
                                th = th2;
                                randomAccessFile = null;
                            }
                            try {
                                byte[] bArr = new byte[(int) randomAccessFile.length()];
                                randomAccessFile.readFully(bArr);
                                String strM73546b = m73546b(context, bArr);
                                randomAccessFile.close();
                                f69171d = strM73546b;
                                if (TextUtils.isEmpty(f69171d)) {
                                    m73553i(context);
                                    AbstractC21225i.m68261b();
                                    f69171d = UUID.randomUUID().toString();
                                    m73547c(context, f69171d, file);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                                throw th;
                            }
                        } else {
                            AbstractC21225i.m68261b();
                            f69171d = UUID.randomUUID().toString();
                            m73547c(context, f69171d, file);
                        }
                        bVar = C21153d.b.HAS_INSTALLATION;
                    } catch (Throwable th4) {
                        try {
                            AbstractC21222f.m68250c("Installation", "failed to create installation file", new RuntimeException(th4));
                            m73553i(context);
                            AbstractC21225i.m68261b();
                            f69171d = UUID.randomUUID().toString();
                            c21153d = AbstractC14243c.f42071a;
                            bVar = C21153d.b.HAS_INSTALLATION;
                        } catch (Throwable th5) {
                            AbstractC14243c.f42071a.m68031a(C21153d.b.HAS_INSTALLATION);
                            throw th5;
                        }
                    }
                    c21153d.m68031a(bVar);
                }
            }
        }
        return f69171d;
    }

    /* renamed from: i */
    public static synchronized void m73553i(Context context) {
        try {
            C21153d c21153d = AbstractC14243c.f42071a;
            c21153d.m68031a(C21153d.b.RESETTING);
            f69171d = null;
            File file = new File(AbstractC21229m.m68285o(context), "VERIFY_INSTALLATION");
            if (!file.exists()) {
                c21153d.m68031a(C21153d.b.NO_INSTALLATION);
                m73549e(context).m73554a(context, false);
                return;
            }
            boolean zDelete = file.delete();
            if (!zDelete) {
                File file2 = new File(AbstractC21229m.m68285o(context), "VERIFY_INSTALLATION_TMP");
                boolean zRenameTo = file.renameTo(file2);
                zDelete = zRenameTo ? file2.delete() : zRenameTo;
            }
            AbstractC15131a.m52853b("Installation", "installation file delete result " + zDelete);
            c21153d.m68031a(C21153d.b.NO_INSTALLATION);
            m73549e(context).m73554a(context, false);
        } catch (Throwable th2) {
            try {
                AbstractC15131a.m52858g("Installation", "failed to reset installation file", th2);
            } finally {
                AbstractC14243c.f42071a.m68031a(C21153d.b.NO_INSTALLATION);
                m73549e(context).m73554a(context, false);
            }
        }
    }
}
