package p257h4;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p541r2.AbstractC20623i;
import p598s2.AbstractC21376e;

/* renamed from: h4.e */
/* loaded from: classes3.dex */
public abstract class AbstractC15036e {

    /* renamed from: h4.e$a */
    public static class a implements TypeEvaluator {

        /* renamed from: a */
        public AbstractC21376e.b[] f44488a;

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC21376e.b[] evaluate(float f11, AbstractC21376e.b[] bVarArr, AbstractC21376e.b[] bVarArr2) {
            if (!AbstractC21376e.m68600b(bVarArr, bVarArr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!AbstractC21376e.m68600b(this.f44488a, bVarArr)) {
                this.f44488a = AbstractC21376e.m68604f(bVarArr);
            }
            for (int i11 = 0; i11 < bVarArr.length; i11++) {
                this.f44488a[i11].m68613d(bVarArr[i11], bVarArr2[i11], f11);
            }
            return this.f44488a;
        }
    }

    /* renamed from: a */
    public static Animator m52530a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f11) {
        return m52531b(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c6, code lost:
    
        if (r18 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c8, code lost:
    
        if (r10 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ca, code lost:
    
        r13 = new android.animation.Animator[r10.size()];
        r14 = r10.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d8, code lost:
    
        if (r14.hasNext() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00da, code lost:
    
        r13[r11] = (android.animation.Animator) r14.next();
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e6, code lost:
    
        if (r19 != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e8, code lost:
    
        r18.playTogether(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00eb, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ec, code lost:
    
        r18.playSequentially(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ef, code lost:
    
        return r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.animation.Animator m52531b(android.content.Context r13, android.content.res.Resources r14, android.content.res.Resources.Theme r15, org.xmlpull.v1.XmlPullParser r16, android.util.AttributeSet r17, android.animation.AnimatorSet r18, int r19, float r20) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p257h4.AbstractC15036e.m52531b(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    /* renamed from: c */
    public static Keyframe m52532c(Keyframe keyframe, float f11) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f11) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f11) : Keyframe.ofObject(f11);
    }

    /* renamed from: d */
    public static void m52533d(Keyframe[] keyframeArr, float f11, int i11, int i12) {
        float f12 = f11 / ((i12 - i11) + 2);
        while (i11 <= i12) {
            keyframeArr[i11].setFraction(keyframeArr[i11 - 1].getFraction() + f12);
            i11++;
        }
    }

    /* renamed from: e */
    public static PropertyValuesHolder m52534e(TypedArray typedArray, int i11, int i12, int i13, String str) {
        PropertyValuesHolder propertyValuesHolderOfFloat;
        TypedValue typedValuePeekValue = typedArray.peekValue(i12);
        boolean z11 = typedValuePeekValue != null;
        int i14 = z11 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i13);
        boolean z12 = typedValuePeekValue2 != null;
        int i15 = z12 ? typedValuePeekValue2.type : 0;
        if (i11 == 4) {
            i11 = ((z11 && m52537h(i14)) || (z12 && m52537h(i15))) ? 3 : 0;
        }
        boolean z13 = i11 == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i11 != 2) {
            C15037f c15037fM52550a = i11 == 3 ? C15037f.m52550a() : null;
            if (z13) {
                if (z11) {
                    float dimension = i14 == 5 ? typedArray.getDimension(i12, 0.0f) : typedArray.getFloat(i12, 0.0f);
                    if (z12) {
                        propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i15 == 5 ? typedArray.getDimension(i13, 0.0f) : typedArray.getFloat(i13, 0.0f));
                    } else {
                        propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i15 == 5 ? typedArray.getDimension(i13, 0.0f) : typedArray.getFloat(i13, 0.0f));
                }
                propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
            } else if (z11) {
                int dimension2 = i14 == 5 ? (int) typedArray.getDimension(i12, 0.0f) : m52537h(i14) ? typedArray.getColor(i12, 0) : typedArray.getInt(i12, 0);
                if (z12) {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, dimension2, i15 == 5 ? (int) typedArray.getDimension(i13, 0.0f) : m52537h(i15) ? typedArray.getColor(i13, 0) : typedArray.getInt(i13, 0));
                } else {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z12) {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i15 == 5 ? (int) typedArray.getDimension(i13, 0.0f) : m52537h(i15) ? typedArray.getColor(i13, 0) : typedArray.getInt(i13, 0));
            }
            if (propertyValuesHolderOfInt != null && c15037fM52550a != null) {
                propertyValuesHolderOfInt.setEvaluator(c15037fM52550a);
            }
            return propertyValuesHolderOfInt;
        }
        String string = typedArray.getString(i12);
        String string2 = typedArray.getString(i13);
        AbstractC21376e.b[] bVarArrM68602d = AbstractC21376e.m68602d(string);
        AbstractC21376e.b[] bVarArrM68602d2 = AbstractC21376e.m68602d(string2);
        if (bVarArrM68602d != null || bVarArrM68602d2 != null) {
            if (bVarArrM68602d != null) {
                a aVar = new a();
                if (bVarArrM68602d2 == null) {
                    return PropertyValuesHolder.ofObject(str, aVar, bVarArrM68602d);
                }
                if (AbstractC21376e.m68600b(bVarArrM68602d, bVarArrM68602d2)) {
                    return PropertyValuesHolder.ofObject(str, aVar, bVarArrM68602d, bVarArrM68602d2);
                }
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            }
            if (bVarArrM68602d2 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), bVarArrM68602d2);
            }
        }
        return null;
    }

