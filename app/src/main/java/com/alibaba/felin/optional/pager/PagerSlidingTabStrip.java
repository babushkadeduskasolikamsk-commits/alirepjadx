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
import android.graphics.Typeface;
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
import p549ra.AbstractC20716f;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20718h;
import p549ra.AbstractC20721k;

@Deprecated
/* loaded from: classes4.dex */
public class PagerSlidingTabStrip extends HorizontalScrollView {

    /* renamed from: H */
    public static final int[] f15866H = {R.attr.textColorPrimary, R.attr.padding, R.attr.paddingLeft, R.attr.paddingRight};

    /* renamed from: A */
    public boolean f15867A;

    /* renamed from: B */
    public Typeface f15868B;

    /* renamed from: C */
    public int f15869C;

    /* renamed from: D */
    public int f15870D;

    /* renamed from: E */
    public int f15871E;

    /* renamed from: F */
    public int f15872F;

    /* renamed from: G */
    public ViewTreeObserver.OnGlobalLayoutListener f15873G;

    /* renamed from: a */
    public LinearLayout f15874a;

    /* renamed from: b */
    public LinearLayout.LayoutParams f15875b;

    /* renamed from: c */
    public final C4471f f15876c;

    /* renamed from: d */
    public final C4470e f15877d;

    /* renamed from: e */
    public ViewPager.InterfaceC2847i f15878e;

    /* renamed from: f */
    public ViewPager f15879f;

    /* renamed from: g */
    public int f15880g;

    /* renamed from: h */
    public int f15881h;

    /* renamed from: i */
    public float f15882i;

    /* renamed from: j */
    public Paint f15883j;

    /* renamed from: k */
    public Paint f15884k;

    /* renamed from: l */
    public int f15885l;

    /* renamed from: m */
    public int f15886m;

    /* renamed from: n */
    public int f15887n;

    /* renamed from: o */
    public int f15888o;

    /* renamed from: p */
    public int f15889p;

    /* renamed from: q */
    public int f15890q;

    /* renamed from: r */
    public int f15891r;

    /* renamed from: s */
    public int f15892s;

    /* renamed from: t */
    public int f15893t;

    /* renamed from: u */
    public ColorStateList f15894u;

    /* renamed from: v */
    public int f15895v;

    /* renamed from: w */
    public int f15896w;

    /* renamed from: x */
    public boolean f15897x;

    /* renamed from: y */
    public boolean f15898y;

    /* renamed from: z */
    public boolean f15899z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4465a();

        /* renamed from: a */
        public int f15900a;

        /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingTabStrip$SavedState$a */
        public static class C4465a implements Parcelable.Creator {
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

        public /* synthetic */ SavedState(Parcel parcel, ViewOnClickListenerC4466a viewOnClickListenerC4466a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f15900a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f15900a = parcel.readInt();
        }
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingTabStrip$a */
    public class ViewOnClickListenerC4466a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f15901a;

        public ViewOnClickListenerC4466a(int i11) {
            this.f15901a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            if (PagerSlidingTabStrip.this.f15879f.getCurrentItem() == this.f15901a) {
                PagerSlidingTabStrip.m18759n(PagerSlidingTabStrip.this);
                return;
            }
            PagerSlidingTabStrip.m18756k(PagerSlidingTabStrip.this);
            PagerSlidingTabStrip.this.m18765A(PagerSlidingTabStrip.this.f15874a.getChildAt(PagerSlidingTabStrip.this.f15879f.getCurrentItem()));
            PagerSlidingTabStrip.this.f15879f.setCurrentItem(this.f15901a);
        }
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingTabStrip$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC4467b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC4467b() {
        }

