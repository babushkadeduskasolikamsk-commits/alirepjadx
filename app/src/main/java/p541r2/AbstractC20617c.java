package p541r2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import kotlin.KotlinVersion;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p421n2.AbstractC19337a;
import p421n2.AbstractC19340d;
import p695w2.AbstractC22626a;

/* renamed from: r2.c */
/* loaded from: classes.dex */
public abstract class AbstractC20617c {

    /* renamed from: a */
    public static final ThreadLocal f60731a = new ThreadLocal();

    /* renamed from: a */
    public static ColorStateList m65954a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m65955b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* renamed from: b */
    public static ColorStateList m65955b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return m65958e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    /* renamed from: c */
    public static TypedValue m65956c() {
        ThreadLocal threadLocal = f60731a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: d */
    public static ColorStateList m65957d(Resources resources, int i11, Resources.Theme theme) {
        try {
            return m65954a(resources, resources.getXml(i11), theme);
        } catch (Exception e11) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e11);
            return null;
        }
    }

    /* renamed from: e */
    public static ColorStateList m65958e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        Resources resources2 = resources;
        int i11 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrM65978a = new int[20];
        int i12 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i11 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM65961h = m65961h(resources2, theme, attributeSet, AbstractC19340d.f56704b);
                int resourceId = typedArrayM65961h.getResourceId(AbstractC19340d.f56705c, -1);
                if (resourceId == -1 || m65959f(resources2, resourceId)) {
                    color = typedArrayM65961h.getColor(AbstractC19340d.f56705c, -65281);
                } else {
                    try {
                        color = m65954a(resources2, resources2.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayM65961h.getColor(AbstractC19340d.f56705c, -65281);
                    }
                }
                float f11 = 1.0f;
                if (typedArrayM65961h.hasValue(AbstractC19340d.f56706d)) {
                    f11 = typedArrayM65961h.getFloat(AbstractC19340d.f56706d, 1.0f);
                } else if (typedArrayM65961h.hasValue(AbstractC19340d.f56708f)) {
                    f11 = typedArrayM65961h.getFloat(AbstractC19340d.f56708f, 1.0f);
                }
                float f12 = (Build.VERSION.SDK_INT < 31 || !typedArrayM65961h.hasValue(AbstractC19340d.f56707e)) ? typedArrayM65961h.getFloat(AbstractC19340d.f56709g, -1.0f) : typedArrayM65961h.getFloat(AbstractC19340d.f56707e, -1.0f);
                typedArrayM65961h.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i13 = 0;
                for (int i14 = 0; i14 < attributeCount; i14++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i14);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != AbstractC19337a.f56637a && attributeNameResource != AbstractC19337a.f56638b) {
                        int i15 = i13 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i14, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i13] = attributeNameResource;
                        i13 = i15;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i13);
                iArrM65978a = AbstractC20620f.m65978a(iArrM65978a, i12, m65960g(color, f11, f12));
                iArr = (int[][]) AbstractC20620f.m65979b(iArr, i12, iArrTrimStateSet);
                i12++;
            }
            i11 = 1;
            resources2 = resources;
        }
        int[] iArr3 = new int[i12];
        int[][] iArr4 = new int[i12][];
        System.arraycopy(iArrM65978a, 0, iArr3, 0, i12);
        System.arraycopy(iArr, 0, iArr4, 0, i12);
        return new ColorStateList(iArr4, iArr3);
    }

    /* renamed from: f */
    public static boolean m65959f(Resources resources, int i11) throws Resources.NotFoundException {
        TypedValue typedValueM65956c = m65956c();
        resources.getValue(i11, typedValueM65956c, true);
        int i12 = typedValueM65956c.type;
        return i12 >= 28 && i12 <= 31;
    }

    /* renamed from: g */
    public static int m65960g(int i11, float f11, float f12) {
        boolean z11 = f12 >= 0.0f && f12 <= 100.0f;
        if (f11 == 1.0f && !z11) {
            return i11;
        }
        int iM72048c = AbstractC22626a.m72048c((int) ((Color.alpha(i11) * f11) + 0.5f), 0, KotlinVersion.MAX_COMPONENT_VALUE);
        if (z11) {
            C20615a c20615aM65931c = C20615a.m65931c(i11);
            i11 = C20615a.m65935m(c20615aM65931c.m65941j(), c20615aM65931c.m65940i(), f12);
        }
        return (i11 & 16777215) | (iM72048c << 24);
    }

    /* renamed from: h */
    public static TypedArray m65961h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
