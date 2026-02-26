package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCExtension;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18824j;

@RestrictTo
/* loaded from: classes3.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: a */
    public boolean f2028a;

    /* renamed from: b */
    public boolean f2029b;

    /* renamed from: c */
    public int f2030c;

    public ButtonBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2030c = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18824j.f54720P0);
        ViewCompat.m7302y0(this, context, AbstractC18824j.f54720P0, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.f2028a = typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54725Q0, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f2028a);
        }
    }

    private void setStacked(boolean z11) {
        if (this.f2029b != z11) {
            if (!z11 || this.f2028a) {
                this.f2029b = z11;
                setOrientation(z11 ? 1 : 0);
                setGravity(z11 ? 8388613 : 80);
                View viewFindViewById = findViewById(AbstractC18820f.f54565M);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z11 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    /* renamed from: a */
    public final int m1960a(int i11) {
        int childCount = getChildCount();
        while (i11 < childCount) {
            if (getChildAt(i11).getVisibility() == 0) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: b */
    public final boolean m1961b() {
        return this.f2029b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        int iMakeMeasureSpec;
        boolean z11;
        int size = View.MeasureSpec.getSize(i11);
        int paddingBottom = 0;
        if (this.f2028a) {
            if (size > this.f2030c && m1961b()) {
                setStacked(false);
            }
            this.f2030c = size;
        }
        if (m1961b() || View.MeasureSpec.getMode(i11) != 1073741824) {
            iMakeMeasureSpec = i11;
            z11 = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z11 = true;
        }
        super.onMeasure(iMakeMeasureSpec, i12);
        if (this.f2028a && !m1961b() && (getMeasuredWidthAndState() & UCExtension.EXTEND_INPUT_TYPE_MASK) == 16777216) {
            setStacked(true);
            z11 = true;
        }
        if (z11) {
            super.onMeasure(i11, i12);
        }
        int iM1960a = m1960a(0);
        if (iM1960a >= 0) {
            View childAt = getChildAt(iM1960a);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (m1961b()) {
                int iM1960a2 = m1960a(iM1960a + 1);
                if (iM1960a2 >= 0) {
                    paddingTop += getChildAt(iM1960a2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                paddingBottom = paddingTop;
            } else {
                paddingBottom = paddingTop + getPaddingBottom();
            }
        }
        if (ViewCompat.m7213J(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
            if (i12 == 0) {
                super.onMeasure(i11, i12);
            }
        }
    }

    public void setAllowStacking(boolean z11) {
        if (this.f2028a != z11) {
            this.f2028a = z11;
            if (!z11 && m1961b()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
