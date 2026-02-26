package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCCore;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p315j$.util.concurrent.ConcurrentHashMap;
import p378l0.AbstractC18824j;

/* renamed from: androidx.appcompat.widget.s */
/* loaded from: classes.dex */
public class C0670s {

    /* renamed from: l */
    public static final RectF f2458l = new RectF();

    /* renamed from: m */
    public static ConcurrentHashMap f2459m = new ConcurrentHashMap();

    /* renamed from: a */
    public int f2460a = 0;

    /* renamed from: b */
    public boolean f2461b = false;

    /* renamed from: c */
    public float f2462c = -1.0f;

    /* renamed from: d */
    public float f2463d = -1.0f;

    /* renamed from: e */
    public float f2464e = -1.0f;

    /* renamed from: f */
    public int[] f2465f = new int[0];

    /* renamed from: g */
    public boolean f2466g = false;

    /* renamed from: h */
    public TextPaint f2467h;

    /* renamed from: i */
    public final TextView f2468i;

    /* renamed from: j */
    public final Context f2469j;

    /* renamed from: k */
    public final d f2470k;

    /* renamed from: androidx.appcompat.widget.s$a */
    /* loaded from: classes3.dex */
    public static final class a {
        /* renamed from: a */
        public static StaticLayout m2437a(CharSequence charSequence, Layout.Alignment alignment, int i11, int i12, TextView textView, TextPaint textPaint, d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i11);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i12 == -1) {
                i12 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i12);
            try {
                dVar.mo2438a(builderObtain, textView);
            } catch (ClassCastException unused) {
            }
            return builderObtain.build();
        }
    }

    /* renamed from: androidx.appcompat.widget.s$b */
    public static class b extends d {
        @Override // androidx.appcompat.widget.C0670s.d
        /* renamed from: a */
        public void mo2438a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) C0670s.m2412m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* renamed from: androidx.appcompat.widget.s$c */
    public static class c extends b {
        @Override // androidx.appcompat.widget.C0670s.b, androidx.appcompat.widget.C0670s.d
        /* renamed from: a */
        public void mo2438a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.C0670s.d
        /* renamed from: b */
        public boolean mo2439b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* renamed from: androidx.appcompat.widget.s$d */
    public static class d {
        /* renamed from: a */
        public void mo2438a(StaticLayout.Builder builder, TextView textView) {
        }

        /* renamed from: b */
        public boolean mo2439b(TextView textView) {
            return ((Boolean) C0670s.m2412m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    public C0670s(TextView textView) {
        this.f2468i = textView;
        this.f2469j = textView.getContext();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            this.f2470k = new c();
        } else if (i11 >= 23) {
            this.f2470k = new b();
        } else {
            this.f2470k = new d();
        }
    }

    /* renamed from: k */
    public static Method m2411k(String str) throws SecurityException {
        try {
            Method declaredMethod = (Method) f2459m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                f2459m.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: m */
    public static Object m2412m(Object obj, String str, Object obj2) {
        try {
            return m2411k(str).invoke(obj, null);
        } catch (Exception unused) {
            return obj2;
        }
    }

    /* renamed from: a */
    public void m2413a() {
        if (m2424n()) {
            if (this.f2461b) {
                if (this.f2468i.getMeasuredHeight() <= 0 || this.f2468i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f2470k.mo2439b(this.f2468i) ? UCCore.VERIFY_POLICY_WITH_MD5 : (this.f2468i.getMeasuredWidth() - this.f2468i.getTotalPaddingLeft()) - this.f2468i.getTotalPaddingRight();
                int height = (this.f2468i.getHeight() - this.f2468i.getCompoundPaddingBottom()) - this.f2468i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f2458l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM2417e = m2417e(rectF);
                        if (fM2417e != this.f2468i.getTextSize()) {
                            m2430t(0, fM2417e);
                        }
                    } finally {
                    }
                }
            }
            this.f2461b = true;
        }
    }

    /* renamed from: b */
    public final int[] m2414b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i11 : iArr) {
                if (i11 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i11)) < 0) {
                    arrayList.add(Integer.valueOf(i11));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i12 = 0; i12 < size; i12++) {
                    iArr2[i12] = ((Integer) arrayList.get(i12)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* renamed from: c */
    public final void m2415c() {
        this.f2460a = 0;
        this.f2463d = -1.0f;
        this.f2464e = -1.0f;
        this.f2462c = -1.0f;
        this.f2465f = new int[0];
        this.f2461b = false;
    }

    /* renamed from: d */
    public StaticLayout m2416d(CharSequence charSequence, Layout.Alignment alignment, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.m2437a(charSequence, alignment, i11, i12, this.f2468i, this.f2467h, this.f2470k);
        }
        return new StaticLayout(charSequence, this.f2467h, i11, alignment, this.f2468i.getLineSpacingMultiplier(), this.f2468i.getLineSpacingExtra(), this.f2468i.getIncludeFontPadding());
    }

    /* renamed from: e */
    public final int m2417e(RectF rectF) {
        int length = this.f2465f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i11 = 1;
        int i12 = length - 1;
        int i13 = 0;
        while (i11 <= i12) {
            int i14 = (i11 + i12) / 2;
            if (m2434x(this.f2465f[i14], rectF)) {
                int i15 = i14 + 1;
                i13 = i11;
                i11 = i15;
            } else {
                i13 = i14 - 1;
                i12 = i13;
            }
        }
        return this.f2465f[i13];
    }

    /* renamed from: f */
    public int m2418f() {
        return Math.round(this.f2464e);
    }

    /* renamed from: g */
    public int m2419g() {
        return Math.round(this.f2463d);
    }

    /* renamed from: h */
    public int m2420h() {
        return Math.round(this.f2462c);
    }

    /* renamed from: i */
    public int[] m2421i() {
        return this.f2465f;
    }

    /* renamed from: j */
    public int m2422j() {
        return this.f2460a;
    }

    /* renamed from: l */
    public void m2423l(int i11) {
        TextPaint textPaint = this.f2467h;
        if (textPaint == null) {
            this.f2467h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f2467h.set(this.f2468i.getPaint());
        this.f2467h.setTextSize(i11);
    }

    /* renamed from: n */
    public boolean m2424n() {
        return m2435y() && this.f2460a != 0;
    }

    /* renamed from: o */
    public void m2425o(AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f2469j.obtainStyledAttributes(attributeSet, AbstractC18824j.f54819i0, i11, 0);
        TextView textView = this.f2468i;
        ViewCompat.m7302y0(textView, textView.getContext(), AbstractC18824j.f54819i0, attributeSet, typedArrayObtainStyledAttributes, i11, 0);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54844n0)) {
            this.f2460a = typedArrayObtainStyledAttributes.getInt(AbstractC18824j.f54844n0, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54839m0) ? typedArrayObtainStyledAttributes.getDimension(AbstractC18824j.f54839m0, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54829k0) ? typedArrayObtainStyledAttributes.getDimension(AbstractC18824j.f54829k0, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54824j0) ? typedArrayObtainStyledAttributes.getDimension(AbstractC18824j.f54824j0, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54834l0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54834l0, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m2432v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!m2435y()) {
            this.f2460a = 0;
            return;
        }
        if (this.f2460a == 1) {
            if (!this.f2466g) {
                DisplayMetrics displayMetrics = this.f2469j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m2436z(dimension2, dimension3, dimension);
            }
            m2431u();
        }
    }

    /* renamed from: p */
    public void m2426p(int i11, int i12, int i13, int i14) {
        if (m2435y()) {
            DisplayMetrics displayMetrics = this.f2469j.getResources().getDisplayMetrics();
            m2436z(TypedValue.applyDimension(i14, i11, displayMetrics), TypedValue.applyDimension(i14, i12, displayMetrics), TypedValue.applyDimension(i14, i13, displayMetrics));
            if (m2431u()) {
                m2413a();
            }
        }
    }

    /* renamed from: q */
    public void m2427q(int[] iArr, int i11) {
        if (m2435y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i11 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f2469j.getResources().getDisplayMetrics();
                    for (int i12 = 0; i12 < length; i12++) {
                        iArrCopyOf[i12] = Math.round(TypedValue.applyDimension(i11, iArr[i12], displayMetrics));
                    }
                }
                this.f2465f = m2414b(iArrCopyOf);
                if (!m2433w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f2466g = false;
            }
            if (m2431u()) {
                m2413a();
            }
        }
    }

    /* renamed from: r */
    public void m2428r(int i11) {
        if (m2435y()) {
            if (i11 == 0) {
                m2415c();
                return;
            }
            if (i11 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i11);
            }
            DisplayMetrics displayMetrics = this.f2469j.getResources().getDisplayMetrics();
            m2436z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m2431u()) {
                m2413a();
            }
        }
    }

    /* renamed from: s */
    public final void m2429s(float f11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f11 != this.f2468i.getPaint().getTextSize()) {
            this.f2468i.getPaint().setTextSize(f11);
            boolean zIsInLayout = this.f2468i.isInLayout();
            if (this.f2468i.getLayout() != null) {
                this.f2461b = false;
                try {
                    Method methodM2411k = m2411k("nullLayouts");
                    if (methodM2411k != null) {
                        methodM2411k.invoke(this.f2468i, null);
                    }
                } catch (Exception unused) {
                }
                if (zIsInLayout) {
                    this.f2468i.forceLayout();
                } else {
                    this.f2468i.requestLayout();
                }
                this.f2468i.invalidate();
            }
        }
    }

    /* renamed from: t */
    public void m2430t(int i11, float f11) {
        Context context = this.f2469j;
        m2429s(TypedValue.applyDimension(i11, f11, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    /* renamed from: u */
    public final boolean m2431u() {
        if (m2435y() && this.f2460a == 1) {
            if (!this.f2466g || this.f2465f.length == 0) {
                int iFloor = ((int) Math.floor((this.f2464e - this.f2463d) / this.f2462c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i11 = 0; i11 < iFloor; i11++) {
                    iArr[i11] = Math.round(this.f2463d + (i11 * this.f2462c));
                }
                this.f2465f = m2414b(iArr);
            }
            this.f2461b = true;
        } else {
            this.f2461b = false;
        }
        return this.f2461b;
    }

    /* renamed from: v */
    public final void m2432v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i11 = 0; i11 < length; i11++) {
                iArr[i11] = typedArray.getDimensionPixelSize(i11, -1);
            }
            this.f2465f = m2414b(iArr);
            m2433w();
        }
    }

    /* renamed from: w */
    public final boolean m2433w() {
        boolean z11 = this.f2465f.length > 0;
        this.f2466g = z11;
        if (z11) {
            this.f2460a = 1;
            this.f2463d = r0[0];
            this.f2464e = r0[r1 - 1];
            this.f2462c = -1.0f;
        }
        return z11;
    }

    /* renamed from: x */
    public final boolean m2434x(int i11, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f2468i.getText();
        TransformationMethod transformationMethod = this.f2468i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f2468i)) != null) {
            text = transformation;
        }
        int maxLines = this.f2468i.getMaxLines();
        m2423l(i11);
        StaticLayout staticLayoutM2416d = m2416d(text, (Layout.Alignment) m2412m(this.f2468i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutM2416d.getLineCount() <= maxLines && staticLayoutM2416d.getLineEnd(staticLayoutM2416d.getLineCount() - 1) == text.length())) && ((float) staticLayoutM2416d.getHeight()) <= rectF.bottom;
    }

    /* renamed from: y */
    public final boolean m2435y() {
        return !(this.f2468i instanceof AppCompatEditText);
    }

    /* renamed from: z */
    public final void m2436z(float f11, float f12, float f13) {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f11 + "px) is less or equal to (0px)");
        }
        if (f12 <= f11) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f12 + "px) is less or equal to minimum auto-size text size (" + f11 + "px)");
        }
        if (f13 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f13 + "px) is less or equal to (0px)");
        }
        this.f2460a = 1;
        this.f2463d = f11;
        this.f2464e = f12;
        this.f2462c = f13;
        this.f2466g = false;
    }
}
