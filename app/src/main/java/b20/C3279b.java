package b20;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Px;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.material.navigation.AbstractC10981c;
import com.google.android.material.navigation.AbstractC10983e;

/* renamed from: b20.b */
/* loaded from: classes5.dex */
public class C3279b extends AbstractC10983e {

    /* renamed from: a */
    public int f11692a;

    /* renamed from: b */
    public final FrameLayout.LayoutParams f11693b;

    public C3279b(Context context) {
        super(context);
        this.f11692a = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.f11693b = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        setItemActiveIndicatorResizeable(true);
    }

    @Override // com.google.android.material.navigation.AbstractC10983e
    public AbstractC10981c createNavigationBarItemView(Context context) {
        return new C3278a(context);
    }

    /* renamed from: e */
    public boolean m14916e() {
        return (this.f11693b.gravity & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) == 48;
    }

    /* renamed from: f */
    public final int m14917f(int i11, int i12, int i13) {
        int iMax = i12 / Math.max(1, i13);
        int size = this.f11692a;
        if (size == -1) {
            size = View.MeasureSpec.getSize(i11);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, iMax), 0);
    }

    /* renamed from: g */
    public final int m14918g(View view, int i11, int i12) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        view.measure(i11, i12);
        return view.getMeasuredHeight();
    }

    @Px
    public int getItemMinimumHeight() {
        return this.f11692a;
    }

    public int getMenuGravity() {
        return this.f11693b.gravity;
    }

    /* renamed from: h */
    public final int m14919h(int i11, int i12, int i13, View view) {
        int iM14917f = view == null ? m14917f(i11, i12, i13) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int childCount = getChildCount();
        int iM14918g = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt != view) {
                iM14918g += m14918g(childAt, i11, iM14917f);
            }
        }
        return iM14918g;
    }

    /* renamed from: i */
    public final int m14920i(int i11, int i12, int i13) {
        int iM14918g;
        View childAt = getChildAt(getSelectedItemPosition());
        if (childAt != null) {
            iM14918g = m14918g(childAt, i11, m14917f(i11, i12, i13));
            i12 -= iM14918g;
            i13--;
        } else {
            iM14918g = 0;
        }
        return iM14918g + m14919h(i11, i12, i13, childAt);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        int i15 = i13 - i11;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i16;
                childAt.layout(0, i16, i15, measuredHeight);
                i16 = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i12);
        int size2 = getMenu().m1705G().size();
        setMeasuredDimension(View.MeasureSpec.getSize(i11), View.resolveSizeAndState((size2 <= 1 || !isShifting(getLabelVisibilityMode(), size2)) ? m14919h(i11, size, size2, null) : m14920i(i11, size, size2), i12, 0));
    }

    public void setItemMinimumHeight(@Px int i11) {
        if (this.f11692a != i11) {
            this.f11692a = i11;
            requestLayout();
        }
    }

    public void setMenuGravity(int i11) {
        FrameLayout.LayoutParams layoutParams = this.f11693b;
        if (layoutParams.gravity != i11) {
            layoutParams.gravity = i11;
            setLayoutParams(layoutParams);
        }
    }
}
