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
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.util.C1610e;
import androidx.viewpager.widget.ViewPager;
import p454oa.AbstractC19613c;
import p549ra.AbstractC20716f;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20718h;
import p549ra.AbstractC20721k;

/* loaded from: classes4.dex */
public class PagerSlidingImageTabStrip extends HorizontalScrollView {

    /* renamed from: J */
    public static final int[] f15781J = {R.attr.textColorPrimary, R.attr.padding, R.attr.paddingLeft, R.attr.paddingRight};

    /* renamed from: A */
    public int f15782A;

    /* renamed from: B */
    public boolean f15783B;

    /* renamed from: C */
    public boolean f15784C;

    /* renamed from: D */
    public boolean f15785D;

    /* renamed from: E */
    public boolean f15786E;

    /* renamed from: F */
    public int f15787F;

    /* renamed from: G */
    public int f15788G;

    /* renamed from: H */
    public int f15789H;

    /* renamed from: I */
    public ViewTreeObserver.OnGlobalLayoutListener f15790I;

    /* renamed from: a */
    public LinearLayout f15791a;

    /* renamed from: b */
    public LinearLayout.LayoutParams f15792b;

    /* renamed from: c */
    public LinearLayout.LayoutParams f15793c;

    /* renamed from: d */
    public final C4458f f15794d;

    /* renamed from: e */
    public final C4457e f15795e;

    /* renamed from: f */
    public ViewPager.InterfaceC2847i f15796f;

    /* renamed from: g */
    public ViewPager f15797g;

    /* renamed from: h */
    public int f15798h;

    /* renamed from: i */
    public int f15799i;

    /* renamed from: j */
    public float f15800j;

    /* renamed from: k */
    public Paint f15801k;

    /* renamed from: l */
    public Paint f15802l;

    /* renamed from: m */
    public int f15803m;

    /* renamed from: n */
    public int f15804n;

    /* renamed from: o */
    public int f15805o;

    /* renamed from: p */
    public int f15806p;

    /* renamed from: q */
    public int f15807q;

    /* renamed from: r */
    public int f15808r;

    /* renamed from: s */
    public int f15809s;

    /* renamed from: t */
    public int f15810t;

    /* renamed from: u */
    public int f15811u;

    /* renamed from: v */
    public int f15812v;

    /* renamed from: w */
    public ColorStateList f15813w;

    /* renamed from: x */
    public int f15814x;

    /* renamed from: y */
    public int f15815y;

    /* renamed from: z */
    public int f15816z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4452a();

        /* renamed from: a */
        public int f15817a;

