package com.huawei.hms.ads.identifier;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.lang.ref.SoftReference;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.UByte;
import w50.AbstractC22678a;

/* renamed from: com.huawei.hms.ads.identifier.d */
/* loaded from: classes5.dex */
public abstract class AbstractC12631d {

    /* renamed from: a */
    private static final byte[] f37820a = new byte[0];

    /* renamed from: b */
    private static final byte[] f37821b = new byte[0];

    /* renamed from: c */
    private static SoftReference<byte[]> f37822c;

    /* renamed from: com.huawei.hms.ads.identifier.d$a */
    public static class a {

        /* renamed from: a */
        private static final Long f37825a = 120000L;

        /* renamed from: h */
        private static final byte[] f37826h = new byte[0];

        /* renamed from: i */
        private static volatile a f37827i;

        /* renamed from: b */
        private SharedPreferences f37828b;

        /* renamed from: c */
        private SharedPreferences f37829c;

        /* renamed from: d */
        private SharedPreferences f37830d;

        /* renamed from: e */
        private final byte[] f37831e = new byte[0];

        /* renamed from: f */
        private final byte[] f37832f = new byte[0];

        /* renamed from: g */
        private final byte[] f37833g = new byte[0];

        /* renamed from: j */
        private Context f37834j;

        private a(Context context) {
            this.f37828b = null;
            this.f37829c = null;
            this.f37830d = null;
            try {
                this.f37834j = context.getApplicationContext();
                Context contextM45886a = AbstractC12632e.m45886a(context);
                this.f37828b = contextM45886a.getSharedPreferences("identifier_sp_story_book_file", 4);
                this.f37829c = contextM45886a.getSharedPreferences("identifier_hiad_sp_bed_rock_file", 4);
                this.f37830d = contextM45886a.getSharedPreferences("identifier_hiad_sp_red_stone_file", 4);
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        public static a m45873a(Context context) {
            a aVar;
            if (f37827i != null) {
                return f37827i;
            }
            synchronized (f37826h) {
                try {
                    if (f37827i == null) {
                        f37827i = new a(context);
                    }
                    aVar = f37827i;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return aVar;
        }

        /* renamed from: b */
        public void m45876b() {
            synchronized (this.f37833g) {
                try {
                    SharedPreferences sharedPreferences = this.f37828b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putLong("read_first_chapter_time", System.currentTimeMillis()).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: c */
        public void m45878c(String str) {
            synchronized (this.f37833g) {
                try {
                    SharedPreferences sharedPreferences = this.f37828b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("catch_a_cat", str).commit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: d */
        public void m45880d() {
            synchronized (this.f37833g) {
                try {
                    SharedPreferences sharedPreferences = this.f37828b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putBoolean("has_read_first_chapter", true).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: e */
        public boolean m45882e() {
            synchronized (this.f37833g) {
                try {
                    SharedPreferences sharedPreferences = this.f37828b;
                    if (sharedPreferences == null) {
                        return false;
                    }
                    return sharedPreferences.getBoolean("has_read_first_chapter", false);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: f */
        public String m45883f() {
            synchronized (this.f37831e) {
                try {
                    SharedPreferences sharedPreferences = this.f37829c;
                    if (sharedPreferences == null) {
                        return null;
                    }
                    return sharedPreferences.getString("get_a_book", null);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: g */
        public String m45884g() {
            synchronized (this.f37833g) {
                try {
                    SharedPreferences sharedPreferences = this.f37828b;
                    if (sharedPreferences == null) {
                        return null;
                    }
                    String string = sharedPreferences.getString("catch_a_cat", null);
                    if (string == null) {
                        string = AbstractC12631d.m45844a(AbstractC12631d.m45845a());
                        m45878c(string);
                    }
                    return string;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: h */
        public String m45885h() {
            String string;
            synchronized (this.f37833g) {
                string = this.f37828b.getString("read_second_chapter", "");
            }
            return string;
        }

        /* renamed from: a */
        public String m45874a() {
            String string;
            synchronized (this.f37832f) {
                try {
                    SharedPreferences sharedPreferences = this.f37830d;
                    if (sharedPreferences == null) {
                        string = "";
                    } else {
                        string = sharedPreferences.getString("read_first_chapter", "");
                        if (!TextUtils.isEmpty(string)) {
                            string = AbstractC12631d.m45843a(string, AbstractC12631d.m45847a(this.f37834j));
                        }
                    }
                } finally {
                }
            }
            return string;
        }

        /* renamed from: b */
        public void m45877b(String str) {
            synchronized (this.f37831e) {
                try {
                    SharedPreferences sharedPreferences = this.f37829c;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("get_a_book", str).commit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: c */
        public boolean m45879c() {
            boolean z11;
            synchronized (this.f37833g) {
                try {
                    SharedPreferences sharedPreferences = this.f37828b;
                    z11 = false;
                    if (sharedPreferences != null) {
                        long j11 = sharedPreferences.getLong("read_first_chapter_time", -1L);
                        if (j11 >= 0 && j11 + f37825a.longValue() > System.currentTimeMillis()) {
                            z11 = true;
                        }
                    }
                } finally {
                }
            }
            return z11;
        }

        /* renamed from: d */
        public void m45881d(String str) {
            synchronized (this.f37833g) {
                this.f37828b.edit().putString("read_second_chapter", str).apply();
            }
        }

        /* renamed from: a */
        public void m45875a(String str) {
            synchronized (this.f37832f) {
                try {
                    if (this.f37830d != null) {
                        this.f37830d.edit().putString("read_first_chapter", AbstractC12631d.m45857b(str, AbstractC12631d.m45847a(this.f37834j))).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: a */
    private static String m45841a(Context context, a aVar) {
        String strM45844a = m45844a(m45859b());
        aVar.m45877b(m45857b(strM45844a, m45870d(context)));
        return strM45844a;
    }

    /* renamed from: b */
    private static String m45855b(int i11) {
        try {
            SecureRandom secureRandomM45863c = m45863c();
            StringBuilder sb2 = new StringBuilder();
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append(Integer.toHexString(secureRandomM45863c.nextInt(16)));
            }
            return sb2.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: c */
    private static String m45861c(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 24) ? "" : str.substring(0, 24);
    }

    /* renamed from: d */
    private static String m45866d(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 24) ? "" : str.substring(24);
    }

    /* renamed from: e */
    private static byte[] m45871e(Context context) {
        return m45848a(context, m45872f(context));
    }

    /* renamed from: f */
    private static String m45872f(Context context) {
        final a aVarM45873a = a.m45873a(context);
        String strM45885h = aVarM45873a.m45885h();
        if (!TextUtils.isEmpty(strM45885h)) {
            return strM45885h;
        }
        final String strM45855b = m45855b(64);
        AbstractC12632e.f37835a.execute(new Runnable() { // from class: com.huawei.hms.ads.identifier.d.1
            @Override // java.lang.Runnable
            public void run() {
                aVarM45873a.m45881d(strM45855b);
            }
        });
        return strM45855b;
    }

    /* renamed from: a */
    public static String m45842a(String str, String str2) {
        String strM45843a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        synchronized (f37820a) {
            try {
                try {
                    strM45843a = m45843a(str, m45860b(str2));
                } catch (Throwable unused) {
                    return null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM45843a;
    }

    /* renamed from: b */
    private static String m45856b(Context context) {
        String strM45841a;
        if (context == null) {
            return "";
        }
        synchronized (f37821b) {
            try {
                a aVarM45873a = a.m45873a(context);
                String strM45883f = aVarM45873a.m45883f();
                if (strM45883f != null) {
                    String strM45843a = m45843a(strM45883f, m45870d(context));
                    strM45841a = TextUtils.isEmpty(strM45843a) ? m45841a(context, aVarM45873a) : strM45843a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM45841a;
    }

    /* renamed from: c */
    private static String m45862c(String str, byte[] bArr) {
        byte[] bArrM45846a;
        byte[] bArrM45851a;
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || !m45869d() || (bArrM45851a = m45851a(str, bArr, (bArrM45846a = m45846a(12)))) == null || bArrM45851a.length == 0) {
            return "";
        }
        return m45844a(bArrM45846a) + m45844a(bArrM45851a);
    }

    /* renamed from: d */
    private static String m45867d(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && m45869d()) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                String strM45861c = m45861c(str);
                String strM45866d = m45866d(str);
                if (TextUtils.isEmpty(strM45861c) || TextUtils.isEmpty(strM45866d)) {
                    return "";
                }
                cipher.init(2, secretKeySpec, m45868d(m45849a(strM45861c)));
                return new String(cipher.doFinal(m45849a(strM45866d)), Constants.ENCODING);
            } catch (UnsupportedEncodingException | GeneralSecurityException e11) {
                Log.e("Aes128", "GCM decrypt data exception: " + e11.getMessage());
            }
        }
        return "";
    }

    /* renamed from: a */
    public static String m45843a(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && str.length() >= 32 && bArr != null && bArr.length != 0) {
            try {
                if (m45869d()) {
                    return m45867d(str, bArr);
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    /* renamed from: b */
    public static String m45857b(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length != 0) {
            try {
                if (m45869d()) {
                    return m45862c(str, bArr);
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    /* renamed from: c */
    private static SecureRandom m45863c() {
        SecureRandom instanceStrong;
        try {
            instanceStrong = Build.VERSION.SDK_INT >= 26 ? SecureRandom.getInstanceStrong() : SecureRandom.getInstance("SHA1PRNG");
        } catch (Exception unused) {
            instanceStrong = null;
        }
        return instanceStrong == null ? new SecureRandom() : instanceStrong;
    }

    /* renamed from: d */
    private static AlgorithmParameterSpec m45868d(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }

    /* renamed from: a */
    public static String m45844a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & UByte.MAX_VALUE);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    /* renamed from: b */
    private static boolean m45858b(byte[] bArr) {
        return bArr != null && bArr.length >= 12;
    }

    /* renamed from: c */
    private static boolean m45864c(byte[] bArr) {
        return bArr != null && bArr.length >= 16;
    }

    /* renamed from: d */
    private static boolean m45869d() {
        return true;
    }

    /* renamed from: a */
    public static byte[] m45845a() {
        return m45846a(16);
    }

    /* renamed from: b */
    public static byte[] m45859b() {
        return m45846a(16);
    }

    /* renamed from: c */
    private static byte[] m45865c(Context context) {
        a.m45873a(context).m45877b("");
        return m45849a(m45856b(context));
    }

    /* renamed from: d */
    private static byte[] m45870d(Context context) {
        if (context == null) {
            return new byte[0];
        }
        a aVarM45873a = a.m45873a(context);
        try {
            return m45854a(m45844a(m45871e(context)).toCharArray(), m45849a(aVarM45873a.m45884g()));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m45846a(int i11) {
        byte[] bArr = new byte[i11];
        m45863c().nextBytes(bArr);
        return bArr;
    }

    /* renamed from: b */
    public static byte[] m45860b(String str) throws NumberFormatException, UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        byte[] bytes = upperCase.getBytes(Constants.ENCODING);
        for (int i11 = 0; i11 < length; i11++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("0x");
            int i12 = i11 * 2;
            sb2.append(new String(new byte[]{bytes[i12]}, Constants.ENCODING));
            bArr[i11] = (byte) (((byte) (Byte.decode(sb2.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{bytes[i12 + 1]}, Constants.ENCODING)).byteValue());
        }
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m45847a(Context context) {
        byte[] bArr;
        byte[] bArrM45865c;
        synchronized (f37821b) {
            SoftReference<byte[]> softReference = f37822c;
            bArr = softReference != null ? softReference.get() : null;
            if (bArr == null) {
                try {
                    bArrM45865c = m45860b(m45856b(context));
                } catch (Throwable unused) {
                    bArrM45865c = m45865c(context);
                }
                bArr = bArrM45865c;
                f37822c = new SoftReference<>(bArr);
            }
        }
        return bArr;
    }

    /* renamed from: a */
    private static byte[] m45848a(Context context, String str) {
        return m45850a(str, context.getString(AbstractC22678a.f67417a), context.getString(AbstractC22678a.f67418b));
    }

    /* renamed from: a */
    public static byte[] m45849a(String str) {
        byte[] bArr = new byte[0];
        try {
            return m45860b(str);
        } catch (Throwable th2) {
            Log.e("Aes128", "hex string 2 byte: " + th2.getClass().getSimpleName());
            return bArr;
        }
    }

    /* renamed from: a */
    private static byte[] m45850a(String str, String str2, String str3) {
        byte[] bArrM45849a = m45849a(str);
        byte[] bArrM45849a2 = m45849a(str2);
        return m45852a(m45852a(bArrM45849a, bArrM45849a2), m45849a(str3));
    }

    /* renamed from: a */
    private static byte[] m45851a(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str) || !m45864c(bArr) || !m45858b(bArr2) || !m45869d()) {
            return new byte[0];
        }
        try {
            return m45853a(str.getBytes(Constants.ENCODING), bArr, bArr2);
        } catch (UnsupportedEncodingException e11) {
            Log.e("Aes128", "GCM encrypt data error" + e11.getMessage());
            return new byte[0];
        }
    }

    /* renamed from: a */
    private static byte[] m45852a(byte[] bArr, byte[] bArr2) {
        if (bArr.length <= bArr2.length) {
            bArr2 = bArr;
            bArr = bArr2;
        }
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length];
        int i11 = 0;
        while (i11 < length2) {
            bArr3[i11] = (byte) (bArr2[i11] ^ bArr[i11]);
            i11++;
        }
        while (i11 < bArr.length) {
            bArr3[i11] = bArr[i11];
            i11++;
        }
        return bArr3;
    }

    /* renamed from: a */
    public static byte[] m45853a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        if (bArr2 == null || bArr2.length < 16) {
            return new byte[0];
        }
        if (!m45869d()) {
            return new byte[0];
        }
        if (bArr3 == null || bArr3.length < 12) {
            return new byte[0];
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKeySpec, m45868d(bArr3));
            return cipher.doFinal(bArr);
        } catch (GeneralSecurityException e11) {
            Log.e("Aes128", "GCM encrypt data error" + e11.getMessage());
            return new byte[0];
        }
    }

    /* renamed from: a */
    public static byte[] m45854a(char[] cArr, byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException {
        return SecretKeyFactory.getInstance(Build.VERSION.SDK_INT > 26 ? "PBKDF2WithHmacSHA256" : "PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(cArr, bArr, 10000, 256)).getEncoded();
    }
}
