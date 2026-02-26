package p412m8;

import android.graphics.Color;
import android.text.TextUtils;
import p261h8.AbstractC15061f;

/* renamed from: m8.f */
/* loaded from: classes4.dex */
public abstract class AbstractC19055f {
    /* renamed from: a */
    public static boolean m61097a(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return z11;
        }
        try {
            return Boolean.parseBoolean(str);
        } catch (Exception e11) {
            AbstractC15061f.m52608a("SafeParser", e11.getMessage(), new Object[0]);
            return z11;
        }
    }

    /* renamed from: b */
    public static int m61098b(String str, int i11) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String[] strArrSplit = str.split("\\|");
                if (strArrSplit.length == 1) {
                    return Color.parseColor(str);
                }
                if (strArrSplit.length > 1) {
                    return Color.parseColor(strArrSplit[0]);
                }
            } catch (Exception e11) {
                AbstractC15061f.m52608a("SafeParser", e11.getMessage(), new Object[0]);
                return i11;
            }
        }
        return i11;
    }

    /* renamed from: c */
    public static float m61099c(String str, float f11) {
        if (TextUtils.isEmpty(str)) {
            return f11;
        }
        try {
            return Float.parseFloat(str);
        } catch (Exception e11) {
            AbstractC15061f.m52608a("SafeParser", e11.getMessage(), new Object[0]);
            return f11;
        }
    }

    /* renamed from: d */
    public static int m61100d(String str, int i11) {
        return (int) m61099c(str, i11);
    }
}
