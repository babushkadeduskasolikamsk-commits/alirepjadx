package p551rc;

import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.taobao.orange.OConstant;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Random;
import java.util.StringTokenizer;

/* renamed from: rc.o */
/* loaded from: classes4.dex */
public abstract class AbstractC20739o {

    /* renamed from: a */
    public static Application f61315a;

    /* renamed from: b */
    public static final Random f61316b = new Random();

    /* renamed from: a */
    public static synchronized Application m66413a() {
        try {
            if (f61315a == null) {
                f61315a = m66416d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61315a;
    }

    /* renamed from: b */
    public static String m66414b(String str, String str2) {
        return str + "##" + str2;
    }

    /* renamed from: c */
    public static Uri m66415c(Uri uri, Uri uri2, Uri uri3) {
        String strReplace;
        int iLastIndexOf;
        try {
            String path = uri.getPath();
            if (TextUtils.equals(path, "/UTABTEST-ANY")) {
                strReplace = uri2.toString().replace("/UTABTEST-ANY", uri3.getPath());
            } else {
                String path2 = uri3.getPath();
                int iIndexOf = path.indexOf("UTABTEST-ANY");
                String strSubstring = iIndexOf > 1 ? path.substring(0, iIndexOf - 1) : null;
                int i11 = iIndexOf + 12;
                String strSubstring2 = i11 < path.length() ? path.substring(i11) : null;
                if (!TextUtils.isEmpty(strSubstring)) {
                    path2 = path2.replace(strSubstring, "");
                }
                if (!TextUtils.isEmpty(strSubstring2) && (iLastIndexOf = path2.lastIndexOf(strSubstring2)) != -1) {
                    path2 = path2.substring(0, iLastIndexOf);
                }
                strReplace = uri2.toString().replace("/UTABTEST-ANY", path2);
            }
            return Uri.parse(strReplace);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("Utils", th2.getMessage(), th2);
            return null;
        }
    }

    /* renamed from: d */
    public static Application m66416d() throws NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
            Field declaredField = cls.getDeclaredField("mInitialApplication");
            declaredField.setAccessible(true);
            return (Application) declaredField.get(declaredMethod.invoke(null, null));
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static String m66417e(Uri uri) {
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme) || scheme.startsWith(OConstant.HTTP)) {
            scheme = OConstant.HTTP;
        }
        return scheme + StringUtils.PROCESS_POSTFIX_DELIMITER + uri.getAuthority() + StringUtils.PROCESS_POSTFIX_DELIMITER + uri.getPath();
    }

    /* renamed from: f */
    public static String m66418f(Collection collection, String str) {
        if (collection == null) {
            return null;
        }
        return m66419g(collection.toArray(), str);
    }

    /* renamed from: g */
    public static String m66419g(Object[] objArr, String str) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (i11 > 0 && str != null) {
                sb2.append(str);
            }
            Object obj = objArr[i11];
            if (obj != null) {
                sb2.append(obj.toString());
            }
        }
        return sb2.toString();
    }

    /* renamed from: h */
    public static int m66420h(int i11) {
        try {
            return Math.abs(f61316b.nextInt(i11));
        } catch (Exception unused) {
            return i11;
        }
    }

    /* renamed from: i */
    public static String[] m66421i(String str, String str2, boolean z11) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        int iCountTokens = stringTokenizer.countTokens();
        String[] strArr = new String[iCountTokens];
        for (int i11 = 0; i11 < iCountTokens; i11++) {
            if (z11) {
                strArr[i11] = stringTokenizer.nextToken().trim();
            } else {
                strArr[i11] = stringTokenizer.nextToken();
            }
        }
        return strArr;
    }

    /* renamed from: j */
    public static long[] m66422j(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int iCountTokens = stringTokenizer.countTokens();
        long[] jArr = new long[iCountTokens];
        for (int i11 = 0; i11 < iCountTokens; i11++) {
            jArr[i11] = Long.parseLong(stringTokenizer.nextToken());
        }
        return jArr;
    }

    /* renamed from: k */
    public static int m66423k(String str, int i11) {
        if (str != null && str.length() != 0) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
            }
        }
        return i11;
    }

    /* renamed from: l */
    public static long m66424l(String str) {
        return m66425m(str, 0L);
    }

    /* renamed from: m */
    public static long m66425m(String str, long j11) {
        if (str == null) {
            return j11;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j11;
        }
    }
}
