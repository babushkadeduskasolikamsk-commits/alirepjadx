package p541r2;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p421n2.AbstractC19340d;

/* renamed from: r2.e */
/* loaded from: classes3.dex */
public abstract class AbstractC20619e {
    /* renamed from: a */
    public static a m65974a(a aVar, int i11, int i12, boolean z11, int i13) {
        return aVar != null ? aVar : z11 ? new a(i11, i13, i12) : new a(i11, i12);
    }

    /* renamed from: b */
    public static Shader m65975b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC19340d.f56687A);
        float fM65990j = AbstractC20623i.m65990j(typedArrayM65999s, xmlPullParser, "startX", AbstractC19340d.f56696J, 0.0f);
        float fM65990j2 = AbstractC20623i.m65990j(typedArrayM65999s, xmlPullParser, "startY", AbstractC19340d.f56697K, 0.0f);
        float fM65990j3 = AbstractC20623i.m65990j(typedArrayM65999s, xmlPullParser, "endX", AbstractC19340d.f56698L, 0.0f);
        float fM65990j4 = AbstractC20623i.m65990j(typedArrayM65999s, xmlPullParser, "endY", AbstractC19340d.f56699M, 0.0f);
        float fM65990j5 = AbstractC20623i.m65990j(typedArrayM65999s, xmlPullParser, "centerX", AbstractC19340d.f56691E, 0.0f);
        float fM65990j6 = AbstractC20623i.m65990j(typedArrayM65999s, xmlPullParser, "centerY", AbstractC19340d.f56692F, 0.0f);
        int iM65991k = AbstractC20623i.m65991k(typedArrayM65999s, xmlPullParser, "type", AbstractC19340d.f56690D, 0);
        int iM65986f = AbstractC20623i.m65986f(typedArrayM65999s, xmlPullParser, "startColor", AbstractC19340d.f56688B, 0);
        boolean zM65998r = AbstractC20623i.m65998r(xmlPullParser, "centerColor");
        int iM65986f2 = AbstractC20623i.m65986f(typedArrayM65999s, xmlPullParser, "centerColor", AbstractC19340d.f56695I, 0);
        int iM65986f3 = AbstractC20623i.m65986f(typedArrayM65999s, xmlPullParser, "endColor", AbstractC19340d.f56689C, 0);
        int iM65991k2 = AbstractC20623i.m65991k(typedArrayM65999s, xmlPullParser, "tileMode", AbstractC19340d.f56694H, 0);
        float fM65990j7 = AbstractC20623i.m65990j(typedArrayM65999s, xmlPullParser, "gradientRadius", AbstractC19340d.f56693G, 0.0f);
        typedArrayM65999s.recycle();
        a aVarM65974a = m65974a(m65976c(resources, xmlPullParser, attributeSet, theme), iM65986f, iM65986f3, zM65998r, iM65986f2);
        if (iM65991k != 1) {
            return iM65991k != 2 ? new LinearGradient(fM65990j, fM65990j2, fM65990j3, fM65990j4, aVarM65974a.f60735a, aVarM65974a.f60736b, m65977d(iM65991k2)) : new SweepGradient(fM65990j5, fM65990j6, aVarM65974a.f60735a, aVarM65974a.f60736b);
        }
        if (fM65990j7 > 0.0f) {
            return new RadialGradient(fM65990j5, fM65990j6, fM65990j7, aVarM65974a.f60735a, aVarM65974a.f60736b, m65977d(iM65991k2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        if (r4.size() <= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        return new p541r2.AbstractC20619e.a(r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        return null;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p541r2.AbstractC20619e.a m65976c(android.content.res.Resources r8, org.xmlpull.v1.XmlPullParser r9, android.util.AttributeSet r10, android.content.res.Resources.Theme r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            int r0 = r9.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L12:
            int r3 = r9.next()
            if (r3 == r1) goto L85
            int r5 = r9.getDepth()
            if (r5 >= r0) goto L21
            r6 = 3
            if (r3 == r6) goto L85
        L21:
            r6 = 2
            if (r3 == r6) goto L25
            goto L12
        L25:
            if (r5 > r0) goto L12
            java.lang.String r3 = r9.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L34
            goto L12
        L34:
            int[] r3 = p421n2.AbstractC19340d.f56700N
            android.content.res.TypedArray r3 = p541r2.AbstractC20623i.m65999s(r8, r11, r10, r3)
            int r5 = p421n2.AbstractC19340d.f56701O
            boolean r5 = r3.hasValue(r5)
            int r6 = p421n2.AbstractC19340d.f56702P
            boolean r6 = r3.hasValue(r6)
            if (r5 == 0) goto L6a
            if (r6 == 0) goto L6a
            int r5 = p421n2.AbstractC19340d.f56701O
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            int r6 = p421n2.AbstractC19340d.f56702P
            r7 = 0
            float r6 = r3.getFloat(r6, r7)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L12
        L6a:
            org.xmlpull.v1.XmlPullParserException r8 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r9 = r9.getPositionDescription()
            r10.append(r9)
            java.lang.String r9 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.<init>(r9)
            throw r8
        L85:
            int r8 = r4.size()
            if (r8 <= 0) goto L91
            r2.e$a r8 = new r2.e$a
            r8.<init>(r4, r2)
            return r8
        L91:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p541r2.AbstractC20619e.m65976c(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):r2.e$a");
    }

    /* renamed from: d */
    public static Shader.TileMode m65977d(int i11) {
        return i11 != 1 ? i11 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }

    /* renamed from: r2.e$a */
    public static final class a {

        /* renamed from: a */
        public final int[] f60735a;

        /* renamed from: b */
        public final float[] f60736b;

        public a(List list, List list2) {
            int size = list.size();
            this.f60735a = new int[size];
            this.f60736b = new float[size];
            for (int i11 = 0; i11 < size; i11++) {
                this.f60735a[i11] = ((Integer) list.get(i11)).intValue();
                this.f60736b[i11] = ((Float) list2.get(i11)).floatValue();
            }
        }

        public a(int i11, int i12) {
            this.f60735a = new int[]{i11, i12};
            this.f60736b = new float[]{0.0f, 1.0f};
        }

        public a(int i11, int i12, int i13) {
            this.f60735a = new int[]{i11, i12, i13};
            this.f60736b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
