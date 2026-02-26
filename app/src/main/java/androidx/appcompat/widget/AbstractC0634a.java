package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C1683i0;
import androidx.core.view.InterfaceC1685j0;
import androidx.core.view.ViewCompat;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18824j;

/* renamed from: androidx.appcompat.widget.a */
/* loaded from: classes3.dex */
public abstract class AbstractC0634a extends ViewGroup {

    /* renamed from: a */
    public final a f2278a;

    /* renamed from: b */
    public final Context f2279b;

    /* renamed from: c */
    public ActionMenuView f2280c;

    /* renamed from: d */
    public ActionMenuPresenter f2281d;

    /* renamed from: e */
    public int f2282e;

    /* renamed from: f */
    public C1683i0 f2283f;

    /* renamed from: g */
    public boolean f2284g;

    /* renamed from: h */
    public boolean f2285h;

    /* renamed from: androidx.appcompat.widget.a$a */
    public class a implements InterfaceC1685j0 {

        /* renamed from: a */
        public boolean f2286a = false;

        /* renamed from: b */
        public int f2287b;

        public a() {
        }

        @Override // androidx.core.view.InterfaceC1685j0
        /* renamed from: a */
        public void mo2147a(View view) {
            this.f2286a = true;
        }

        @Override // androidx.core.view.InterfaceC1685j0
        /* renamed from: b */
        public void mo1474b(View view) {
            if (this.f2286a) {
                return;
            }
            AbstractC0634a abstractC0634a = AbstractC0634a.this;
            abstractC0634a.f2283f = null;
            AbstractC0634a.super.setVisibility(this.f2287b);
        }

        @Override // androidx.core.view.InterfaceC1685j0
        /* renamed from: c */
        public void mo1475c(View view) {
            AbstractC0634a.super.setVisibility(0);
            this.f2286a = false;
        }

        /* renamed from: d */
        public a m2148d(C1683i0 c1683i0, int i11) {
            AbstractC0634a.this.f2283f = c1683i0;
            this.f2287b = i11;
            return this;
        }
    }

    public AbstractC0634a(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2278a = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(AbstractC18815a.f54460a, typedValue, true) || typedValue.resourceId == 0) {
            this.f2279b = context;
        } else {
            this.f2279b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* renamed from: d */
    public static int m2144d(int i11, int i12, boolean z11) {
        return z11 ? i11 - i12 : i11 + i12;
    }

    /* renamed from: c */
    public int m2145c(View view, int i11, int i12, int i13) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE), i12);
        return Math.max(0, (i11 - view.getMeasuredWidth()) - i13);
    }

    /* renamed from: e */
    public int m2146e(View view, int i11, int i12, int i13, boolean z11) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i14 = i12 + ((i13 - measuredHeight) / 2);
        if (z11) {
            view.layout(i11 - measuredWidth, i14, i11, measuredHeight + i14);
        } else {
            view.layout(i11, i14, i11 + measuredWidth, measuredHeight + i14);
        }
        return z11 ? -measuredWidth : measuredWidth;
    }

    /* renamed from: f */
    public C1683i0 mo1808f(int i11, long j11) {
        C1683i0 c1683i0 = this.f2283f;
        if (c1683i0 != null) {
            c1683i0.m7623c();
        }
        if (i11 != 0) {
            C1683i0 c1683i0M7622b = ViewCompat.m7259e(this).m7622b(0.0f);
            c1683i0M7622b.m7626f(j11);
            c1683i0M7622b.m7628h(this.f2278a.m2148d(c1683i0M7622b, i11));
            return c1683i0M7622b;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C1683i0 c1683i0M7622b2 = ViewCompat.m7259e(this).m7622b(1.0f);
        c1683i0M7622b2.m7626f(j11);
        c1683i0M7622b2.m7628h(this.f2278a.m2148d(c1683i0M7622b2, i11));
        return c1683i0M7622b2;
    }

    public int getAnimatedVisibility() {
        return this.f2283f != null ? this.f2278a.f2287b : getVisibility();
    }

    public int getContentHeight() {
        return this.f2282e;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC18824j.f54774a, AbstractC18815a.f54462c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC18824j.f54823j, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f2281d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m1858I(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2285h = false;
        }
        if (!this.f2285h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2285h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2285h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2284g = false;
        }
        if (!this.f2284g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2284g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2284g = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i11);

    @Override // android.view.View
    public void setVisibility(int i11) {
        if (i11 != getVisibility()) {
            C1683i0 c1683i0 = this.f2283f;
            if (c1683i0 != null) {
                c1683i0.m7623c();
            }
            super.setVisibility(i11);
        }
    }
}
