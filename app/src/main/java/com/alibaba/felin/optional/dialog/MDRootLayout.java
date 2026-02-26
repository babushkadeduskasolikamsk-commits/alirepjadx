package com.alibaba.felin.optional.dialog;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import p549ra.AbstractC20715e;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20721k;

/* loaded from: classes4.dex */
public class MDRootLayout extends ViewGroup {

    /* renamed from: a */
    public View f15431a;

    /* renamed from: b */
    public View f15432b;

    /* renamed from: c */
    public boolean f15433c;

    /* renamed from: d */
    public boolean f15434d;

    /* renamed from: e */
    public MDButton[] f15435e;

    /* renamed from: f */
    public boolean f15436f;

    /* renamed from: g */
    public boolean f15437g;

    /* renamed from: h */
    public boolean f15438h;

    /* renamed from: i */
    public boolean f15439i;

    /* renamed from: j */
    public int f15440j;

    /* renamed from: k */
    public int f15441k;

    /* renamed from: l */
    public int f15442l;

    /* renamed from: m */
    public GravityEnum f15443m;

    /* renamed from: n */
    public int f15444n;

    /* renamed from: o */
    public Paint f15445o;

    /* renamed from: p */
    public ViewTreeObserver.OnScrollChangedListener f15446p;

    /* renamed from: q */
    public ViewTreeObserver.OnScrollChangedListener f15447q;

    /* renamed from: com.alibaba.felin.optional.dialog.MDRootLayout$a */
    public class ViewTreeObserverOnScrollChangedListenerC4413a implements ViewTreeObserver.OnScrollChangedListener {

        /* renamed from: a */
        public final /* synthetic */ ViewGroup f15448a;

        /* renamed from: b */
        public final /* synthetic */ boolean f15449b;

        /* renamed from: c */
        public final /* synthetic */ boolean f15450c;

        public ViewTreeObserverOnScrollChangedListenerC4413a(ViewGroup viewGroup, boolean z11, boolean z12) {
            this.f15448a = viewGroup;
            this.f15449b = z11;
            this.f15450c = z12;
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            MDRootLayout.this.m18491j(this.f15448a, this.f15449b, this.f15450c);
        }
    }

