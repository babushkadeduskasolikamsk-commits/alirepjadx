package p454oa;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* renamed from: oa.b */
/* loaded from: classes4.dex */
public abstract class AbstractC19612b {

    /* renamed from: a */
    public static final Pattern f57537a = Pattern.compile("[一-龥]");

    /* renamed from: b */
    public static final Pattern f57538b = Pattern.compile("[🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]", 66);

    /* renamed from: a */
    public static boolean m62624a(String str) {
        return f57537a.matcher(str).find();
    }

    /* renamed from: b */
    public static boolean m62625b(String str) {
        return f57538b.matcher(str).find();
    }

    /* renamed from: c */
    public static boolean m62626c(String str) {
        if (str != null) {
            return str.contains(" ") || str.contains("@") || str.contains(" ") || str.contains("#") || str.contains("＃") || str.contains("\\") || str.contains("\t");
        }
        return false;
    }

    /* renamed from: d */
    public static String m62627d(String str) {
        if (str == null) {
            return "";
        }
        String str2 = "" + str;
        return m62625b(str) ? str2.replaceAll("[🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]", "") : str2;
    }

    /* renamed from: e */
    public static String m62628e(String str) {
        return str != null ? str.replace(" ", "").replace("@", "").replace("#", "").replace("＃", "").replace("\\", "").replace("\t", "") : str;
    }

    /* renamed from: f */
    public static String m62629f(String str) {
        return !TextUtils.isEmpty(str) ? str.replaceAll("[一-龥]", "") : str;
    }
}
