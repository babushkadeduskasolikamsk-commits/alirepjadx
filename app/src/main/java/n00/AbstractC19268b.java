package n00;

import d00.AbstractC13904k;

/* renamed from: n00.b */
/* loaded from: classes5.dex */
public abstract class AbstractC19268b {
    /* renamed from: a */
    public static boolean m61900a(int[] iArr, int i11) {
        if (iArr != null) {
            for (int i12 : iArr) {
                if (i12 == i11) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m61901b(Object[] objArr, Object obj) {
        int length = objArr != null ? objArr.length : 0;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            if (!AbstractC13904k.m49313a(objArr[i11], obj)) {
                i11++;
            } else if (i11 >= 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static void m61902c(StringBuilder sb2, double[] dArr) {
        int length = dArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append(dArr[i11]);
        }
    }

    /* renamed from: d */
    public static void m61903d(StringBuilder sb2, float[] fArr) {
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append(fArr[i11]);
        }
    }

    /* renamed from: e */
    public static void m61904e(StringBuilder sb2, int[] iArr) {
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append(iArr[i11]);
        }
    }

    /* renamed from: f */
    public static void m61905f(StringBuilder sb2, long[] jArr) {
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append(jArr[i11]);
        }
    }

    /* renamed from: g */
    public static void m61906g(StringBuilder sb2, Object[] objArr) {
        int length = objArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append(objArr[i11]);
        }
    }

    /* renamed from: h */
    public static void m61907h(StringBuilder sb2, boolean[] zArr) {
        int length = zArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append(zArr[i11]);
        }
    }

    /* renamed from: i */
    public static void m61908i(StringBuilder sb2, String[] strArr) {
        int length = strArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append("\"");
            sb2.append(strArr[i11]);
            sb2.append("\"");
        }
    }
}