        /* renamed from: a */
        public final void m18777a() {
            PagerSlidingTabStrip.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View childAt = PagerSlidingTabStrip.this.f15874a.getChildAt(0);
            m18777a();
            if (PagerSlidingTabStrip.this.f15899z) {
                int width = childAt.getWidth() / 2;
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip.f15895v = pagerSlidingTabStrip.f15896w = (pagerSlidingTabStrip.getWidth() / 2) - width;
            }
            PagerSlidingTabStrip pagerSlidingTabStrip2 = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip2.setPadding(pagerSlidingTabStrip2.f15895v, PagerSlidingTabStrip.this.getPaddingTop(), PagerSlidingTabStrip.this.f15896w, PagerSlidingTabStrip.this.getPaddingBottom());
            if (PagerSlidingTabStrip.this.f15870D == 0) {
                PagerSlidingTabStrip pagerSlidingTabStrip3 = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip3.f15870D = (pagerSlidingTabStrip3.getWidth() / 2) - PagerSlidingTabStrip.this.f15895v;
            }
            PagerSlidingTabStrip pagerSlidingTabStrip4 = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip4.f15881h = pagerSlidingTabStrip4.f15879f.getCurrentItem();
            PagerSlidingTabStrip.this.f15882i = 0.0f;
            PagerSlidingTabStrip pagerSlidingTabStrip5 = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip5.m18772x(pagerSlidingTabStrip5.f15881h, 0);
            PagerSlidingTabStrip pagerSlidingTabStrip6 = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip6.m18766B(pagerSlidingTabStrip6.f15881h);
        }
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingTabStrip$c */
    public interface InterfaceC4468c {
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingTabStrip$d */
    public interface InterfaceC4469d {
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingTabStrip$e */
    public class C4470e implements ViewPager.InterfaceC2847i {
        public C4470e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: a */
        public void mo13475a(int i11, float f11, int i12) {
            PagerSlidingTabStrip.this.f15881h = i11;
            PagerSlidingTabStrip.this.f15882i = f11;
            PagerSlidingTabStrip.this.m18772x(i11, PagerSlidingTabStrip.this.f15880g > 0 ? (int) (PagerSlidingTabStrip.this.f15874a.getChildAt(i11).getWidth() * f11) : 0);
            PagerSlidingTabStrip.this.invalidate();
            ViewPager.InterfaceC2847i interfaceC2847i = PagerSlidingTabStrip.this.f15878e;
            if (interfaceC2847i != null) {
                interfaceC2847i.mo13475a(i11, f11, i12);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: b */
        public void mo13476b(int i11) {
            if (i11 == 0) {
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip.m18772x(pagerSlidingTabStrip.f15879f.getCurrentItem(), 0);
            }
            PagerSlidingTabStrip.this.m18773y(PagerSlidingTabStrip.this.f15874a.getChildAt(PagerSlidingTabStrip.this.f15879f.getCurrentItem()));
            if (PagerSlidingTabStrip.this.f15879f.getCurrentItem() - 1 >= 0) {
                PagerSlidingTabStrip.this.m18765A(PagerSlidingTabStrip.this.f15874a.getChildAt(PagerSlidingTabStrip.this.f15879f.getCurrentItem() - 1));
            }
            if (PagerSlidingTabStrip.this.f15879f.getCurrentItem() + 1 <= PagerSlidingTabStrip.this.f15879f.getAdapter().mo17375f() - 1) {
                PagerSlidingTabStrip.this.m18765A(PagerSlidingTabStrip.this.f15874a.getChildAt(PagerSlidingTabStrip.this.f15879f.getCurrentItem() + 1));
            }
            ViewPager.InterfaceC2847i interfaceC2847i = PagerSlidingTabStrip.this.f15878e;
            if (interfaceC2847i != null) {
                interfaceC2847i.mo13476b(i11);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: c */
        public void mo13477c(int i11) {
            PagerSlidingTabStrip.this.m18766B(i11);
            ViewPager.InterfaceC2847i interfaceC2847i = PagerSlidingTabStrip.this.f15878e;
            if (interfaceC2847i != null) {
                interfaceC2847i.mo13477c(i11);
            }
        }

        public /* synthetic */ C4470e(PagerSlidingTabStrip pagerSlidingTabStrip, ViewOnClickListenerC4466a viewOnClickListenerC4466a) {
            this();
        }
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15876c = new C4471f(this, 0 == true ? 1 : 0);
        this.f15877d = new C4470e(this, 0 == true ? 1 : 0);
        this.f15881h = 0;
        this.f15882i = 0.0f;
        this.f15886m = 2;
        this.f15887n = 0;
        this.f15889p = 0;
        this.f15890q = 0;
        this.f15892s = 12;
        this.f15893t = 14;
        this.f15894u = null;
        this.f15895v = 0;
        this.f15896w = 0;
        this.f15897x = false;
        this.f15899z = false;
        this.f15867A = true;
        this.f15868B = null;
        this.f15869C = 1;
        this.f15871E = 0;
        this.f15873G = new ViewTreeObserverOnGlobalLayoutListenerC4467b();
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15874a = linearLayout;
        linearLayout.setOrientation(0);
        addView(this.f15874a);
        Paint paint = new Paint();
        this.f15883j = paint;
        paint.setAntiAlias(true);
        this.f15883j.setStyle(Paint.Style.FILL);
        this.f15872F = AbstractC20716f.f61023b;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f15870D = (int) TypedValue.applyDimension(1, this.f15870D, displayMetrics);
        this.f15886m = (int) TypedValue.applyDimension(1, this.f15886m, displayMetrics);
        this.f15887n = (int) TypedValue.applyDimension(1, this.f15887n, displayMetrics);
        this.f15890q = (int) TypedValue.applyDimension(1, this.f15890q, displayMetrics);
        this.f15892s = (int) TypedValue.applyDimension(1, this.f15892s, displayMetrics);
        this.f15889p = (int) TypedValue.applyDimension(1, this.f15889p, displayMetrics);
        this.f15893t = (int) TypedValue.applyDimension(2, this.f15893t, displayMetrics);
        Paint paint2 = new Paint();
        this.f15884k = paint2;
        paint2.setAntiAlias(true);
        this.f15884k.setStrokeWidth(this.f15889p);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f15866H);
        int color = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.black));
        this.f15888o = color;
        this.f15891r = color;
        this.f15885l = color;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f15895v = dimensionPixelSize > 0 ? dimensionPixelSize : typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f15896w = dimensionPixelSize <= 0 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        this.f15869C = 0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC20721k.f61179Z1);
        this.f15885l = typedArrayObtainStyledAttributes2.getColor(AbstractC20721k.f61199d2, this.f15885l);
        this.f15886m = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61204e2, this.f15886m);
        this.f15888o = typedArrayObtainStyledAttributes2.getColor(AbstractC20721k.f61260q2, this.f15888o);
        this.f15887n = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61264r2, this.f15887n);
        this.f15891r = typedArrayObtainStyledAttributes2.getColor(AbstractC20721k.f61184a2, this.f15891r);
        this.f15889p = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61194c2, this.f15889p);
        this.f15890q = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61189b2, this.f15890q);
        this.f15897x = typedArrayObtainStyledAttributes2.getBoolean(AbstractC20721k.f61219h2, this.f15897x);
        this.f15870D = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61214g2, this.f15870D);
        this.f15899z = typedArrayObtainStyledAttributes2.getBoolean(AbstractC20721k.f61209f2, this.f15899z);
        this.f15892s = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61229j2, this.f15892s);
        this.f15872F = typedArrayObtainStyledAttributes2.getResourceId(AbstractC20721k.f61224i2, this.f15872F);
        this.f15893t = typedArrayObtainStyledAttributes2.getDimensionPixelSize(AbstractC20721k.f61252o2, this.f15893t);
        this.f15894u = typedArrayObtainStyledAttributes2.hasValue(AbstractC20721k.f61244m2) ? typedArrayObtainStyledAttributes2.getColorStateList(AbstractC20721k.f61244m2) : null;
        this.f15869C = typedArrayObtainStyledAttributes2.getInt(AbstractC20721k.f61256p2, this.f15869C);
        this.f15867A = typedArrayObtainStyledAttributes2.getBoolean(AbstractC20721k.f61234k2, this.f15867A);
        int i12 = typedArrayObtainStyledAttributes2.getInt(AbstractC20721k.f61239l2, 150);
        String string = typedArrayObtainStyledAttributes2.getString(AbstractC20721k.f61248n2);
        typedArrayObtainStyledAttributes2.recycle();
        if (this.f15894u == null) {
            this.f15894u = m18770v(color, color, Color.argb(i12, Color.red(color), Color.green(color), Color.blue(color)));
        }
        this.f15868B = Typeface.create(string == null ? "sans-serif-medium" : string, this.f15869C);
        m18774z();
        this.f15875b = this.f15897x ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
    }

    private C1610e getIndicatorCoordinates() {
        int i11;
        View childAt = this.f15874a.getChildAt(this.f15881h);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f15882i > 0.0f && (i11 = this.f15881h) < this.f15880g - 1) {
            View childAt2 = this.f15874a.getChildAt(i11 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f11 = this.f15882i;
            left = (left2 * f11) + ((1.0f - f11) * left);
            right = (right2 * f11) + ((1.0f - f11) * right);
        }
        return new C1610e(Float.valueOf(left), Float.valueOf(right));
    }

    /* renamed from: k */
    public static /* synthetic */ InterfaceC4469d m18756k(PagerSlidingTabStrip pagerSlidingTabStrip) {
        pagerSlidingTabStrip.getClass();
        return null;
    }

    /* renamed from: n */
    public static /* synthetic */ InterfaceC4468c m18759n(PagerSlidingTabStrip pagerSlidingTabStrip) {
        pagerSlidingTabStrip.getClass();
        return null;
    }

    /* renamed from: A */
    public final void m18765A(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(AbstractC20717g.f61041p);
            if (textView != null) {
                textView.setSelected(false);
            }
            if (this.f15898y) {
                AbstractC0272a.m854a(this.f15879f.getAdapter());
                throw null;
            }
        }
    }

    /* renamed from: B */
    public final void m18766B(int i11) {
        for (int i12 = 0; i12 < this.f15880g; i12++) {
            View childAt = this.f15874a.getChildAt(i12);
            if (i12 == i11) {
                m18773y(childAt);
            } else {
                m18765A(childAt);
            }
        }
    }

    /* renamed from: C */
    public final void m18767C() {
        for (int i11 = 0; i11 < this.f15880g; i11++) {
            View childAt = this.f15874a.getChildAt(i11);
            childAt.setBackgroundResource(this.f15872F);
            childAt.setPadding(this.f15892s, childAt.getPaddingTop(), this.f15892s, childAt.getPaddingBottom());
            TextView textView = (TextView) childAt.findViewById(AbstractC20717g.f61041p);
            if (textView != null) {
                textView.setTextColor(this.f15894u);
                textView.setTypeface(this.f15868B, this.f15869C);
                textView.setTextSize(0, this.f15893t);
                if (this.f15867A) {
                    textView.setAllCaps(true);
                }
            }
        }
    }

    public int getCurrentSelectedPosition() {
        return this.f15881h;
    }

    public int getDividerColor() {
        return this.f15891r;
    }

    public int getDividerPadding() {
        return this.f15890q;
    }

    public int getDividerWidth() {
        return this.f15889p;
    }

    public int getIndicatorColor() {
        return this.f15885l;
    }

    public int getIndicatorHeight() {
        return this.f15886m;
    }

    public int getScrollOffset() {
        return this.f15870D;
    }

    public boolean getShouldExpand() {
        return this.f15897x;
    }

    public int getTabBackground() {
        return this.f15872F;
    }

    public int getTabPaddingLeftRight() {
        return this.f15892s;
    }

    public ColorStateList getTextColor() {
        return this.f15894u;
    }

    public int getTextSize() {
        return this.f15893t;
    }

    public int getUnderlineColor() {
        return this.f15888o;
    }

    public int getUnderlineHeight() {
        return this.f15887n;
    }

    public int getmTabCount() {
        LinearLayout linearLayout = this.f15874a;
        if (linearLayout != null) {
            return linearLayout.getChildCount();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f15879f == null || this.f15876c.m18778a()) {
            return;
        }
        this.f15879f.getAdapter().m57585n(this.f15876c);
        this.f15876c.m18779b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f15879f == null || !this.f15876c.m18778a()) {
            return;
        }
        this.f15879f.getAdapter().m57591v(this.f15876c);
        this.f15876c.m18779b(false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.f15880g == 0) {
            return;
        }
        int height = getHeight();
        int i11 = this.f15889p;
        if (i11 > 0) {
            this.f15884k.setStrokeWidth(i11);
            this.f15884k.setColor(this.f15891r);
            for (int i12 = 0; i12 < this.f15880g - 1; i12++) {
                View childAt = this.f15874a.getChildAt(i12);
                canvas.drawLine(childAt.getRight(), this.f15890q, childAt.getRight(), height - this.f15890q, this.f15884k);
            }
        }
        if (this.f15887n > 0) {
            this.f15883j.setColor(this.f15888o);
            canvas.drawRect(this.f15895v, height - this.f15887n, this.f15874a.getWidth() + this.f15896w, height, this.f15883j);
        }
        if (this.f15886m > 0) {
            this.f15883j.setColor(this.f15885l);
            C1610e indicatorCoordinates = getIndicatorCoordinates();
            canvas.drawRect(((Float) indicatorCoordinates.f6275a).floatValue() + this.f15895v, height - this.f15886m, ((Float) indicatorCoordinates.f6276b).floatValue() + this.f15895v, height, this.f15883j);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        boolean z12 = this.f15899z;
        if ((z12 || this.f15895v > 0 || this.f15896w > 0) && z12) {
            this.f15874a.setMinimumWidth(getWidth());
            setClipToPadding(false);
        }
        if (this.f15874a.getChildCount() > 0) {
            this.f15874a.getChildAt(0).getViewTreeObserver().addOnGlobalLayoutListener(this.f15873G);
        }
        super.onLayout(z11, i11, i12, i13, i14);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i11 = savedState.f15900a;
        this.f15881h = i11;
        if (i11 != 0 && this.f15874a.getChildCount() > 0) {
            m18765A(this.f15874a.getChildAt(0));
            m18773y(this.f15874a.getChildAt(this.f15881h));
        }
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15900a = this.f15881h;
        return savedState;
    }

    public void setAllCaps(boolean z11) {
        this.f15867A = z11;
    }

    public void setCurrentItem(int i11) {
        m18772x(i11, 0);
    }

    public void setDividerColor(int i11) {
        this.f15891r = i11;
        invalidate();
    }

    public void setDividerColorResource(int i11) {
        this.f15891r = getResources().getColor(i11);
        invalidate();
    }

    public void setDividerPadding(int i11) {
        this.f15890q = i11;
        invalidate();
    }

    public void setDividerWidth(int i11) {
        this.f15889p = i11;
        invalidate();
    }

    public void setIndicatorColor(int i11) {
        this.f15885l = i11;
        invalidate();
    }

    public void setIndicatorColorResource(int i11) {
        this.f15885l = getResources().getColor(i11);
        invalidate();
    }

    public void setIndicatorHeight(int i11) {
        this.f15886m = i11;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.InterfaceC2847i interfaceC2847i) {
        this.f15878e = interfaceC2847i;
    }

    public void setOnTabReselectedListener(InterfaceC4468c interfaceC4468c) {
    }

    public void setScrollOffset(int i11) {
        this.f15870D = i11;
        invalidate();
    }

    public void setShouldExpand(boolean z11) {
        this.f15897x = z11;
        if (this.f15879f != null) {
            requestLayout();
        }
    }

    public void setTabBackground(int i11) {
        this.f15872F = i11;
    }

    public void setTabPaddingLeftRight(int i11) {
        this.f15892s = i11;
        m18767C();
    }

    public void setTabViewClickListener(InterfaceC4469d interfaceC4469d) {
    }

    public void setTextColor(int i11) {
        setTextColor(m18769u(i11));
    }

    public void setTextColorResource(int i11) {
        setTextColor(getResources().getColor(i11));
    }

    public void setTextColorStateListResource(int i11) {
        setTextColor(getResources().getColorStateList(i11));
    }

    public void setTextSize(int i11) {
        this.f15893t = i11;
        m18767C();
    }

    public void setUnderlineColor(int i11) {
        this.f15888o = i11;
        invalidate();
    }

    public void setUnderlineColorResource(int i11) {
        this.f15888o = getResources().getColor(i11);
        invalidate();
    }

    public void setUnderlineHeight(int i11) {
        this.f15887n = i11;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f15879f = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        viewPager.getAdapter();
        this.f15898y = false;
        viewPager.setOnPageChangeListener(this.f15877d);
        viewPager.getAdapter().m57585n(this.f15876c);
        this.f15876c.m18779b(true);
        m18771w();
    }

    /* renamed from: t */
    public final void m18768t(int i11, CharSequence charSequence, View view) {
        TextView textView = (TextView) view.findViewById(AbstractC20717g.f61041p);
        if (textView != null && charSequence != null) {
            textView.setText(charSequence);
        }
        view.setFocusable(true);
        view.setOnClickListener(new ViewOnClickListenerC4466a(i11));
        this.f15874a.addView(view, i11, this.f15875b);
    }

    /* renamed from: u */
    public final ColorStateList m18769u(int i11) {
        return new ColorStateList(new int[][]{new int[0]}, new int[]{i11});
    }

    /* renamed from: v */
    public final ColorStateList m18770v(int i11, int i12, int i13) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{i11, i12, i13});
    }

    /* renamed from: w */
    public void m18771w() {
        this.f15874a.removeAllViews();
        this.f15880g = this.f15879f.getAdapter().mo17375f();
        for (int i11 = 0; i11 < this.f15880g; i11++) {
            if (this.f15898y) {
                AbstractC0272a.m854a(this.f15879f.getAdapter());
                throw null;
            }
            m18768t(i11, this.f15879f.getAdapter().m57582i(i11), LayoutInflater.from(getContext()).inflate(AbstractC20718h.f61065n, (ViewGroup) this, false));
        }
        m18767C();
    }

    /* renamed from: x */
    public final void m18772x(int i11, int i12) {
        if (this.f15880g == 0) {
            return;
        }
        int left = this.f15874a.getChildAt(i11).getLeft() + i12;
        if (i11 > 0 || i12 > 0) {
            int i13 = left - this.f15870D;
            C1610e indicatorCoordinates = getIndicatorCoordinates();
            left = (int) (i13 + ((((Float) indicatorCoordinates.f6276b).floatValue() - ((Float) indicatorCoordinates.f6275a).floatValue()) / 2.0f));
        }
        if (left != this.f15871E) {
            this.f15871E = left;
            scrollTo(left, 0);
        }
    }

    /* renamed from: y */
    public final void m18773y(View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(AbstractC20717g.f61041p);
            if (textView != null) {
                textView.setSelected(true);
            }
            if (this.f15898y) {
                AbstractC0272a.m854a(this.f15879f.getAdapter());
                throw null;
            }
        }
    }

    /* renamed from: z */
    public final void m18774z() {
        int i11 = this.f15886m;
        int i12 = this.f15887n;
        if (i11 < i12) {
            i11 = i12;
        }
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), i11);
    }

    /* renamed from: com.alibaba.felin.optional.pager.PagerSlidingTabStrip$f */
    public class C4471f extends DataSetObserver {

        /* renamed from: a */
        public boolean f15905a;

        public C4471f() {
            this.f15905a = false;
        }

        /* renamed from: a */
        public boolean m18778a() {
            return this.f15905a;
        }

        /* renamed from: b */
        public void m18779b(boolean z11) {
            this.f15905a = z11;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerSlidingTabStrip.this.m18771w();
        }

        public /* synthetic */ C4471f(PagerSlidingTabStrip pagerSlidingTabStrip, ViewOnClickListenerC4466a viewOnClickListenerC4466a) {
            this();
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f15894u = colorStateList;
        m18767C();
    }
}