        /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStrip$SavedState$a */
        public static class C4452a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, ViewOnClickListenerC4453a viewOnClickListenerC4453a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f15817a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f15817a = parcel.readInt();
        }
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStrip$a */
    public class ViewOnClickListenerC4453a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f15818a;

        public ViewOnClickListenerC4453a(int i11) {
            this.f15818a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            if (PagerSlidingImageTabStrip.this.f15797g.getCurrentItem() == this.f15818a) {
                PagerSlidingImageTabStrip.m18695n(PagerSlidingImageTabStrip.this);
                return;
            }
            PagerSlidingImageTabStrip.m18692k(PagerSlidingImageTabStrip.this);
            PagerSlidingImageTabStrip.this.m18709z(PagerSlidingImageTabStrip.this.f15791a.getChildAt(PagerSlidingImageTabStrip.this.f15797g.getCurrentItem()));
            PagerSlidingImageTabStrip.this.f15797g.setCurrentItem(this.f15818a);
        }
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStrip$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC4454b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC4454b() {
        }

        /* renamed from: a */
        public final void m18712a() {
            PagerSlidingImageTabStrip.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View childAt = PagerSlidingImageTabStrip.this.f15791a.getChildAt(0);
            m18712a();
            if (PagerSlidingImageTabStrip.this.f15785D) {
                int width = childAt.getWidth() / 2;
                PagerSlidingImageTabStrip pagerSlidingImageTabStrip = PagerSlidingImageTabStrip.this;
                pagerSlidingImageTabStrip.f15816z = pagerSlidingImageTabStrip.f15782A = (pagerSlidingImageTabStrip.getWidth() / 2) - width;
            }
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip2 = PagerSlidingImageTabStrip.this;
            pagerSlidingImageTabStrip2.setPadding(pagerSlidingImageTabStrip2.f15816z, PagerSlidingImageTabStrip.this.getPaddingTop(), PagerSlidingImageTabStrip.this.f15782A, PagerSlidingImageTabStrip.this.getPaddingBottom());
            if (PagerSlidingImageTabStrip.this.f15787F == 0) {
                PagerSlidingImageTabStrip pagerSlidingImageTabStrip3 = PagerSlidingImageTabStrip.this;
                pagerSlidingImageTabStrip3.f15787F = (pagerSlidingImageTabStrip3.getWidth() / 2) - PagerSlidingImageTabStrip.this.f15816z;
            }
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip4 = PagerSlidingImageTabStrip.this;
            pagerSlidingImageTabStrip4.f15799i = pagerSlidingImageTabStrip4.f15797g.getCurrentItem();
            PagerSlidingImageTabStrip.this.f15800j = 0.0f;
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip5 = PagerSlidingImageTabStrip.this;
            pagerSlidingImageTabStrip5.m18707x(pagerSlidingImageTabStrip5.f15799i, 0);
            PagerSlidingImageTabStrip pagerSlidingImageTabStrip6 = PagerSlidingImageTabStrip.this;
            pagerSlidingImageTabStrip6.m18701A(pagerSlidingImageTabStrip6.f15799i);
        }
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStrip$c */
    public interface InterfaceC4455c {
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStrip$d */
    public interface InterfaceC4456d {
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStrip$e */
    public class C4457e implements ViewPager.InterfaceC2847i {
        public C4457e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: a */
        public void mo13475a(int i11, float f11, int i12) {
            PagerSlidingImageTabStrip.this.f15799i = i11;
            PagerSlidingImageTabStrip.this.f15800j = f11;
            PagerSlidingImageTabStrip.this.m18707x(i11, PagerSlidingImageTabStrip.this.f15798h > 0 ? (int) (PagerSlidingImageTabStrip.this.f15791a.getChildAt(i11).getWidth() * f11) : 0);
            PagerSlidingImageTabStrip.this.invalidate();
            ViewPager.InterfaceC2847i interfaceC2847i = PagerSlidingImageTabStrip.this.f15796f;
            if (interfaceC2847i != null) {
                interfaceC2847i.mo13475a(i11, f11, i12);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: b */
        public void mo13476b(int i11) {
            if (i11 == 0) {
                PagerSlidingImageTabStrip pagerSlidingImageTabStrip = PagerSlidingImageTabStrip.this;
                pagerSlidingImageTabStrip.m18707x(pagerSlidingImageTabStrip.f15797g.getCurrentItem(), 0);
            }
            PagerSlidingImageTabStrip.this.m18708y(PagerSlidingImageTabStrip.this.f15791a.getChildAt(PagerSlidingImageTabStrip.this.f15797g.getCurrentItem()));
            if (PagerSlidingImageTabStrip.this.f15797g.getCurrentItem() - 1 >= 0) {
                PagerSlidingImageTabStrip.this.m18709z(PagerSlidingImageTabStrip.this.f15791a.getChildAt(PagerSlidingImageTabStrip.this.f15797g.getCurrentItem() - 1));
            }
            if (PagerSlidingImageTabStrip.this.f15797g.getCurrentItem() + 1 <= PagerSlidingImageTabStrip.this.f15797g.getAdapter().mo17375f() - 1) {
                PagerSlidingImageTabStrip.this.m18709z(PagerSlidingImageTabStrip.this.f15791a.getChildAt(PagerSlidingImageTabStrip.this.f15797g.getCurrentItem() + 1));
            }
            ViewPager.InterfaceC2847i interfaceC2847i = PagerSlidingImageTabStrip.this.f15796f;
            if (interfaceC2847i != null) {
                interfaceC2847i.mo13476b(i11);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: c */
        public void mo13477c(int i11) {
            PagerSlidingImageTabStrip.this.m18701A(i11);
            ViewPager.InterfaceC2847i interfaceC2847i = PagerSlidingImageTabStrip.this.f15796f;
            if (interfaceC2847i != null) {
                interfaceC2847i.mo13477c(i11);
            }
        }

        public /* synthetic */ C4457e(PagerSlidingImageTabStrip pagerSlidingImageTabStrip, ViewOnClickListenerC4453a viewOnClickListenerC4453a) {
            this();
        }
    }

    public PagerSlidingImageTabStrip(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15794d = new C4458f(this, 0 == true ? 1 : 0);
        this.f15795e = new C4457e(this, 0 == true ? 1 : 0);
        this.f15799i = 0;
        this.f15800j = 0.0f;
        this.f15804n = 2;
        this.f15805o = 0;
        this.f15807q = 0;
        this.f15808r = 0;
        this.f15810t = 3;
        this.f15811u = 4;
        this.f15812v = 14;
        this.f15813w = null;
        this.f15814x = 73;
        this.f15815y = 73;
        this.f15816z = 0;
        this.f15782A = 0;
        this.f15783B = false;
        this.f15785D = false;
        this.f15786E = true;
        this.f15788G = 0;
        this.f15790I = new ViewTreeObserverOnGlobalLayoutListenerC4454b();
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15791a = linearLayout;
        linearLayout.setOrientation(0);
        addView(this.f15791a);
        Paint paint = new Paint();
        this.f15801k = paint;
        paint.setAntiAlias(true);
        this.f15801k.setStyle(Paint.Style.FILL);
        this.f15789H = AbstractC20716f.f61023b;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f15787F = (int) TypedValue.applyDimension(1, this.f15787F, displayMetrics);
        this.f15804n = (int) TypedValue.applyDimension(1, this.f15804n, displayMetrics);
        this.f15805o = (int) TypedValue.applyDimension(1, this.f15805o, displayMetrics);
        this.f15808r = (int) TypedValue.applyDimension(1, this.f15808r, displayMetrics);
        this.f15810t = (int) TypedValue.applyDimension(1, this.f15810t, displayMetrics);
        this.f15807q = (int) TypedValue.applyDimension(1, this.f15807q, displayMetrics);
        this.f15812v = (int) TypedValue.applyDimension(2, this.f15812v, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, this.f15814x, displayMetrics);
        this.f15814x = iApplyDimension;
        this.f15815y = iApplyDimension;
        this.f15811u = (int) TypedValue.applyDimension(1, this.f15811u, displayMetrics);
        Paint paint2 = new Paint();
        this.f15802l = paint2;
        paint2.setAntiAlias(true);
        this.f15802l.setStrokeWidth(this.f15807q);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f15781J);
        int color = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.black));
        this.f15806p = color;
        this.f15809s = color;
        this.f15803m = color;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f15816z = dimensionPixelSize > 0 ? dimensionPixelSize : typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f15782A = dimensionPixelSize <= 0 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC20721k.f61179Z1);
        this.f15803m = typedArrayObtainStyledAttributes2.getColor(AbstractC20721k.f61199d2, this.f15803m);
        this.f15804n = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61204e2, this.f15804n);
        this.f15806p = typedArrayObtainStyledAttributes2.getColor(AbstractC20721k.f61260q2, this.f15806p);
        this.f15805o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61264r2, this.f15805o);
        this.f15809s = typedArrayObtainStyledAttributes2.getColor(AbstractC20721k.f61184a2, this.f15809s);
        this.f15807q = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61194c2, this.f15807q);
        this.f15808r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61189b2, this.f15808r);
        this.f15783B = typedArrayObtainStyledAttributes2.getBoolean(AbstractC20721k.f61219h2, this.f15783B);
        this.f15787F = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61214g2, this.f15787F);
        this.f15785D = typedArrayObtainStyledAttributes2.getBoolean(AbstractC20721k.f61209f2, this.f15785D);
        this.f15810t = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61229j2, this.f15810t);
        this.f15789H = typedArrayObtainStyledAttributes2.getResourceId(AbstractC20721k.f61224i2, this.f15789H);
        this.f15812v = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61252o2, this.f15812v);
        this.f15813w = typedArrayObtainStyledAttributes2.hasValue(AbstractC20721k.f61244m2) ? typedArrayObtainStyledAttributes2.getColorStateList(AbstractC20721k.f61244m2) : null;
        this.f15786E = typedArrayObtainStyledAttributes2.getBoolean(AbstractC20721k.f61234k2, this.f15786E);
        int i12 = typedArrayObtainStyledAttributes2.getInt(AbstractC20721k.f61239l2, 150);
        typedArrayObtainStyledAttributes2.recycle();
        if (this.f15813w == null) {
            this.f15813w = m18705v(color, color, Color.argb(i12, Color.red(color), Color.green(color), Color.blue(color)));
        }
        this.f15792b = new LinearLayout.LayoutParams(this.f15814x, this.f15815y);
        this.f15793c = new LinearLayout.LayoutParams(0, 0);
        this.f15792b.setMargins(0, 0, this.f15811u, 0);
    }

    private C1610e getIndicatorCoordinates() {
        int i11;
        View childAt = this.f15791a.getChildAt(this.f15799i);
        if (childAt == null) {
            childAt = this.f15791a.getChildAt(this.f15797g.getCurrentItem());
        }
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f15800j > 0.0f && (i11 = this.f15799i) < this.f15798h - 1) {
            View childAt2 = this.f15791a.getChildAt(i11 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f11 = this.f15800j;
            left = (left2 * f11) + ((1.0f - f11) * left);
            right = (right2 * f11) + ((1.0f - f11) * right);
        }
        return new C1610e(Float.valueOf(left), Float.valueOf(right));
    }

    /* renamed from: k */
    public static /* synthetic */ InterfaceC4456d m18692k(PagerSlidingImageTabStrip pagerSlidingImageTabStrip) {
        pagerSlidingImageTabStrip.getClass();
        return null;
    }

    /* renamed from: n */
    public static /* synthetic */ InterfaceC4455c m18695n(PagerSlidingImageTabStrip pagerSlidingImageTabStrip) {
        pagerSlidingImageTabStrip.getClass();
        return null;
    }

    /* renamed from: A */
    public final void m18701A(int i11) {
        for (int i12 = 0; i12 < this.f15798h; i12++) {
            View childAt = this.f15791a.getChildAt(i12);
            if (i12 == i11) {
                m18708y(childAt);
            } else {
                m18709z(childAt);
            }
        }
    }

    /* renamed from: B */
    public final void m18702B() {
        for (int i11 = 0; i11 < this.f15798h; i11++) {
            View childAt = this.f15791a.getChildAt(i11);
            childAt.setBackgroundResource(this.f15789H);
            int i12 = this.f15810t;
            childAt.setPadding(i12, i12, i12, i12);
        }
    }

    public int getCurrentSelectedPosition() {
        return this.f15799i;
    }

    public int getDividerColor() {
        return this.f15809s;
    }

    public int getDividerPadding() {
        return this.f15808r;
    }

    public int getDividerWidth() {
        return this.f15807q;
    }

    public int getIndicatorColor() {
        return this.f15803m;
    }

    public int getIndicatorHeight() {
        return this.f15804n;
    }

    public int getScrollOffset() {
        return this.f15787F;
    }

    public boolean getShouldExpand() {
        return this.f15783B;
    }

    public int getTabBackground() {
        return this.f15789H;
    }

    public int getTabPaddingLeftRight() {
        return this.f15810t;
    }

    public ColorStateList getTextColor() {
        return this.f15813w;
    }

    public int getTextSize() {
        return this.f15812v;
    }

    public int getUnderlineColor() {
        return this.f15806p;
    }

    public int getUnderlineHeight() {
        return this.f15805o;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f15797g == null || this.f15794d.m18713a()) {
            return;
        }
        this.f15797g.getAdapter().m57585n(this.f15794d);
        this.f15794d.m18714b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f15797g == null || !this.f15794d.m18713a()) {
            return;
        }
        try {
            this.f15797g.getAdapter().m57591v(this.f15794d);
        } catch (IllegalArgumentException e11) {
            AbstractC19613c.m62630a("PagerSlidingImageTabStrip", e11.getMessage());
        } catch (IllegalStateException e12) {
            AbstractC19613c.m62630a("PagerSlidingImageTabStrip", e12.getMessage());
        }
        this.f15794d.m18714b(false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        isInEditMode();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        boolean z12 = this.f15785D;
        if ((z12 || this.f15816z > 0 || this.f15782A > 0) && z12) {
            this.f15791a.setMinimumWidth(getWidth());
            setClipToPadding(false);
        }
        if (this.f15791a.getChildCount() > 0) {
            this.f15791a.getChildAt(0).getViewTreeObserver().addOnGlobalLayoutListener(this.f15790I);
        }
        super.onLayout(z11, i11, i12, i13, i14);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        try {
            super.onRestoreInstanceState(savedState.getSuperState());
        } catch (Exception unused) {
        }
        int i11 = savedState.f15817a;
        this.f15799i = i11;
        if (i11 != 0 && this.f15791a.getChildCount() > 0) {
            m18709z(this.f15791a.getChildAt(0));
            m18708y(this.f15791a.getChildAt(this.f15799i));
        }
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15817a = this.f15799i;
        return savedState;
    }

    public void setAllCaps(boolean z11) {
        this.f15786E = z11;
    }

    public void setCurrentItem(int i11) {
        m18707x(i11, 0);
    }

    public void setDividerColor(int i11) {
        this.f15809s = i11;
        invalidate();
    }

    public void setDividerColorResource(int i11) {
        this.f15809s = getResources().getColor(i11);
        invalidate();
    }

    public void setDividerPadding(int i11) {
        this.f15808r = i11;
        invalidate();
    }

    public void setDividerWidth(int i11) {
        this.f15807q = i11;
        invalidate();
    }

    public void setIndicatorColor(int i11) {
        this.f15803m = i11;
        invalidate();
    }

    public void setIndicatorColorResource(int i11) {
        this.f15803m = getResources().getColor(i11);
        invalidate();
    }

    public void setIndicatorHeight(int i11) {
        this.f15804n = i11;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.InterfaceC2847i interfaceC2847i) {
        this.f15796f = interfaceC2847i;
    }

    public void setOnTabReselectedListener(InterfaceC4455c interfaceC4455c) {
    }

    public void setScrollOffset(int i11) {
        this.f15787F = i11;
        invalidate();
    }

    public void setShouldExpand(boolean z11) {
        this.f15783B = z11;
        if (this.f15797g != null) {
            requestLayout();
        }
    }

    public void setTabBackground(int i11) {
        this.f15789H = i11;
    }

    public void setTabPaddingLeftRight(int i11) {
        this.f15810t = i11;
        m18702B();
    }

    public void setTabViewClickListener(InterfaceC4456d interfaceC4456d) {
    }

    public void setTextColor(int i11) {
        setTextColor(m18704u(i11));
    }

    public void setTextColorResource(int i11) {
        setTextColor(getResources().getColor(i11));
    }

    public void setTextColorStateListResource(int i11) {
        setTextColor(getResources().getColorStateList(i11));
    }

    public void setTextSize(int i11) {
        this.f15812v = i11;
        m18702B();
    }

    public void setUnderlineColor(int i11) {
        this.f15806p = i11;
        invalidate();
    }

    public void setUnderlineColorResource(int i11) {
        this.f15806p = getResources().getColor(i11);
        invalidate();
    }

    public void setUnderlineHeight(int i11) {
        this.f15805o = i11;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f15797g = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        viewPager.getAdapter();
        this.f15784C = false;
        viewPager.setOnPageChangeListener(this.f15795e);
        viewPager.getAdapter().m57585n(this.f15794d);
        this.f15794d.m18714b(true);
        m18706w();
    }

    /* renamed from: t */
    public final void m18703t(int i11, CharSequence charSequence, View view) {
        TextView textView = (TextView) view.findViewById(AbstractC20717g.f61041p);
        if (textView != null && charSequence != null) {
            textView.setText(charSequence);
        }
        view.setFocusable(true);
        view.setOnClickListener(new ViewOnClickListenerC4453a(i11));
        if (((Integer) view.getTag()).intValue() == 1) {
            this.f15791a.addView(view, i11, this.f15793c);
        } else {
            this.f15791a.addView(view, i11, this.f15792b);
        }
    }

    /* renamed from: u */
    public final ColorStateList m18704u(int i11) {
        return new ColorStateList(new int[][]{new int[0]}, new int[]{i11});
    }

    /* renamed from: v */
    public final ColorStateList m18705v(int i11, int i12, int i13) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{i11, i12, i13});
    }

    /* renamed from: w */
    public void m18706w() {
        this.f15791a.removeAllViews();
        this.f15798h = this.f15797g.getAdapter().mo17375f();
        for (int i11 = 0; i11 < this.f15798h; i11++) {
            if (this.f15784C) {
                AbstractC0272a.m854a(this.f15797g.getAdapter());
                throw null;
            }
            m18703t(i11, this.f15797g.getAdapter().m57582i(i11), LayoutInflater.from(getContext()).inflate(AbstractC20718h.f61065n, (ViewGroup) this, false));
        }
        m18702B();
    }

    /* renamed from: x */
    public final void m18707x(int i11, int i12) {
        if (this.f15798h == 0) {
            return;
        }
        int left = this.f15791a.getChildAt(i11).getLeft() + i12;
        if (i11 > 0 || i12 > 0) {
            int i13 = left - this.f15787F;
            C1610e indicatorCoordinates = getIndicatorCoordinates();
            left = (int) (i13 + ((((Float) indicatorCoordinates.f6276b).floatValue() - ((Float) indicatorCoordinates.f6275a).floatValue()) / 2.0f));
        }
        if (left != this.f15788G) {
            this.f15788G = left;
            scrollTo(left, 0);
        }
    }

    /* renamed from: y */
    public final void m18708y(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(AbstractC20717g.f61041p);
            if (textView != null) {
                textView.setSelected(true);
            }
            if (this.f15784C) {
                AbstractC0272a.m854a(this.f15797g.getAdapter());
                throw null;
            }
        }
    }

    /* renamed from: z */
    public final void m18709z(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(AbstractC20717g.f61041p);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f15784C) {
                AbstractC0272a.m854a(this.f15797g.getAdapter());
                throw null;
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingImageTabStrip$f */
    public class C4458f extends DataSetObserver {

        /* renamed from: a */
        public boolean f15822a;

        public C4458f() {
            this.f15822a = false;
        }

        /* renamed from: a */
        public boolean m18713a() {
            return this.f15822a;
        }

        /* renamed from: b */
        public void m18714b(boolean z11) {
            this.f15822a = z11;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerSlidingImageTabStrip.this.m18706w();
        }

        public /* synthetic */ C4458f(PagerSlidingImageTabStrip pagerSlidingImageTabStrip, ViewOnClickListenerC4453a viewOnClickListenerC4453a) {
            this();
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f15813w = colorStateList;
        m18702B();
    }
}
