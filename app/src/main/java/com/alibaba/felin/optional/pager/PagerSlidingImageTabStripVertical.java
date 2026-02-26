package com.alibaba.felin.optional.pager;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.util.C1610e;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.felin.optional.pager.PagerSlidingImageTabStrip;
import p454oa.AbstractC19613c;
import p549ra.AbstractC20716f;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20718h;
import p549ra.AbstractC20721k;

/* loaded from: classes4.dex */
public class PagerSlidingImageTabStripVertical extends ScrollView {

    /* renamed from: J */
    public static final int[] f15824J = {R.attr.textColorPrimary, R.attr.padding, R.attr.paddingLeft, R.attr.paddingRight};

    /* renamed from: A */
    public int f15825A;

    /* renamed from: B */
    public boolean f15826B;

    /* renamed from: C */
    public boolean f15827C;

    /* renamed from: D */
    public boolean f15828D;

    /* renamed from: E */
    public boolean f15829E;

    /* renamed from: F */
    public int f15830F;

    /* renamed from: G */
    public int f15831G;

    /* renamed from: H */
    public int f15832H;

    /* renamed from: I */
    public ViewTreeObserver.OnGlobalLayoutListener f15833I;

    /* renamed from: a */
    public LinearLayout f15834a;

    /* renamed from: b */
    public LinearLayout.LayoutParams f15835b;

    /* renamed from: c */
    public LinearLayout.LayoutParams f15836c;

    /* renamed from: d */
    public final C4464f f15837d;

    /* renamed from: e */
    public final C4463e f15838e;

    /* renamed from: f */
    public ViewPager.InterfaceC2847i f15839f;

    /* renamed from: g */
    public ViewPager f15840g;

    /* renamed from: h */
    public int f15841h;

    /* renamed from: i */
    public int f15842i;

    /* renamed from: j */
    public float f15843j;

    /* renamed from: k */
    public Paint f15844k;

    /* renamed from: l */
    public Paint f15845l;

    /* renamed from: m */
    public int f15846m;

    /* renamed from: n */
    public int f15847n;

    /* renamed from: o */
    public int f15848o;

    /* renamed from: p */
    public int f15849p;

    /* renamed from: q */
    public int f15850q;

    /* renamed from: r */
    public int f15851r;

    /* renamed from: s */
    public int f15852s;

    /* renamed from: t */
    public int f15853t;

    /* renamed from: u */
    public int f15854u;

    /* renamed from: v */
    public int f15855v;

    /* renamed from: w */
    public ColorStateList f15856w;

    /* renamed from: x */
    public int f15857x;

    /* renamed from: y */
    public int f15858y;

    /* renamed from: z */
    public int f15859z;

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStripVertical$a */
    public class ViewOnClickListenerC4459a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f15860a;

        public ViewOnClickListenerC4459a(int i11) {
            this.f15860a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            if (PagerSlidingImageTabStripVertical.this.f15840g.getCurrentItem() == this.f15860a) {
                PagerSlidingImageTabStripVertical.m18728n(PagerSlidingImageTabStripVertical.this);
                return;
            }
            PagerSlidingImageTabStripVertical.m18725k(PagerSlidingImageTabStripVertical.this);
            PagerSlidingImageTabStripVertical.this.m18742z(PagerSlidingImageTabStripVertical.this.f15834a.getChildAt(PagerSlidingImageTabStripVertical.this.f15840g.getCurrentItem()));
            PagerSlidingImageTabStripVertical.this.f15840g.setCurrentItem(this.f15860a);
        }
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStripVertical$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC4460b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC4460b() {
        }

