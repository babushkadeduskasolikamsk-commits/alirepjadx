package a60;

import android.net.Uri;
import android.os.Build;
import java.text.Normalizer;

/* renamed from: a60.j */
/* loaded from: classes5.dex */
public class C0135j {

    /* renamed from: a */
    public final String f302a;

    public C0135j() {
        this("https://api.twitter.com");
    }

    /* renamed from: b */
    public static String m472b(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append('/');
        sb2.append(str2);
        sb2.append(' ');
        String str3 = Build.MODEL;
        sb2.append(str3);
        sb2.append('/');
        sb2.append(Build.VERSION.RELEASE);
        sb2.append(" (");
        sb2.append(Build.MANUFACTURER);
        sb2.append(';');
        sb2.append(str3);
        sb2.append(';');
        sb2.append(Build.BRAND);
        sb2.append(';');
        sb2.append(Build.PRODUCT);
        sb2.append(')');
        return m473d(sb2.toString());
    }

    /* renamed from: d */
    public static String m473d(String str) {
        return m474e(Normalizer.normalize(str, Normalizer.Form.NFD));
    }

    /* renamed from: e */
    public static String m474e(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt > 31 && cCharAt < 127) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public Uri.Builder m475a(String... strArr) {
        Uri.Builder builderBuildUpon = Uri.parse(m476c()).buildUpon();
        if (strArr != null) {
            for (String str : strArr) {
                builderBuildUpon.appendPath(str);
            }
        }
        return builderBuildUpon;
    }

    /* renamed from: c */
    public String m476c() {
        return this.f302a;
    }

    public C0135j(String str) {
        this.f302a = str;
    }
}
