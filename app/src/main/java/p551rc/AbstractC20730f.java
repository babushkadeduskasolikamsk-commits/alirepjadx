package p551rc;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;

/* renamed from: rc.f */
/* loaded from: classes4.dex */
public abstract class AbstractC20730f {
    /* renamed from: a */
    public static String m66369a(int i11, int i12, String str) {
        if (i11 < 0) {
            return m66379k("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return m66379k("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException("negative size: " + i12);
    }

    /* renamed from: b */
    public static String m66370b(int i11, int i12, int i13) {
        return (i11 < 0 || i11 > i13) ? m66369a(i11, i13, "start index") : (i12 < 0 || i12 > i13) ? m66369a(i12, i13, "end index") : m66379k("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
    }

    /* renamed from: c */
    public static void m66371c(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: d */
    public static void m66372d(boolean z11, Object obj) {
        if (!z11) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: e */
    public static void m66373e(boolean z11, String str, Object... objArr) {
        if (!z11) {
            throw new IllegalArgumentException(m66379k(str, objArr));
        }
    }

    /* renamed from: f */
    public static Object m66374f(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: g */
    public static Object m66375g(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* renamed from: h */
    public static void m66376h(int i11, int i12, int i13) {
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            throw new IndexOutOfBoundsException(m66370b(i11, i12, i13));
        }
    }

    /* renamed from: i */
    public static void m66377i(boolean z11) {
        if (!z11) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: j */
    public static void m66378j(boolean z11, String str, Object... objArr) {
        if (!z11) {
            throw new IllegalStateException(m66379k(str, objArr));
        }
    }

    /* renamed from: k */
    public static String m66379k(String str, Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + (objArr.length * 16));
        int i11 = 0;
        int i12 = 0;
        while (i11 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i12)) != -1) {
            sb2.append(strValueOf.substring(i12, iIndexOf));
            sb2.append(objArr[i11]);
            i12 = iIndexOf + 2;
            i11++;
        }
        sb2.append(strValueOf.substring(i12));
        if (i11 < objArr.length) {
            sb2.append(" [");
            sb2.append(objArr[i11]);
            for (int i13 = i11 + 1; i13 < objArr.length; i13++) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                sb2.append(objArr[i13]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }
}