    /* renamed from: f */
    public static int m52535f(TypedArray typedArray, int i11, int i12) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i11);
        boolean z11 = typedValuePeekValue != null;
        int i13 = z11 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i12);
        boolean z12 = typedValuePeekValue2 != null;
        int i14 = z12 ? typedValuePeekValue2.type : 0;
        if (z11 && m52537h(i13)) {
            return 3;
        }
        return (z12 && m52537h(i14)) ? 3 : 0;
    }

    /* renamed from: g */
    public static int m52536g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC15032a.f44468j);
        int i11 = 0;
        TypedValue typedValueM66000t = AbstractC20623i.m66000t(typedArrayM65999s, xmlPullParser, "value", 0);
        if (typedValueM66000t != null && m52537h(typedValueM66000t.type)) {
            i11 = 3;
        }
        typedArrayM65999s.recycle();
        return i11;
    }

    /* renamed from: h */
    public static boolean m52537h(int i11) {
        return i11 >= 28 && i11 <= 31;
    }

    /* renamed from: i */
    public static Animator m52538i(Context context, int i11) {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i11) : m52539j(context, context.getResources(), context.getTheme(), i11);
    }

    /* renamed from: j */
    public static Animator m52539j(Context context, Resources resources, Resources.Theme theme, int i11) {
        return m52540k(context, resources, theme, i11, 1.0f);
    }

    /* renamed from: k */
    public static Animator m52540k(Context context, Resources resources, Resources.Theme theme, int i11, float f11) {
        XmlResourceParser animation = null;
        try {
            try {
                try {
                    animation = resources.getAnimation(i11);
                    return m52530a(context, resources, theme, animation, f11);
                } catch (XmlPullParserException e11) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i11));
                    notFoundException.initCause(e11);
                    throw notFoundException;
                }
            } catch (IOException e12) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i11));
                notFoundException2.initCause(e12);
                throw notFoundException2;
            }
        } finally {
            if (animation != null) {
                animation.close();
            }
        }
    }

    /* renamed from: l */
    public static ValueAnimator m52541l(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f11, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC15032a.f44465g);
        TypedArray typedArrayM65999s2 = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC15032a.f44469k);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        m52546q(valueAnimator, typedArrayM65999s, typedArrayM65999s2, f11, xmlPullParser);
        int iM65992l = AbstractC20623i.m65992l(typedArrayM65999s, xmlPullParser, "interpolator", 0, 0);
        if (iM65992l > 0) {
            valueAnimator.setInterpolator(AbstractC15035d.m52529a(context, iM65992l));
        }
        typedArrayM65999s.recycle();
        if (typedArrayM65999s2 != null) {
            typedArrayM65999s2.recycle();
        }
        return valueAnimator;
    }

    /* renamed from: m */
    public static Keyframe m52542m(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i11, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC15032a.f44468j);
        float fM65990j = AbstractC20623i.m65990j(typedArrayM65999s, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue typedValueM66000t = AbstractC20623i.m66000t(typedArrayM65999s, xmlPullParser, "value", 0);
        boolean z11 = typedValueM66000t != null;
        if (i11 == 4) {
            i11 = (z11 && m52537h(typedValueM66000t.type)) ? 3 : 0;
        }
        Keyframe keyframeOfInt = z11 ? i11 != 0 ? (i11 == 1 || i11 == 3) ? Keyframe.ofInt(fM65990j, AbstractC20623i.m65991k(typedArrayM65999s, xmlPullParser, "value", 0, 0)) : null : Keyframe.ofFloat(fM65990j, AbstractC20623i.m65990j(typedArrayM65999s, xmlPullParser, "value", 0, 0.0f)) : i11 == 0 ? Keyframe.ofFloat(fM65990j) : Keyframe.ofInt(fM65990j);
        int iM65992l = AbstractC20623i.m65992l(typedArrayM65999s, xmlPullParser, "interpolator", 1, 0);
        if (iM65992l > 0) {
            keyframeOfInt.setInterpolator(AbstractC15035d.m52529a(context, iM65992l));
        }
        typedArrayM65999s.recycle();
        return keyframeOfInt;
    }

    /* renamed from: n */
    public static ObjectAnimator m52543n(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f11, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        m52541l(context, resources, theme, attributeSet, objectAnimator, f11, xmlPullParser);
        return objectAnimator;
    }

    /* renamed from: o */
    public static PropertyValuesHolder m52544o(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i11) throws XmlPullParserException, IOException {
        int size;
        Context context2;
        Resources.Theme theme2;
        XmlPullParser xmlPullParser2;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i11 == 4) {
                    i11 = m52536g(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                int i12 = i11;
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
                Keyframe keyframeM52542m = m52542m(context2, resources, theme2, Xml.asAttributeSet(xmlPullParser), i12, xmlPullParser2);
                if (keyframeM52542m != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(keyframeM52542m);
                }
                xmlPullParser2.next();
                i11 = i12;
            } else {
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
            }
            context = context2;
            theme = theme2;
            xmlPullParser = xmlPullParser2;
        }
        if (arrayList == null || (size = arrayList.size()) <= 0) {
            return null;
        }
        Keyframe keyframe = (Keyframe) arrayList.get(0);
        Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
        float fraction = keyframe2.getFraction();
        if (fraction < 1.0f) {
            if (fraction < 0.0f) {
                keyframe2.setFraction(1.0f);
            } else {
                arrayList.add(arrayList.size(), m52532c(keyframe2, 1.0f));
                size++;
            }
        }
        float fraction2 = keyframe.getFraction();
        if (fraction2 != 0.0f) {
            if (fraction2 < 0.0f) {
                keyframe.setFraction(0.0f);
            } else {
                arrayList.add(0, m52532c(keyframe, 0.0f));
                size++;
            }
        }
        Keyframe[] keyframeArr = new Keyframe[size];
        arrayList.toArray(keyframeArr);
        for (int i13 = 0; i13 < size; i13++) {
            Keyframe keyframe3 = keyframeArr[i13];
            if (keyframe3.getFraction() < 0.0f) {
                if (i13 == 0) {
                    keyframe3.setFraction(0.0f);
                } else {
                    int i14 = size - 1;
                    if (i13 == i14) {
                        keyframe3.setFraction(1.0f);
                    } else {
                        int i15 = i13;
                        for (int i16 = i13 + 1; i16 < i14 && keyframeArr[i16].getFraction() < 0.0f; i16++) {
                            i15 = i16;
                        }
                        m52533d(keyframeArr, keyframeArr[i15 + 1].getFraction() - keyframeArr[i13 - 1].getFraction(), i13, i15);
                    }
                }
            }
        }
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
        if (i11 == 3) {
            propertyValuesHolderOfKeyframe.setEvaluator(C15037f.m52550a());
        }
        return propertyValuesHolderOfKeyframe;
    }

    /* renamed from: p */
    public static PropertyValuesHolder[] m52545p(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int i11;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser2.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser2.next();
            } else {
                if (xmlPullParser2.getName().equals("propertyValuesHolder")) {
                    TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC15032a.f44467i);
                    String strM65993m = AbstractC20623i.m65993m(typedArrayM65999s, xmlPullParser2, "propertyName", 3);
                    int iM65991k = AbstractC20623i.m65991k(typedArrayM65999s, xmlPullParser2, "valueType", 2, 4);
                    PropertyValuesHolder propertyValuesHolderM52544o = m52544o(context, resources, theme, xmlPullParser2, strM65993m, iM65991k);
                    if (propertyValuesHolderM52544o == null) {
                        propertyValuesHolderM52544o = m52534e(typedArrayM65999s, iM65991k, 0, 1, strM65993m);
                    }
                    if (propertyValuesHolderM52544o != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(propertyValuesHolderM52544o);
                    }
                    typedArrayM65999s.recycle();
                }
                xmlPullParser.next();
                xmlPullParser2 = xmlPullParser;
            }
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[size];
        for (i11 = 0; i11 < size; i11++) {
            propertyValuesHolderArr[i11] = (PropertyValuesHolder) arrayList.get(i11);
        }
        return propertyValuesHolderArr;
    }

    /* renamed from: q */
    public static void m52546q(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f11, XmlPullParser xmlPullParser) {
        long jM65991k = AbstractC20623i.m65991k(typedArray, xmlPullParser, "duration", 1, 300);
        long jM65991k2 = AbstractC20623i.m65991k(typedArray, xmlPullParser, "startOffset", 2, 0);
        int iM65991k = AbstractC20623i.m65991k(typedArray, xmlPullParser, "valueType", 7, 4);
        if (AbstractC20623i.m65998r(xmlPullParser, "valueFrom") && AbstractC20623i.m65998r(xmlPullParser, "valueTo")) {
            if (iM65991k == 4) {
                iM65991k = m52535f(typedArray, 5, 6);
            }
            PropertyValuesHolder propertyValuesHolderM52534e = m52534e(typedArray, iM65991k, 5, 6, "");
            if (propertyValuesHolderM52534e != null) {
                valueAnimator.setValues(propertyValuesHolderM52534e);
            }
        }
        valueAnimator.setDuration(jM65991k);
        valueAnimator.setStartDelay(jM65991k2);
        valueAnimator.setRepeatCount(AbstractC20623i.m65991k(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(AbstractC20623i.m65991k(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            m52547r(valueAnimator, typedArray2, iM65991k, f11, xmlPullParser);
        }
    }

    /* renamed from: r */
    public static void m52547r(ValueAnimator valueAnimator, TypedArray typedArray, int i11, float f11, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String strM65993m = AbstractC20623i.m65993m(typedArray, xmlPullParser, "pathData", 1);
        if (strM65993m == null) {
            objectAnimator.setPropertyName(AbstractC20623i.m65993m(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String strM65993m2 = AbstractC20623i.m65993m(typedArray, xmlPullParser, "propertyXName", 2);
        String strM65993m3 = AbstractC20623i.m65993m(typedArray, xmlPullParser, "propertyYName", 3);
        if (i11 != 2) {
        }
        if (strM65993m2 != null || strM65993m3 != null) {
            m52548s(AbstractC21376e.m68603e(strM65993m), objectAnimator, f11 * 0.5f, strM65993m2, strM65993m3);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    /* renamed from: s */
    public static void m52548s(Path path, ObjectAnimator objectAnimator, float f11, String str, String str2) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f12 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float length = 0.0f;
        do {
            length += pathMeasure.getLength();
            arrayList.add(Float.valueOf(length));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int iMin = Math.min(100, ((int) (length / f11)) + 1);
        float[] fArr = new float[iMin];
        float[] fArr2 = new float[iMin];
        float[] fArr3 = new float[2];
        float f13 = length / (iMin - 1);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= iMin) {
                break;
            }
            pathMeasure2.getPosTan(f12 - ((Float) arrayList.get(i12)).floatValue(), fArr3, null);
            fArr[i11] = fArr3[0];
            fArr2[i11] = fArr3[1];
            f12 += f13;
            int i13 = i12 + 1;
            if (i13 < arrayList.size() && f12 > ((Float) arrayList.get(i13)).floatValue()) {
                pathMeasure2.nextContour();
                i12 = i13;
            }
            i11++;
        }
        PropertyValuesHolder propertyValuesHolderOfFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (propertyValuesHolderOfFloat == null) {
            objectAnimator.setValues(propertyValuesHolderOfFloat2);
        } else if (propertyValuesHolderOfFloat2 == null) {
            objectAnimator.setValues(propertyValuesHolderOfFloat);
        } else {
            objectAnimator.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
        }
    }
}
