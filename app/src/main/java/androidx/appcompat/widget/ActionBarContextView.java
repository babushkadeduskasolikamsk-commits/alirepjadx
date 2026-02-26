package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.C0545d;
import androidx.core.view.C1683i0;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCCore;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18821g;
import p378l0.AbstractC18824j;
import p503q0.AbstractC20332b;

@RestrictTo
/* loaded from: classes3.dex */
public class ActionBarContextView extends AbstractC0634a {

    /* renamed from: i */
    public CharSequence f1815i;

    /* renamed from: j */
    public CharSequence f1816j;

    /* renamed from: k */
    public View f1817k;

    /* renamed from: l */
    public View f1818l;

    /* renamed from: m */
    public View f1819m;

    /* renamed from: n */
    public LinearLayout f1820n;

    /* renamed from: o */
    public TextView f1821o;

    /* renamed from: p */
    public TextView f1822p;

    /* renamed from: q */
    public int f1823q;

    /* renamed from: r */
    public int f1824r;

    /* renamed from: s */
    public boolean f1825s;

    /* renamed from: t */
    public int f1826t;

    /* renamed from: androidx.appcompat.widget.ActionBarContextView$a */
    public class ViewOnClickListenerC0554a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AbstractC20332b f1827a;

        public ViewOnClickListenerC0554a(AbstractC20332b abstractC20332b) {
            this.f1827a = abstractC20332b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f1827a.mo1616c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AbstractC0634a
    /* renamed from: f */
    public /* bridge */ /* synthetic */ C1683i0 mo1808f(int i11, long j11) {
        return super.mo1808f(i11, j11);
    }

    /* renamed from: g */
    public void m1809g() {
        if (this.f1817k == null) {
            m1813k();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC0634a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0634a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f1816j;
    }

    public CharSequence getTitle() {
        return this.f1815i;
    }

    /* renamed from: h */
    public void m1810h(AbstractC20332b abstractC20332b) {
        View view = this.f1817k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f1826t, (ViewGroup) this, false);
            this.f1817k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f1817k);
        }
        View viewFindViewById = this.f1817k.findViewById(AbstractC18820f.f54583i);
        this.f1818l = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC0554a(abstractC20332b));
        C0545d c0545d = (C0545d) abstractC20332b.mo1618e();
        ActionMenuPresenter actionMenuPresenter = this.f2281d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m1851B();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f2281d = actionMenuPresenter2;
        actionMenuPresenter2.m1862M(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        c0545d.m1729c(this.f2281d, this.f2279b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f2281d.mo1685r(this);
        this.f2280c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f2280c, layoutParams);
    }

    /* renamed from: i */
    public final void m1811i() {
        if (this.f1820n == null) {
            LayoutInflater.from(getContext()).inflate(AbstractC18821g.f54601a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1820n = linearLayout;
            this.f1821o = (TextView) linearLayout.findViewById(AbstractC18820f.f54579e);
            this.f1822p = (TextView) this.f1820n.findViewById(AbstractC18820f.f54578d);
            if (this.f1823q != 0) {
                this.f1821o.setTextAppearance(getContext(), this.f1823q);
            }
            if (this.f1824r != 0) {
                this.f1822p.setTextAppearance(getContext(), this.f1824r);
            }
        }
        this.f1821o.setText(this.f1815i);
        this.f1822p.setText(this.f1816j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f1815i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f1816j);
        this.f1822p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f1820n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f1820n.getParent() == null) {
            addView(this.f1820n);
        }
    }

    /* renamed from: j */
    public boolean m1812j() {
        return this.f1825s;
    }

    /* renamed from: k */
    public void m1813k() {
        removeAllViews();
        this.f1819m = null;
        this.f2280c = null;
        this.f2281d = null;
        View view = this.f1818l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* renamed from: l */
    public boolean m1814l() {
        ActionMenuPresenter actionMenuPresenter = this.f2281d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m1863N();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f2281d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m1854E();
            this.f2281d.m1855F();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0634a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        boolean zM2506b = AbstractC0685z0.m2506b(this);
        int paddingRight = zM2506b ? (i13 - i11) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i14 - i12) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1817k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1817k.getLayoutParams();
            int i15 = zM2506b ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i16 = zM2506b ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iM2144d = AbstractC0634a.m2144d(paddingRight, i15, zM2506b);
            paddingRight = AbstractC0634a.m2144d(iM2144d + m2146e(this.f1817k, iM2144d, paddingTop, paddingTop2, zM2506b), i16, zM2506b);
        }
        int iM2146e = paddingRight;
        LinearLayout linearLayout = this.f1820n;
        if (linearLayout != null && this.f1819m == null && linearLayout.getVisibility() != 8) {
            iM2146e += m2146e(this.f1820n, iM2146e, paddingTop, paddingTop2, zM2506b);
        }
        View view2 = this.f1819m;
        if (view2 != null) {
            m2146e(view2, iM2146e, paddingTop, paddingTop2, zM2506b);
        }
        int paddingLeft = zM2506b ? getPaddingLeft() : (i13 - i11) - getPaddingRight();
        ActionMenuView actionMenuView = this.f2280c;
        if (actionMenuView != null) {
            m2146e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zM2506b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int i13 = UCCore.VERIFY_POLICY_QUICK;
        if (mode != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i12) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i11);
        int size2 = this.f2282e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i12);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f1817k;
        if (view != null) {
            int iM2145c = m2145c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1817k.getLayoutParams();
            paddingLeft = iM2145c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f2280c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m2145c(this.f2280c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f1820n;
        if (linearLayout != null && this.f1819m == null) {
            if (this.f1825s) {
                this.f1820n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f1820n.getMeasuredWidth();
                boolean z11 = measuredWidth <= paddingLeft;
                if (z11) {
                    paddingLeft -= measuredWidth;
                }
                this.f1820n.setVisibility(z11 ? 0 : 8);
            } else {
                paddingLeft = m2145c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f1819m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i14 = layoutParams.width;
            int i15 = i14 != -2 ? UCCore.VERIFY_POLICY_QUICK : Integer.MIN_VALUE;
            if (i14 >= 0) {
                paddingLeft = Math.min(i14, paddingLeft);
            }
            int i16 = layoutParams.height;
            if (i16 == -2) {
                i13 = Integer.MIN_VALUE;
            }
            if (i16 >= 0) {
                iMin = Math.min(i16, iMin);
            }
            this.f1819m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i15), View.MeasureSpec.makeMeasureSpec(iMin, i13));
        }
        if (this.f2282e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            int measuredHeight = getChildAt(i18).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i17) {
                i17 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i17);
    }

    @Override // androidx.appcompat.widget.AbstractC0634a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0634a
    public void setContentHeight(int i11) {
        this.f2282e = i11;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1819m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1819m = view;
        if (view != null && (linearLayout = this.f1820n) != null) {
            removeView(linearLayout);
            this.f1820n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1816j = charSequence;
        m1811i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1815i = charSequence;
        m1811i();
        ViewCompat.m7202D0(this, charSequence);
    }

    public void setTitleOptional(boolean z11) {
        if (z11 != this.f1825s) {
            requestLayout();
        }
        this.f1825s = z11;
    }

    @Override // androidx.appcompat.widget.AbstractC0634a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i11) {
        super.setVisibility(i11);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54466g);
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        C0663o0 c0663o0M2346v = C0663o0.m2346v(context, attributeSet, AbstractC18824j.f54898y, i11, 0);
        setBackground(c0663o0M2346v.m2353g(AbstractC18824j.f54903z));
        this.f1823q = c0663o0M2346v.m2360n(AbstractC18824j.f54659D, 0);
        this.f1824r = c0663o0M2346v.m2360n(AbstractC18824j.f54654C, 0);
        this.f2282e = c0663o0M2346v.m2359m(AbstractC18824j.f54649B, 0);
        this.f1826t = c0663o0M2346v.m2360n(AbstractC18824j.f54644A, AbstractC18821g.f54604d);
        c0663o0M2346v.m2367x();
    }
}
