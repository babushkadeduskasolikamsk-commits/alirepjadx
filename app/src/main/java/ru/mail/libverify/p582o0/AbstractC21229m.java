package ru.mail.libverify.p582o0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.content.ContextCompat;
import androidx.core.util.C1606a;
import com.adjust.sdk.Constants;
import com.aliexpress.framework.pojo.MailingAddress;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import gf0.AbstractC14827a;
import hh0.AbstractC15131a;
import ig0.C15392b;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import kotlin.UByte;

/* renamed from: ru.mail.libverify.o0.m */
/* loaded from: classes6.dex */
public abstract class AbstractC21229m {
    /* renamed from: a */
    public static int m68271a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e11) {
            AbstractC15131a.m52857f("Utils", "Could not get package name: " + e11);
            throw new RuntimeException("Could not get package name");
        }
    }

    /* renamed from: b */
    public static String m68272b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Manifest key must be not empty");
        }
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString(str);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("Utils", "Failed to load meta-data", th2);
            return null;
        }
    }

    /* renamed from: c */
    public static String m68273c(Bundle bundle) {
        if (bundle == null) {
            return "[null]";
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (str != null && obj != null) {
                if (sb2.length() != 0) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb2.append(str);
                sb2.append("='");
                sb2.append(obj);
                sb2.append("'");
            }
        }
        String string = sb2.toString();
        return TextUtils.isEmpty(string) ? "[empty]" : string;
    }

    /* renamed from: d */
    public static String m68274d(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
        try {
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            String str = new String(bArr, Constants.ENCODING);
            try {
                randomAccessFile.close();
                return str;
            } catch (IOException e11) {
                AbstractC15131a.m52858g("Utils", "failed to close file", e11);
                return str;
            }
        } catch (Throwable th3) {
            th = th3;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e12) {
                    AbstractC15131a.m52858g("Utils", "failed to close file", e12);
                }
            }
            throw th;
        }
    }

    /* renamed from: e */
    public static String m68275e(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = "";
        boolean z11 = true;
        for (char c11 : str.toCharArray()) {
            if (z11 && Character.isLetter(c11)) {
                str2 = str2 + Character.toUpperCase(c11);
                z11 = false;
            } else {
                if (Character.isWhitespace(c11)) {
                    z11 = true;
                }
                str2 = str2 + c11;
            }
        }
        return str2;
    }

    /* renamed from: f */
    public static String m68276f(String str, String str2) {
        if (str2.startsWith(str)) {
            return m68275e(str2);
        }
        if (str.equalsIgnoreCase("HTC")) {
            return "HTC ".concat(str2);
        }
        return m68275e(str) + " " + str2;
    }

    /* renamed from: g */
    public static String m68277g(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        if (TextUtils.isEmpty(language)) {
            return MailingAddress.TARGET_LANG_EN;
        }
        if (TextUtils.isEmpty(country)) {
            return language;
        }
        return language + '_' + country;
    }

    /* renamed from: h */
    public static String m68278h(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            int i11 = b11 & UByte.MAX_VALUE;
            if (i11 < 16) {
                sb2.append('0');
            }
            sb2.append(Integer.toHexString(i11));
        }
        return sb2.toString();
    }

    /* renamed from: i */
    public static void m68279i(File file, String str) throws IOException {
        FileOutputStream fileOutputStreamM7149f;
        C1606a c1606a = new C1606a(file);
        try {
            fileOutputStreamM7149f = c1606a.m7149f();
            try {
                fileOutputStreamM7149f.write(str.getBytes(Constants.ENCODING));
                c1606a.m7146b(fileOutputStreamM7149f);
            } catch (IOException e11) {
                e = e11;
                if (fileOutputStreamM7149f != null) {
                    c1606a.m7145a(fileOutputStreamM7149f);
                }
                throw e;
            }
        } catch (IOException e12) {
            e = e12;
            fileOutputStreamM7149f = null;
        }
    }

    /* renamed from: j */
    public static Integer m68280j(Context context) {
        try {
            return Integer.valueOf(((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4));
        } catch (Throwable unused) {
            AbstractC15131a.m52857f("Utils", "failed to get battery status");
            return null;
        }
    }

    /* renamed from: k */
    public static String m68281k(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    /* renamed from: l */
    public static void m68282l(File file, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(str.getBytes(Constants.ENCODING));
                fileOutputStream.flush();
                try {
                    fileOutputStream.close();
                } catch (IOException e11) {
                    AbstractC15131a.m52858g("Utils", "failed to close file", e11);
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e12) {
                        AbstractC15131a.m52858g("Utils", "failed to close file", e12);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    /* renamed from: m */
    public static boolean m68283m(Context context, String str) {
        try {
            return ContextCompat.m6897a(context, str) == 0;
        } catch (Exception unused) {
            AbstractC15131a.m52859h("Utils", "Failed to check self permission %s", str);
            return false;
        }
    }

    /* renamed from: n */
    public static byte[] m68284n(String str) {
        try {
            return Base64.decode(str.getBytes(Constants.ENCODING), 2);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* renamed from: o */
    public static File m68285o(Context context) {
        return context.getNoBackupFilesDir();
    }

    /* renamed from: p */
    public static String m68286p(String str) {
        try {
            return Base64.encodeToString(str.getBytes(Constants.ENCODING), 2);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* renamed from: q */
    public static String m68287q(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        return TextUtils.isEmpty(string) ? System.getProperty("ro.serialno") : string;
    }

    /* renamed from: r */
    public static Locale m68288r(String str) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return Locale.getDefault();
        }
        int iIndexOf = str.indexOf(95);
        if (iIndexOf < 0) {
            strSubstring = "";
        } else {
            String strSubstring2 = str.substring(0, iIndexOf);
            strSubstring = str.substring(iIndexOf + 1);
            str = strSubstring2;
        }
        return new Locale(str.length() == 2 ? str.toLowerCase(Locale.US) : "", strSubstring.length() == 2 ? strSubstring.toUpperCase(Locale.US) : "");
    }

    /* renamed from: s */
    public static String m68289s(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes(Constants.ENCODING);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.reset();
                messageDigest.update(bytes);
                str = m68278h(messageDigest.digest());
                return str;
            } catch (NoSuchAlgorithmException e11) {
                AbstractC15131a.m52858g("Utils", "stringToMD5", e11);
                return AbstractC21224h.m68253b(str);
            }
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* renamed from: t */
    public static boolean m68290t(Context context) {
        return context.getResources().getBoolean(AbstractC14827a.f43808a);
    }

    /* renamed from: u */
    public static Boolean m68291u(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 22) {
                return Boolean.valueOf(((TelephonyManager) context.getSystemService("phone")).isVoiceCapable());
            }
            int identifier = Resources.getSystem().getIdentifier("config_voice_capable", "bool", ConstantDeviceInfo.APP_PLATFORM);
            if (identifier == 0) {
                return null;
            }
            return Boolean.valueOf(context.getResources().getBoolean(identifier));
        } catch (Throwable unused) {
            AbstractC15131a.m52857f("Utils", "failed to get voice capable property");
            return null;
        }
    }

    /* renamed from: v */
    public static String m68292v(String str) {
        try {
            byte[] bytes = str.getBytes(Constants.ENCODING);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.reset();
                messageDigest.update(bytes);
                return m68278h(messageDigest.digest());
            } catch (NoSuchAlgorithmException e11) {
                AbstractC15131a.m52858g("Utils", "stringToSHA256", e11);
                return m68278h(C15392b.m53450e(bytes));
            }
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }
}
