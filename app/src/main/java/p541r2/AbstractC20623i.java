package p541r2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: r2.i */
/* loaded from: classes3.dex */
public abstract class AbstractC20623i {
    /* renamed from: a */
    public static int m65981a(Context context, int i11, int i12) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i11, typedValue, true);
        return typedValue.resourceId != 0 ? i11 : i12;
    }

    /* renamed from: b */
    public static boolean m65982b(TypedArray typedArray, int i11, int i12, boolean z11) {
        return typedArray.getBoolean(i11, typedArray.getBoolean(i12, z11));
    }

    /* renamed from: c */
    public static Drawable m65983c(TypedArray typedArray, int i11, int i12) {
        Drawable drawable = typedArray.getDrawable(i11);
        return drawable == null ? typedArray.getDrawable(i12) : drawable;
    }

    /* renamed from: d */
    public static int m65984d(TypedArray typedArray, int i11, int i12, int i13) {
        return typedArray.getInt(i11, typedArray.getInt(i12, i13));
    }

    /* renamed from: e */
    public static boolean m65985e(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i11, boolean z11) {
        return !m65998r(xmlPullParser, str) ? z11 : typedArray.getBoolean(i11, z11);
    }

    /* renamed from: f */
    public static int m65986f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i11, int i12) {
        return !m65998r(xmlPullParser, str) ? i12 : typedArray.getColor(i11, i12);
    }

    /* renamed from: g */
    public static ColorStateList m65987g(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i11) {
        if (!m65998r(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i11, typedValue);
        int i12 = typedValue.type;
        if (i12 != 2) {
            return (i12 < 28 || i12 > 31) ? AbstractC20617c.m65957d(typedArray.getResources(), typedArray.getResourceId(i11, 0), theme) : m65988h(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i11 + ": " + typedValue);
    }

    /* renamed from: h */
    public static ColorStateList m65988h(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    /* renamed from: i */
    public static C20618d m65989i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i11, int i12) {
        if (m65998r(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i11, typedValue);
            int i13 = typedValue.type;
            if (i13 >= 28 && i13 <= 31) {
                return C20618d.m65963b(typedValue.data);
            }
            C20618d c20618dM65966g = C20618d.m65966g(typedArray.getResources(), typedArray.getResourceId(i11, 0), theme);
            if (c20618dM65966g != null) {
                return c20618dM65966g;
            }
        }
        return C20618d.m65963b(i12);
    }

    /* renamed from: j */
    public static float m65990j(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i11, float f11) {
        return !m65998r(xmlPullParser, str) ? f11 : typedArray.getFloat(i11, f11);
    }

    /* renamed from: k */
    public static int m65991k(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i11, int i12) {
        return !m65998r(xmlPullParser, str) ? i12 : typedArray.getInt(i11, i12);
    }

    /* renamed from: l */
    public static int m65992l(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i11, int i12) {
        return !m65998r(xmlPullParser, str) ? i12 : typedArray.getResourceId(i11, i12);
    }

    /* renamed from: m */
    public static String m65993m(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i11) {
        if (m65998r(xmlPullParser, str)) {
            return typedArray.getString(i11);
        }
        return null;
    }

    /* renamed from: n */
    public static int m65994n(TypedArray typedArray, int i11, int i12, int i13) {
        return typedArray.getResourceId(i11, typedArray.getResourceId(i12, i13));
    }

    /* renamed from: o */
    public static String m65995o(TypedArray typedArray, int i11, int i12) {
        String string = typedArray.getString(i11);
        return string == null ? typedArray.getString(i12) : string;
    }

    /* renamed from: p */
    public static CharSequence m65996p(TypedArray typedArray, int i11, int i12) {
        CharSequence text = typedArray.getText(i11);
        return text == null ? typedArray.getText(i12) : text;
    }

    /* renamed from: q */
    public static CharSequence[] m65997q(TypedArray typedArray, int i11, int i12) {
        CharSequence[] textArray = typedArray.getTextArray(i11);
        return textArray == null ? typedArray.getTextArray(i12) : textArray;
    }

    /* renamed from: r */
    public static boolean m65998r(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* renamed from: s */
    public static TypedArray m65999s(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* renamed from: t */
    public static TypedValue m66000t(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i11) {
        if (m65998r(xmlPullParser, str)) {
            return typedArray.peekValue(i11);
        }
        return null;
    }
}
