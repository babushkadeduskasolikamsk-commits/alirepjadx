package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1682i;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCExtension;
import p666v3.AbstractC22361a;

/* renamed from: androidx.percentlayout.widget.a */
/* loaded from: classes3.dex */
public class C2422a {

    /* renamed from: a */
    public final ViewGroup f8628a;

    /* renamed from: androidx.percentlayout.widget.a$a */
    public static class a {

        /* renamed from: i */
        public float f8637i;

        /* renamed from: a */
        public float f8629a = -1.0f;

        /* renamed from: b */
        public float f8630b = -1.0f;

        /* renamed from: c */
        public float f8631c = -1.0f;

        /* renamed from: d */
        public float f8632d = -1.0f;

        /* renamed from: e */
        public float f8633e = -1.0f;

        /* renamed from: f */
        public float f8634f = -1.0f;

        /* renamed from: g */
        public float f8635g = -1.0f;

        /* renamed from: h */
        public float f8636h = -1.0f;

        /* renamed from: j */
        public final c f8638j = new c(0, 0);

        /* renamed from: a */
        public void m11374a(ViewGroup.LayoutParams layoutParams, int i11, int i12) {
            c cVar = this.f8638j;
            int i13 = layoutParams.width;
            ((ViewGroup.MarginLayoutParams) cVar).width = i13;
            int i14 = layoutParams.height;
            ((ViewGroup.MarginLayoutParams) cVar).height = i14;
            boolean z11 = false;
            boolean z12 = (cVar.f8640b || i13 == 0) && this.f8629a < 0.0f;
            if ((cVar.f8639a || i14 == 0) && this.f8630b < 0.0f) {
                z11 = true;
            }
            float f11 = this.f8629a;
            if (f11 >= 0.0f) {
                layoutParams.width = Math.round(i11 * f11);
            }
            float f12 = this.f8630b;
            if (f12 >= 0.0f) {
                layoutParams.height = Math.round(i12 * f12);
            }
            float f13 = this.f8637i;
            if (f13 >= 0.0f) {
                if (z12) {
                    layoutParams.width = Math.round(layoutParams.height * f13);
                    this.f8638j.f8640b = true;
                }
                if (z11) {
                    layoutParams.height = Math.round(layoutParams.width / this.f8637i);
                    this.f8638j.f8639a = true;
                }
            }
        }