        /* renamed from: a */
        public final void m18743a() {
            PagerSlidingImageTabStripVertical.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View childAt = PagerSlidingImageTabStripVertical.this.f15834a.getChildAt(0);
            m18743a();
            if (PagerSlidingImageTabStripVertical.this.f15828D) {
                int width = childAt.getWidth() / 2;
                PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = PagerSlidingImageTabStripVertical.this;
                pagerSlidingImageTabStripVertical.f15859z = pagerSlidingImageTabStripVertical.f15825A = (pagerSlidingImageTabStripVertical.getWidth() / 2) - width;
            }
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical2 = PagerSlidingImageTabStripVertical.this;
            pagerSlidingImageTabStripVertical2.setPadding(pagerSlidingImageTabStripVertical2.f15859z, PagerSlidingImageTabStripVertical.this.getPaddingTop(), PagerSlidingImageTabStripVertical.this.f15825A, PagerSlidingImageTabStripVertical.this.getPaddingBottom());
            if (PagerSlidingImageTabStripVertical.this.f15830F == 0) {
                PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical3 = PagerSlidingImageTabStripVertical.this;
                pagerSlidingImageTabStripVertical3.f15830F = (pagerSlidingImageTabStripVertical3.getWidth() / 2) - PagerSlidingImageTabStripVertical.this.f15859z;
            }
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical4 = PagerSlidingImageTabStripVertical.this;
            pagerSlidingImageTabStripVertical4.f15842i = pagerSlidingImageTabStripVertical4.f15840g.getCurrentItem();
            PagerSlidingImageTabStripVertical.this.f15843j = 0.0f;
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical5 = PagerSlidingImageTabStripVertical.this;
            pagerSlidingImageTabStripVertical5.m18740x(pagerSlidingImageTabStripVertical5.f15842i, 0);
            PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical6 = PagerSlidingImageTabStripVertical.this;
            pagerSlidingImageTabStripVertical6.m18734A(pagerSlidingImageTabStripVertical6.f15842i);
        }
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStripVertical$c */
    public interface InterfaceC4461c {
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStripVertical$d */
    public interface InterfaceC4462d {
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStripVertical$e */
    public class C4463e implements ViewPager.InterfaceC2847i {
        public C4463e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: a */
        public void mo13475a(int i11, float f11, int i12) {
            PagerSlidingImageTabStripVertical.this.f15842i = i11;
            PagerSlidingImageTabStripVertical.this.f15843j = f11;
            PagerSlidingImageTabStripVertical.this.m18740x(i11, PagerSlidingImageTabStripVertical.this.f15841h > 0 ? (int) (PagerSlidingImageTabStripVertical.this.f15834a.getChildAt(i11).getWidth() * f11) : 0);
            PagerSlidingImageTabStripVertical.this.invalidate();
            ViewPager.InterfaceC2847i interfaceC2847i = PagerSlidingImageTabStripVertical.this.f15839f;
            if (interfaceC2847i != null) {
                interfaceC2847i.mo13475a(i11, f11, i12);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: b */
        public void mo13476b(int i11) {
            if (i11 == 0) {
                PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical = PagerSlidingImageTabStripVertical.this;
                pagerSlidingImageTabStripVertical.m18740x(pagerSlidingImageTabStripVertical.f15840g.getCurrentItem(), 0);
            }
            PagerSlidingImageTabStripVertical.this.m18741y(PagerSlidingImageTabStripVertical.this.f15834a.getChildAt(PagerSlidingImageTabStripVertical.this.f15840g.getCurrentItem()));
            if (PagerSlidingImageTabStripVertical.this.f15840g.getCurrentItem() - 1 >= 0) {
                PagerSlidingImageTabStripVertical.this.m18742z(PagerSlidingImageTabStripVertical.this.f15834a.getChildAt(PagerSlidingImageTabStripVertical.this.f15840g.getCurrentItem() - 1));
            }
            if (PagerSlidingImageTabStripVertical.this.f15840g.getCurrentItem() + 1 <= PagerSlidingImageTabStripVertical.this.f15840g.getAdapter().mo17375f() - 1) {
                PagerSlidingImageTabStripVertical.this.m18742z(PagerSlidingImageTabStripVertical.this.f15834a.getChildAt(PagerSlidingImageTabStripVertical.this.f15840g.getCurrentItem() + 1));
            }
            ViewPager.InterfaceC2847i interfaceC2847i = PagerSlidingImageTabStripVertical.this.f15839f;
            if (interfaceC2847i != null) {
                interfaceC2847i.mo13476b(i11);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: c */
        public void mo13477c(int i11) {
            PagerSlidingImageTabStripVertical.this.m18734A(i11);
            ViewPager.InterfaceC2847i interfaceC2847i = PagerSlidingImageTabStripVertical.this.f15839f;
            if (interfaceC2847i != null) {
                interfaceC2847i.mo13477c(i11);
            }
        }

        public /* synthetic */ C4463e(PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical, ViewOnClickListenerC4459a viewOnClickListenerC4459a) {
            this();
        }
    }

    public PagerSlidingImageTabStripVertical(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15837d = new C4464f(this, 0 == true ? 1 : 0);
        this.f15838e = new C4463e(this, 0 == true ? 1 : 0);
        this.f15842i = 0;
        this.f15843j = 0.0f;
        this.f15847n = 2;
        this.f15848o = 0;
        this.f15850q = 0;
        this.f15851r = 0;
        this.f15853t = 3;
        this.f15854u = 8;
        this.f15855v = 14;
        this.f15856w = null;
        this.f15857x = 73;
        this.f15858y = 73;
        this.f15859z = 0;
        this.f15825A = 0;
        this.f15826B = false;
        this.f15828D = false;
        this.f15829E = true;
        this.f15831G = 0;
        this.f15833I = new ViewTreeObserverOnGlobalLayoutListenerC4460b();
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15834a = linearLayout;
        linearLayout.setOrientation(1);
        addView(this.f15834a);
        Paint paint = new Paint();
        this.f15844k = paint;
        paint.setAntiAlias(true);
        this.f15844k.setStyle(Paint.Style.FILL);
        this.f15832H = AbstractC20716f.f61023b;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f15830F = (int) TypedValue.applyDimension(1, this.f15830F, displayMetrics);
        this.f15847n = (int) TypedValue.applyDimension(1, this.f15847n, displayMetrics);
        this.f15848o = (int) TypedValue.applyDimension(1, this.f15848o, displayMetrics);
        this.f15851r = (int) TypedValue.applyDimension(1, this.f15851r, displayMetrics);
        this.f15853t = (int) TypedValue.applyDimension(1, this.f15853t, displayMetrics);
        this.f15850q = (int) TypedValue.applyDimension(1, this.f15850q, displayMetrics);
        this.f15855v = (int) TypedValue.applyDimension(2, this.f15855v, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, this.f15857x, displayMetrics);
        this.f15857x = iApplyDimension;
        this.f15858y = iApplyDimension;
        this.f15854u = (int) TypedValue.applyDimension(1, this.f15854u, displayMetrics);
        Paint paint2 = new Paint();
        this.f15845l = paint2;
        paint2.setAntiAlias(true);
        this.f15845l.setStrokeWidth(this.f15850q);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f15824J);
        int color = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.black));
        this.f15849p = color;
        this.f15852s = color;
        this.f15846m = color;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f15859z = dimensionPixelSize > 0 ? dimensionPixelSize : typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f15825A = dimensionPixelSize <= 0 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC20721k.f61179Z1);
        this.f15846m = typedArrayObtainStyledAttributes2.getColor(AbstractC20721k.f61199d2, this.f15846m);
        this.f15847n = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61204e2, this.f15847n);
        this.f15849p = typedArrayObtainStyledAttributes2.getColor(AbstractC20721k.f61260q2, this.f15849p);
        this.f15848o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61264r2, this.f15848o);
        this.f15852s = typedArrayObtainStyledAttributes2.getColor(AbstractC20721k.f61184a2, this.f15852s);
        this.f15850q = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61194c2, this.f15850q);
        this.f15851r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61189b2, this.f15851r);
        this.f15826B = typedArrayObtainStyledAttributes2.getBoolean(AbstractC20721k.f61219h2, this.f15826B);
        this.f15830F = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61214g2, this.f15830F);
        this.f15828D = typedArrayObtainStyledAttributes2.getBoolean(AbstractC20721k.f61209f2, this.f15828D);
        this.f15853t = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61229j2, this.f15853t);
        this.f15832H = typedArrayObtainStyledAttributes2.getResourceId(AbstractC20721k.f61224i2, this.f15832H);
        this.f15855v = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61252o2, this.f15855v);
        this.f15856w = typedArrayObtainStyledAttributes2.hasValue(AbstractC20721k.f61244m2) ? typedArrayObtainStyledAttributes2.getColorStateList(AbstractC20721k.f61244m2) : null;
        this.f15829E = typedArrayObtainStyledAttributes2.getBoolean(AbstractC20721k.f61234k2, this.f15829E);
        int i12 = typedArrayObtainStyledAttributes2.getInt(AbstractC20721k.f61239l2, 150);
        typedArrayObtainStyledAttributes2.getString(AbstractC20721k.f61248n2);
        typedArrayObtainStyledAttributes2.recycle();
        if (this.f15856w == null) {
            this.f15856w = m18738v(color, color, Color.argb(i12, Color.red(color), Color.green(color), Color.blue(color)));
        }
        this.f15835b = new LinearLayout.LayoutParams(this.f15857x, this.f15858y);
        this.f15836c = new LinearLayout.LayoutParams(0, 0);
        this.f15835b.setMargins(0, 0, this.f15854u, 0);
    }

    private C1610e getIndicatorCoordinates() {
        int i11;
        View childAt = this.f15834a.getChildAt(this.f15842i);
        if (childAt == null) {
            childAt = this.f15834a.getChildAt(0);
        }
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f15843j > 0.0f && (i11 = this.f15842i) < this.f15841h - 1) {
            View childAt2 = this.f15834a.getChildAt(i11 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f11 = this.f15843j;
            left = (left2 * f11) + ((1.0f - f11) * left);
            right = (right2 * f11) + ((1.0f - f11) * right);
        }
        return new C1610e(Float.valueOf(left), Float.valueOf(right));
    }

    /* renamed from: k */
    public static /* synthetic */ InterfaceC4462d m18725k(PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical) {
        pagerSlidingImageTabStripVertical.getClass();
        return null;
    }

    /* renamed from: n */
    public static /* synthetic */ InterfaceC4461c m18728n(PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical) {
        pagerSlidingImageTabStripVertical.getClass();
        return null;
    }

    /* renamed from: A */
    public final void m18734A(int i11) {
        for (int i12 = 0; i12 < this.f15841h; i12++) {
            View childAt = this.f15834a.getChildAt(i12);
            if (i12 == i11) {
                m18741y(childAt);
            } else {
                m18742z(childAt);
            }
        }
    }

    /* renamed from: B */
    public final void m18735B() {
        for (int i11 = 0; i11 < this.f15841h; i11++) {
            View childAt = this.f15834a.getChildAt(i11);
            childAt.setBackgroundResource(this.f15832H);
            int i12 = this.f15853t;
            childAt.setPadding(i12, i12, i12, i12);
        }
    }

    public int getCurrentSelectedPosition() {
        return this.f15842i;
    }

    public int getDividerColor() {
        return this.f15852s;
    }

    public int getDividerPadding() {
        return this.f15851r;
    }

    public int getDividerWidth() {
        return this.f15850q;
    }

    public int getIndicatorColor() {
        return this.f15846m;
    }

    public int getIndicatorHeight() {
        return this.f15847n;
    }

    public int getScrollOffset() {
        return this.f15830F;
    }

    public boolean getShouldExpand() {
        return this.f15826B;
    }

    public int getTabBackground() {
        return this.f15832H;
    }

    public int getTabPaddingLeftRight() {
        return this.f15853t;
    }

    public ColorStateList getTextColor() {
        return this.f15856w;
    }

    public int getTextSize() {
        return this.f15855v;
    }

    public int getUnderlineColor() {
        return this.f15849p;
    }

    public int getUnderlineHeight() {
        return this.f15848o;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f15840g == null || this.f15837d.m18744a()) {
            return;
        }
        this.f15840g.getAdapter().m57585n(this.f15837d);
        this.f15837d.m18745b(true);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f15840g == null || !this.f15837d.m18744a()) {
            return;
        }
        try {
            this.f15840g.getAdapter().m57591v(this.f15837d);
        } catch (IllegalArgumentException e11) {
            AbstractC19613c.m62630a("PagerSlidingImageTabStripVertical", e11.getMessage());
        } catch (IllegalStateException e12) {
            AbstractC19613c.m62630a("PagerSlidingImageTabStripVertical", e12.getMessage());
        }
        this.f15837d.m18745b(false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        isInEditMode();
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        boolean z12 = this.f15828D;
        if ((z12 || this.f15859z > 0 || this.f15825A > 0) && z12) {
            this.f15834a.setMinimumWidth(getWidth());
            setClipToPadding(false);
        }
        if (this.f15834a.getChildCount() > 0) {
            this.f15834a.getChildAt(0).getViewTreeObserver().addOnGlobalLayoutListener(this.f15833I);
        }
        super.onLayout(z11, i11, i12, i13, i14);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        PagerSlidingImageTabStrip.SavedState savedState = (PagerSlidingImageTabStrip.SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i11 = savedState.f15817a;
        this.f15842i = i11;
        if (i11 != 0 && this.f15834a.getChildCount() > 0) {
            m18742z(this.f15834a.getChildAt(0));
            m18741y(this.f15834a.getChildAt(this.f15842i));
        }
        requestLayout();
    }

    @Override // android.widget.ScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        PagerSlidingImageTabStrip.SavedState savedState = new PagerSlidingImageTabStrip.SavedState(super.onSaveInstanceState());
        savedState.f15817a = this.f15842i;
        return savedState;
    }

    public void setAllCaps(boolean z11) {
        this.f15829E = z11;
    }

    public void setCurrentItem(int i11) {
        m18740x(i11, 0);
    }

    public void setDividerColor(int i11) {
        this.f15852s = i11;
        invalidate();
    }

    public void setDividerColorResource(int i11) {
        this.f15852s = getResources().getColor(i11);
        invalidate();
    }

    public void setDividerPadding(int i11) {
        this.f15851r = i11;
        invalidate();
    }

    public void setDividerWidth(int i11) {
        this.f15850q = i11;
        invalidate();
    }

    public void setIndicatorColor(int i11) {
        this.f15846m = i11;
        invalidate();
    }

    public void setIndicatorColorResource(int i11) {
        this.f15846m = getResources().getColor(i11);
        invalidate();
    }

    public void setIndicatorHeight(int i11) {
        this.f15847n = i11;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.InterfaceC2847i interfaceC2847i) {
        this.f15839f = interfaceC2847i;
    }

    public void setOnTabReselectedListener(InterfaceC4461c interfaceC4461c) {
    }

    public void setScrollOffset(int i11) {
        this.f15830F = i11;
        invalidate();
    }

    public void setShouldExpand(boolean z11) {
        this.f15826B = z11;
        if (this.f15840g != null) {
            requestLayout();
        }
    }

    public void setTabBackground(int i11) {
        this.f15832H = i11;
    }

    public void setTabPaddingLeftRight(int i11) {
        this.f15853t = i11;
        m18735B();
    }

    public void setTabViewClickListener(InterfaceC4462d interfaceC4462d) {
    }

    public void setTextColor(int i11) {
        setTextColor(m18737u(i11));
    }

    public void setTextColorResource(int i11) {
        setTextColor(getResources().getColor(i11));
    }

    public void setTextColorStateListResource(int i11) {
        setTextColor(getResources().getColorStateList(i11));
    }

    public void setTextSize(int i11) {
        this.f15855v = i11;
        m18735B();
    }

    public void setUnderlineColor(int i11) {
        this.f15849p = i11;
        invalidate();
    }

    public void setUnderlineColorResource(int i11) {
        this.f15849p = getResources().getColor(i11);
        invalidate();
    }

    public void setUnderlineHeight(int i11) {
        this.f15848o = i11;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f15840g = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        viewPager.getAdapter();
        this.f15827C = false;
        viewPager.setOnPageChangeListener(this.f15838e);
        viewPager.getAdapter().m57585n(this.f15837d);
        this.f15837d.m18745b(true);
        m18739w();
    }

    /* renamed from: t */
    public final void m18736t(int i11, CharSequence charSequence, View view) {
        TextView textView = (TextView) view.findViewById(AbstractC20717g.f61041p);
        if (textView != null && charSequence != null) {
            textView.setText(charSequence);
        }
        view.setFocusable(true);
        view.setOnClickListener(new ViewOnClickListenerC4459a(i11));
        if (((Integer) view.getTag()).intValue() == 1) {
            this.f15834a.addView(view, i11, this.f15836c);
        } else {
            this.f15834a.addView(view, i11, this.f15835b);
        }
    }

    /* renamed from: u */
    public final ColorStateList m18737u(int i11) {
        return new ColorStateList(new int[][]{new int[0]}, new int[]{i11});
    }

    /* renamed from: v */
    public final ColorStateList m18738v(int i11, int i12, int i13) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{i11, i12, i13});
    }

    /* renamed from: w */
    public void m18739w() {
        this.f15834a.removeAllViews();
        this.f15841h = this.f15840g.getAdapter().mo17375f();
        for (int i11 = 0; i11 < this.f15841h; i11++) {
            if (this.f15827C) {
                AbstractC0272a.m854a(this.f15840g.getAdapter());
                throw null;
            }
            m18736t(i11, this.f15840g.getAdapter().m57582i(i11), LayoutInflater.from(getContext()).inflate(AbstractC20718h.f61065n, (ViewGroup) this, false));
        }
        m18735B();
    }

    /* renamed from: x */
    public final void m18740x(int i11, int i12) {
        if (this.f15841h == 0) {
            return;
        }
        int top = this.f15834a.getChildAt(i11).getTop() + i12;
        if (i11 > 0 || i12 > 0) {
            int i13 = top - this.f15830F;
            C1610e indicatorCoordinates = getIndicatorCoordinates();
            top = (int) (i13 + ((((Float) indicatorCoordinates.f6276b).floatValue() - ((Float) indicatorCoordinates.f6275a).floatValue()) / 2.0f));
        }
        if (top != this.f15831G) {
            this.f15831G = top;
            scrollTo(0, top);
        }
    }

    /* renamed from: y */
    public final void m18741y(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(AbstractC20717g.f61041p);
            if (textView != null) {
                textView.setSelected(true);
            }
            if (this.f15827C) {
                AbstractC0272a.m854a(this.f15840g.getAdapter());
                throw null;
            }
        }
    }

    /* renamed from: z */
    public final void m18742z(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(AbstractC20717g.f61041p);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f15827C) {
                AbstractC0272a.m854a(this.f15840g.getAdapter());
                throw null;
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStripVertical$f */
    public class C4464f extends DataSetObserver {

        /* renamed from: a */
        public boolean f15864a;

        public C4464f() {
            this.f15864a = false;
        }

        /* renamed from: a */
        public boolean m18744a() {
            return this.f15864a;
        }

        /* renamed from: b */
        public void m18745b(boolean z11) {
            this.f15864a = z11;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerSlidingImageTabStripVertical.this.m18739w();
        }

        public /* synthetic */ C4464f(PagerSlidingImageTabStripVertical pagerSlidingImageTabStripVertical, ViewOnClickListenerC4459a viewOnClickListenerC4459a) {
            this();
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f15856w = colorStateList;
        m18735B();
    }
}