    public MDRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15433c = false;
        this.f15434d = false;
        this.f15435e = new MDButton[3];
        this.f15436f = false;
        this.f15437g = false;
        this.f15438h = true;
        this.f15443m = GravityEnum.START;
        m18490i(context, attributeSet, 0);
    }

    /* renamed from: c */
    public static boolean m18482c(AdapterView adapterView) {
        if (adapterView.getLastVisiblePosition() == -1) {
            return false;
        }
        return !(adapterView.getFirstVisiblePosition() == 0) || !(adapterView.getLastVisiblePosition() == adapterView.getCount() - 1) || adapterView.getChildCount() <= 0 || adapterView.getChildAt(0).getTop() < adapterView.getPaddingTop() || adapterView.getChildAt(adapterView.getChildCount() - 1).getBottom() > adapterView.getHeight() - adapterView.getPaddingBottom();
    }

    /* renamed from: d */
    public static boolean m18483d(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int iMo11122g = recyclerView.getAdapter().mo11122g();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            throw new MaterialDialog.NotImplementedException("Material Dialogs currently only supports LinearLayoutManager. Please report any new layout managers.");
        }
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        if (iFindLastVisibleItemPosition == -1) {
            return false;
        }
        return iFindLastVisibleItemPosition != iMo11122g - 1 || (recyclerView.getChildCount() > 0 && recyclerView.getChildAt(recyclerView.getChildCount() - 1).getBottom() > recyclerView.getHeight() - recyclerView.getPaddingBottom());
    }

    /* renamed from: e */
    public static boolean m18484e(ScrollView scrollView) {
        if (scrollView.getChildCount() == 0) {
            return false;
        }
        return (scrollView.getMeasuredHeight() - scrollView.getPaddingTop()) - scrollView.getPaddingBottom() < scrollView.getChildAt(0).getMeasuredHeight();
    }

    /* renamed from: f */
    public static boolean m18485f(WebView webView) {
        return webView.getMeasuredHeight() > webView.getContentHeight();
    }

    /* renamed from: g */
    public static View m18486g(ViewGroup viewGroup) {
        if (viewGroup != null && viewGroup.getChildCount() != 0) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt.getVisibility() == 0 && childAt.getBottom() == viewGroup.getMeasuredHeight()) {
                    return childAt;
                }
            }
        }
        return null;
    }

    /* renamed from: h */
    public static View m18487h(ViewGroup viewGroup) {
        if (viewGroup != null && viewGroup.getChildCount() != 0) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt.getVisibility() == 0 && childAt.getTop() == 0) {
                    return childAt;
                }
            }
        }
        return null;
    }

    /* renamed from: k */
    public static boolean m18488k(View view) {
        boolean z11 = (view == null || view.getVisibility() == 8) ? false : true;
        return (z11 && (view instanceof MDButton)) ? ((MDButton) view).getText().toString().trim().length() > 0 : z11;
    }

    /* renamed from: b */
    public final void m18489b(ViewGroup viewGroup, boolean z11, boolean z12) {
        if ((z12 || this.f15446p != null) && !(z12 && this.f15447q == null)) {
            return;
        }
        ViewTreeObserverOnScrollChangedListenerC4413a viewTreeObserverOnScrollChangedListenerC4413a = new ViewTreeObserverOnScrollChangedListenerC4413a(viewGroup, z11, z12);
        if (z12) {
            this.f15447q = viewTreeObserverOnScrollChangedListenerC4413a;
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(this.f15447q);
        } else {
            this.f15446p = viewTreeObserverOnScrollChangedListenerC4413a;
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(this.f15446p);
        }
    }

    /* renamed from: i */
    public final void m18490i(Context context, AttributeSet attributeSet, int i11) {
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC20721k.f61135O1, i11, 0);
        this.f15439i = typedArrayObtainStyledAttributes.getBoolean(AbstractC20721k.f61139P1, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f15440j = resources.getDimensionPixelSize(AbstractC20715e.f61018k);
        this.f15441k = resources.getDimensionPixelSize(AbstractC20715e.f61009b);
        this.f15444n = resources.getDimensionPixelSize(AbstractC20715e.f61011d);
        this.f15442l = resources.getDimensionPixelSize(AbstractC20715e.f61010c);
        Paint paint = new Paint();
        this.f15445o = paint;
        paint.setStrokeWidth(resources.getDimensionPixelSize(AbstractC20715e.f61015h));
        this.f15445o.setStyle(Paint.Style.STROKE);
        setWillNotDraw(false);
    }

    /* renamed from: j */
    public final void m18491j(ViewGroup viewGroup, boolean z11, boolean z12) {
        boolean z13 = false;
        boolean z14 = false;
        for (MDButton mDButton : this.f15435e) {
            if (mDButton != null && mDButton.getVisibility() != 8) {
                z14 = true;
            }
        }
        if ((!z12 || z11) && viewGroup.getChildCount() > 0) {
            View view = this.f15431a;
            this.f15433c = (view == null || view.getVisibility() == 8 || viewGroup.getScrollY() + viewGroup.getPaddingTop() <= viewGroup.getChildAt(0).getTop()) ? false : true;
        }
        if ((z12 || z11) && viewGroup.getChildCount() > 0) {
            if (z14 && (viewGroup.getScrollY() + viewGroup.getHeight()) - viewGroup.getPaddingBottom() < viewGroup.getChildAt(viewGroup.getChildCount() - 1).getBottom()) {
                z13 = true;
            }
            this.f15434d = z13;
        }
        invalidate();
    }

    /* renamed from: l */
    public final void m18492l(View view, boolean z11, boolean z12) {
        if (view == null) {
            return;
        }
        if (view instanceof ScrollView) {
            ScrollView scrollView = (ScrollView) view;
            if (m18484e(scrollView)) {
                m18489b(scrollView, z11, z12);
                return;
            }
            if (!z12 || z11) {
                this.f15433c = false;
            }
            if (z12 || z11) {
                this.f15434d = false;
                return;
            }
            return;
        }
        if (view instanceof AdapterView) {
            AdapterView adapterView = (AdapterView) view;
            if (m18482c(adapterView)) {
                m18489b(adapterView, z11, z12);
                return;
            }
            if (!z12 || z11) {
                this.f15433c = false;
            }
            if (z12 || z11) {
                this.f15434d = false;
                return;
            }
            return;
        }
        if (view instanceof WebView) {
            boolean zM18485f = m18485f((WebView) view);
            if (!z12 || z11) {
                this.f15433c = zM18485f;
            }
            if (z12 || z11) {
                this.f15434d = zM18485f;
                return;
            }
            return;
        }
        if (view instanceof RecyclerView) {
            boolean zM18483d = m18483d((RecyclerView) view);
            if (!z12 || z11) {
                this.f15433c = zM18483d;
            }
            if (z12 || z11) {
                this.f15434d = zM18483d;
                return;
            }
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            View viewM18487h = m18487h(viewGroup);
            m18492l(viewM18487h, z11, z12);
            View viewM18486g = m18486g(viewGroup);
            if (viewM18486g != viewM18487h) {
                m18492l(viewM18486g, false, true);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        View view = this.f15432b;
        if (view != null) {
            if (this.f15433c) {
                float top = view.getTop();
                canvas2 = canvas;
                canvas2.drawLine(0.0f, top, getMeasuredWidth(), top, this.f15445o);
            } else {
                canvas2 = canvas;
            }
            if (this.f15434d) {
                float bottom = this.f15432b.getBottom();
                canvas2.drawLine(0.0f, bottom, getMeasuredWidth(), bottom, this.f15445o);
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getId() == AbstractC20717g.f61050y) {
                this.f15431a = childAt;
            } else if (childAt.getId() == AbstractC20717g.f61027b) {
                this.f15435e[0] = (MDButton) childAt;
            } else if (childAt.getId() == AbstractC20717g.f61026a) {
                this.f15435e[1] = (MDButton) childAt;
            } else if (childAt.getId() == AbstractC20717g.f61028c) {
                this.f15435e[2] = (MDButton) childAt;
            } else {
                this.f15432b = childAt;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int i15;
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4;
        int measuredWidth5;
        int measuredWidth6;
        int measuredWidth7;
        int measuredWidth8;
        if (m18488k(this.f15431a)) {
            int measuredHeight = this.f15431a.getMeasuredHeight() + i12;
            this.f15431a.layout(i11, i12, i13, measuredHeight);
            i12 = measuredHeight;
        } else if (this.f15438h) {
            i12 += this.f15440j;
        }
        if (m18488k(this.f15432b)) {
            View view = this.f15432b;
            view.layout(i11, i12, i13, view.getMeasuredHeight() + i12);
        }
        if (this.f15437g) {
            int measuredHeight2 = i14 - this.f15441k;
            for (MDButton mDButton : this.f15435e) {
                if (m18488k(mDButton)) {
                    mDButton.layout(i11, measuredHeight2 - mDButton.getMeasuredHeight(), i13, measuredHeight2);
                    measuredHeight2 -= mDButton.getMeasuredHeight();
                }
            }
        } else {
            if (this.f15438h) {
                i14 -= this.f15441k;
            }
            int i16 = i14 - this.f15442l;
            int measuredWidth9 = this.f15444n;
            if (m18488k(this.f15435e[2])) {
                if (this.f15443m == GravityEnum.END) {
                    measuredWidth7 = i11 + measuredWidth9;
                    measuredWidth8 = this.f15435e[2].getMeasuredWidth() + measuredWidth7;
                    i15 = -1;
                } else {
                    int i17 = i13 - measuredWidth9;
                    measuredWidth7 = i17 - this.f15435e[2].getMeasuredWidth();
                    measuredWidth8 = i17;
                    i15 = measuredWidth7;
                }
                this.f15435e[2].layout(measuredWidth7, i16, measuredWidth8, i14);
                measuredWidth9 += this.f15435e[2].getMeasuredWidth();
            } else {
                i15 = -1;
            }
            if (m18488k(this.f15435e[1])) {
                GravityEnum gravityEnum = this.f15443m;
                if (gravityEnum == GravityEnum.END) {
                    measuredWidth5 = measuredWidth9 + i11;
                    measuredWidth6 = this.f15435e[1].getMeasuredWidth() + measuredWidth5;
                } else if (gravityEnum == GravityEnum.START) {
                    measuredWidth6 = i13 - measuredWidth9;
                    measuredWidth5 = measuredWidth6 - this.f15435e[1].getMeasuredWidth();
                } else {
                    measuredWidth5 = this.f15444n + i11;
                    measuredWidth6 = this.f15435e[1].getMeasuredWidth() + measuredWidth5;
                    measuredWidth = measuredWidth6;
                    this.f15435e[1].layout(measuredWidth5, i16, measuredWidth6, i14);
                }
                measuredWidth = -1;
                this.f15435e[1].layout(measuredWidth5, i16, measuredWidth6, i14);
            } else {
                measuredWidth = -1;
            }
            if (m18488k(this.f15435e[0])) {
                GravityEnum gravityEnum2 = this.f15443m;
                if (gravityEnum2 == GravityEnum.END) {
                    measuredWidth3 = i13 - this.f15444n;
                    measuredWidth4 = measuredWidth3 - this.f15435e[0].getMeasuredWidth();
                } else if (gravityEnum2 == GravityEnum.START) {
                    measuredWidth4 = i11 + this.f15444n;
                    measuredWidth3 = this.f15435e[0].getMeasuredWidth() + measuredWidth4;
                } else {
                    if (measuredWidth != -1 || i15 == -1) {
                        if (i15 == -1 && measuredWidth != -1) {
                            measuredWidth2 = this.f15435e[0].getMeasuredWidth();
                        } else if (i15 == -1) {
                            measuredWidth = ((i13 - i11) / 2) - (this.f15435e[0].getMeasuredWidth() / 2);
                            measuredWidth2 = this.f15435e[0].getMeasuredWidth();
                        }
                        i15 = measuredWidth + measuredWidth2;
                    } else {
                        measuredWidth = i15 - this.f15435e[0].getMeasuredWidth();
                    }
                    measuredWidth3 = i15;
                    measuredWidth4 = measuredWidth;
                }
                this.f15435e[0].layout(measuredWidth4, i16, measuredWidth3, i14);
            }
        }
        m18492l(this.f15432b, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fa  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.felin.optional.dialog.MDRootLayout.onMeasure(int, int):void");
    }

    public void setButtonGravity(GravityEnum gravityEnum) {
        this.f15443m = gravityEnum;
    }

    public void setButtonStackedGravity(GravityEnum gravityEnum) {
        for (MDButton mDButton : this.f15435e) {
            if (mDButton != null) {
                mDButton.setStackedGravity(gravityEnum);
            }
        }
    }

    public void setDividerColor(int i11) {
        this.f15445o.setColor(i11);
        invalidate();
    }

    public void setForceStack(boolean z11) {
        this.f15436f = z11;
        invalidate();
    }

    @TargetApi(11)
    public MDRootLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15433c = false;
        this.f15434d = false;
        this.f15435e = new MDButton[3];
        this.f15436f = false;
        this.f15437g = false;
        this.f15438h = true;
        this.f15443m = GravityEnum.START;
        m18490i(context, attributeSet, i11);
    }
}
