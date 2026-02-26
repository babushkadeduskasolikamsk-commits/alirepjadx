package p598s2;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.util.C1610e;
import p598s2.AbstractC21372a;

/* renamed from: s2.d */
/* loaded from: classes3.dex */
public abstract class AbstractC21375d {

    /* renamed from: a */
    public static final ThreadLocal f63320a = new ThreadLocal();

    /* renamed from: s2.d$a */
    public static class a {
        /* renamed from: a */
        public static boolean m68597a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    /* renamed from: s2.d$b */
    public static class b {
        /* renamed from: a */
        public static void m68598a(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    /* renamed from: a */
    public static boolean m68594a(Paint paint, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.m68597a(paint, str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float fMeasureText = paint.measureText("\udfffd");
        float fMeasureText2 = paint.measureText("m");
        float fMeasureText3 = paint.measureText(str);
        float fMeasureText4 = 0.0f;
        if (fMeasureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (fMeasureText3 > fMeasureText2 * 2.0f) {
                return false;
            }
            int i11 = 0;
            while (i11 < length) {
                int iCharCount = Character.charCount(str.codePointAt(i11)) + i11;
                fMeasureText4 += paint.measureText(str, i11, iCharCount);
                i11 = iCharCount;
            }
            if (fMeasureText3 >= fMeasureText4) {
                return false;
            }
        }
        if (fMeasureText3 != fMeasureText) {
            return true;
        }
        C1610e c1610eM68595b = m68595b();
        paint.getTextBounds("\udfffd", 0, 2, (Rect) c1610eM68595b.f6275a);
        paint.getTextBounds(str, 0, length, (Rect) c1610eM68595b.f6276b);
        return !((Rect) c1610eM68595b.f6275a).equals(c1610eM68595b.f6276b);
    }

    /* renamed from: b */
    public static C1610e m68595b() {
        ThreadLocal threadLocal = f63320a;
        C1610e c1610e = (C1610e) threadLocal.get();
        if (c1610e == null) {
            C1610e c1610e2 = new C1610e(new Rect(), new Rect());
            threadLocal.set(c1610e2);
            return c1610e2;
        }
        ((Rect) c1610e.f6275a).setEmpty();
        ((Rect) c1610e.f6276b).setEmpty();
        return c1610e;
    }

    /* renamed from: c */
    public static boolean m68596c(Paint paint, BlendModeCompat blendModeCompat) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.m68598a(paint, blendModeCompat != null ? AbstractC21372a.b.m68575a(blendModeCompat) : null);
            return true;
        }
        if (blendModeCompat == null) {
            paint.setXfermode(null);
            return true;
        }
        PorterDuff.Mode modeM68574a = AbstractC21372a.m68574a(blendModeCompat);
        paint.setXfermode(modeM68574a != null ? new PorterDuffXfermode(modeM68574a) : null);
        return modeM68574a != null;
    }
}