        /* renamed from: b */
        public void m11375b(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i11, int i12) {
            boolean z11;
            m11374a(marginLayoutParams, i11, i12);
            c cVar = this.f8638j;
            ((ViewGroup.MarginLayoutParams) cVar).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) cVar).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) cVar).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = marginLayoutParams.bottomMargin;
            AbstractC1682i.m7615e(cVar, AbstractC1682i.m7612b(marginLayoutParams));
            AbstractC1682i.m7614d(this.f8638j, AbstractC1682i.m7611a(marginLayoutParams));
            float f11 = this.f8631c;
            if (f11 >= 0.0f) {
                marginLayoutParams.leftMargin = Math.round(i11 * f11);
            }
            float f12 = this.f8632d;
            if (f12 >= 0.0f) {
                marginLayoutParams.topMargin = Math.round(i12 * f12);
            }
            float f13 = this.f8633e;
            if (f13 >= 0.0f) {
                marginLayoutParams.rightMargin = Math.round(i11 * f13);
            }
            float f14 = this.f8634f;
            if (f14 >= 0.0f) {
                marginLayoutParams.bottomMargin = Math.round(i12 * f14);
            }
            float f15 = this.f8635g;
            boolean z12 = true;
            if (f15 >= 0.0f) {
                AbstractC1682i.m7615e(marginLayoutParams, Math.round(i11 * f15));
                z11 = true;
            } else {
                z11 = false;
            }
            float f16 = this.f8636h;
            if (f16 >= 0.0f) {
                AbstractC1682i.m7614d(marginLayoutParams, Math.round(i11 * f16));
            } else {
                z12 = z11;
            }
            if (!z12 || view == null) {
                return;
            }
            AbstractC1682i.m7613c(marginLayoutParams, ViewCompat.m7209H(view));
        }

        /* renamed from: c */
        public void m11376c(ViewGroup.LayoutParams layoutParams) {
            c cVar = this.f8638j;
            if (!cVar.f8640b) {
                layoutParams.width = ((ViewGroup.MarginLayoutParams) cVar).width;
            }
            if (!cVar.f8639a) {
                layoutParams.height = ((ViewGroup.MarginLayoutParams) cVar).height;
            }
            cVar.f8640b = false;
            cVar.f8639a = false;
        }

        /* renamed from: d */
        public void m11377d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            m11376c(marginLayoutParams);
            c cVar = this.f8638j;
            marginLayoutParams.leftMargin = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
            marginLayoutParams.topMargin = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
            marginLayoutParams.rightMargin = ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
            marginLayoutParams.bottomMargin = ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
            AbstractC1682i.m7615e(marginLayoutParams, AbstractC1682i.m7612b(cVar));
            AbstractC1682i.m7614d(marginLayoutParams, AbstractC1682i.m7611a(this.f8638j));
        }

        public String toString() {
            return String.format("PercentLayoutInformation width: %f height %f, margins (%f, %f,  %f, %f, %f, %f)", Float.valueOf(this.f8629a), Float.valueOf(this.f8630b), Float.valueOf(this.f8631c), Float.valueOf(this.f8632d), Float.valueOf(this.f8633e), Float.valueOf(this.f8634f), Float.valueOf(this.f8635g), Float.valueOf(this.f8636h));
        }
    }

    /* renamed from: androidx.percentlayout.widget.a$b */
    public interface b {
        /* renamed from: a */
        a mo11364a();
    }

    /* renamed from: androidx.percentlayout.widget.a$c */
    public static class c extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public boolean f8639a;

        /* renamed from: b */
        public boolean f8640b;

        public c(int i11, int i12) {
            super(i11, i12);
        }
    }

    public C2422a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("host must be non-null");
        }
        this.f8628a = viewGroup;
    }

    /* renamed from: b */
    public static void m11367b(ViewGroup.LayoutParams layoutParams, TypedArray typedArray, int i11, int i12) {
        layoutParams.width = typedArray.getLayoutDimension(i11, 0);
        layoutParams.height = typedArray.getLayoutDimension(i12, 0);
    }

    /* renamed from: c */
    public static a m11368c(Context context, AttributeSet attributeSet) {
        a aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC22361a.f66418f);
        float fraction = typedArrayObtainStyledAttributes.getFraction(AbstractC22361a.f66428p, 1, 1, -1.0f);
        if (fraction != -1.0f) {
            aVar = new a();
            aVar.f8629a = fraction;
        } else {
            aVar = null;
        }
        float fraction2 = typedArrayObtainStyledAttributes.getFraction(AbstractC22361a.f66420h, 1, 1, -1.0f);
        if (fraction2 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f8630b = fraction2;
        }
        float fraction3 = typedArrayObtainStyledAttributes.getFraction(AbstractC22361a.f66424l, 1, 1, -1.0f);
        if (fraction3 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f8631c = fraction3;
            aVar.f8632d = fraction3;
            aVar.f8633e = fraction3;
            aVar.f8634f = fraction3;
        }
        float fraction4 = typedArrayObtainStyledAttributes.getFraction(AbstractC22361a.f66423k, 1, 1, -1.0f);
        if (fraction4 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f8631c = fraction4;
        }
        float fraction5 = typedArrayObtainStyledAttributes.getFraction(AbstractC22361a.f66427o, 1, 1, -1.0f);
        if (fraction5 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f8632d = fraction5;
        }
        float fraction6 = typedArrayObtainStyledAttributes.getFraction(AbstractC22361a.f66425m, 1, 1, -1.0f);
        if (fraction6 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f8633e = fraction6;
        }
        float fraction7 = typedArrayObtainStyledAttributes.getFraction(AbstractC22361a.f66421i, 1, 1, -1.0f);
        if (fraction7 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f8634f = fraction7;
        }
        float fraction8 = typedArrayObtainStyledAttributes.getFraction(AbstractC22361a.f66426n, 1, 1, -1.0f);
        if (fraction8 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f8635g = fraction8;
        }
        float fraction9 = typedArrayObtainStyledAttributes.getFraction(AbstractC22361a.f66422j, 1, 1, -1.0f);
        if (fraction9 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f8636h = fraction9;
        }
        float fraction10 = typedArrayObtainStyledAttributes.getFraction(AbstractC22361a.f66419g, 1, 1, -1.0f);
        if (fraction10 != -1.0f) {
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f8637i = fraction10;
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: f */
    public static boolean m11369f(View view, a aVar) {
        return (view.getMeasuredHeightAndState() & UCExtension.EXTEND_INPUT_TYPE_MASK) == 16777216 && aVar.f8630b >= 0.0f && ((ViewGroup.MarginLayoutParams) aVar.f8638j).height == -2;
    }

    /* renamed from: g */
    public static boolean m11370g(View view, a aVar) {
        return (view.getMeasuredWidthAndState() & UCExtension.EXTEND_INPUT_TYPE_MASK) == 16777216 && aVar.f8629a >= 0.0f && ((ViewGroup.MarginLayoutParams) aVar.f8638j).width == -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m11371a(int i11, int i12) {
        a aVarMo11364a;
        int size = (View.MeasureSpec.getSize(i11) - this.f8628a.getPaddingLeft()) - this.f8628a.getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i12) - this.f8628a.getPaddingTop()) - this.f8628a.getPaddingBottom();
        int childCount = this.f8628a.getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = this.f8628a.getChildAt(i13);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof b) && (aVarMo11364a = ((b) layoutParams).mo11364a()) != null) {
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    aVarMo11364a.m11375b(childAt, (ViewGroup.MarginLayoutParams) layoutParams, size, size2);
                } else {
                    aVarMo11364a.m11374a(layoutParams, size, size2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public boolean m11372d() {
        a aVarMo11364a;
        int childCount = this.f8628a.getChildCount();
        boolean z11 = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.f8628a.getChildAt(i11);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof b) && (aVarMo11364a = ((b) layoutParams).mo11364a()) != null) {
                if (m11370g(childAt, aVarMo11364a)) {
                    layoutParams.width = -2;
                    z11 = true;
                }
                if (m11369f(childAt, aVarMo11364a)) {
                    layoutParams.height = -2;
                    z11 = true;
                }
            }
        }
        return z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public void m11373e() {
        a aVarMo11364a;
        int childCount = this.f8628a.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            ViewGroup.LayoutParams layoutParams = this.f8628a.getChildAt(i11).getLayoutParams();
            if ((layoutParams instanceof b) && (aVarMo11364a = ((b) layoutParams).mo11364a()) != null) {
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    aVarMo11364a.m11377d((ViewGroup.MarginLayoutParams) layoutParams);
                } else {
                    aVarMo11364a.m11376c(layoutParams);
                }
            }
        }
    }
}
