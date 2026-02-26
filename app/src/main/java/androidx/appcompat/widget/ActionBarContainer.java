package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.RestrictTo;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18824j;

@RestrictTo
/* loaded from: classes3.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a */
    public boolean f1805a;

    /* renamed from: b */
    public View f1806b;

    /* renamed from: c */
    public View f1807c;

    /* renamed from: d */
    public View f1808d;

    /* renamed from: e */
    public Drawable f1809e;

    /* renamed from: f */
    public Drawable f1810f;

    /* renamed from: g */
    public Drawable f1811g;

    /* renamed from: h */
    public boolean f1812h;

    /* renamed from: i */
    public boolean f1813i;

    /* renamed from: j */
    public int f1814j;

    /* renamed from: androidx.appcompat.widget.ActionBarContainer$a */
    public static class C0553a {
        /* renamed from: a */
        public static void m1807a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C0636b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18824j.f54774a);
        this.f1809e = typedArrayObtainStyledAttributes.getDrawable(AbstractC18824j.f54780b);
        this.f1810f = typedArrayObtainStyledAttributes.getDrawable(AbstractC18824j.f54792d);
        this.f1814j = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC18824j.f54823j, -1);
        boolean z11 = true;
        if (getId() == AbstractC18820f.f54566N) {
            this.f1812h = true;
            this.f1811g = typedArrayObtainStyledAttributes.getDrawable(AbstractC18824j.f54786c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f1812h ? this.f1809e != null || this.f1810f != null : this.f1811g != null) {
            z11 = false;
        }
        setWillNotDraw(z11);
    }

    /* renamed from: a */
    public final int m1805a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* renamed from: b */
    public final boolean m1806b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1809e;
        if (drawable != null && drawable.isStateful()) {
            this.f1809e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1810f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1810f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1811g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1811g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f1806b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1809e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1810f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1811g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1807c = findViewById(AbstractC18820f.f54575a);
        this.f1808d = findViewById(AbstractC18820f.f54580f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1805a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        Drawable drawable;
        super.onLayout(z11, i11, i12, i13, i14);
        View view = this.f1806b;
        boolean z12 = true;
        boolean z13 = false;
        boolean z14 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i15 = layoutParams.bottomMargin;
            view.layout(i11, measuredHeight2 - i15, i13, measuredHeight - i15);
        }
        if (this.f1812h) {
            Drawable drawable2 = this.f1811g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z12 = false;
            }
        } else {
            if (this.f1809e != null) {
                if (this.f1807c.getVisibility() == 0) {
                    this.f1809e.setBounds(this.f1807c.getLeft(), this.f1807c.getTop(), this.f1807c.getRight(), this.f1807c.getBottom());
                } else {
                    View view2 = this.f1808d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f1809e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f1809e.setBounds(this.f1808d.getLeft(), this.f1808d.getTop(), this.f1808d.getRight(), this.f1808d.getBottom());
                    }
                }
                z13 = true;
            }
            this.f1813i = z14;
            if (!z14 || (drawable = this.f1810f) == null) {
                z12 = z13;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z12) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        if (this.f1807c == null && View.MeasureSpec.getMode(i12) == Integer.MIN_VALUE && (i13 = this.f1814j) >= 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(Math.min(i13, View.MeasureSpec.getSize(i12)), Integer.MIN_VALUE);
        }
        super.onMeasure(i11, i12);
        if (this.f1807c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i12);
        View view = this.f1806b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min((!m1806b(this.f1807c) ? m1805a(this.f1807c) : !m1806b(this.f1808d) ? m1805a(this.f1808d) : 0) + m1805a(this.f1806b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i12) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1809e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1809e);
        }
        this.f1809e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1807c;
            if (view != null) {
                this.f1809e.setBounds(view.getLeft(), this.f1807c.getTop(), this.f1807c.getRight(), this.f1807c.getBottom());
            }
        }
        boolean z11 = false;
        if (!this.f1812h ? !(this.f1809e != null || this.f1810f != null) : this.f1811g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        C0553a.m1807a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1811g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1811g);
        }
        this.f1811g = drawable;
        boolean z11 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1812h && (drawable2 = this.f1811g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1812h ? !(this.f1809e != null || this.f1810f != null) : this.f1811g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        C0553a.m1807a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1810f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1810f);
        }
        this.f1810f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1813i && (drawable2 = this.f1810f) != null) {
                drawable2.setBounds(this.f1806b.getLeft(), this.f1806b.getTop(), this.f1806b.getRight(), this.f1806b.getBottom());
            }
        }
        boolean z11 = false;
        if (!this.f1812h ? !(this.f1809e != null || this.f1810f != null) : this.f1811g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        C0553a.m1807a(this);
    }

    public void setTabContainer(AbstractC0651i0 abstractC0651i0) {
        View view = this.f1806b;
        if (view != null) {
            removeView(view);
        }
        this.f1806b = abstractC0651i0;
    }

    public void setTransitioning(boolean z11) {
        this.f1805a = z11;
        setDescendantFocusability(z11 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z11 = i11 == 0;
        Drawable drawable = this.f1809e;
        if (drawable != null) {
            drawable.setVisible(z11, false);
        }
        Drawable drawable2 = this.f1810f;
        if (drawable2 != null) {
            drawable2.setVisible(z11, false);
        }
        Drawable drawable3 = this.f1811g;
        if (drawable3 != null) {
            drawable3.setVisible(z11, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f1809e && !this.f1812h) {
            return true;
        }
        if (drawable == this.f1810f && this.f1813i) {
            return true;
        }
        return (drawable == this.f1811g && this.f1812h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i11) {
        if (i11 != 0) {
            return super.startActionModeForChild(view, callback, i11);
        }
        return null;
    }
}
