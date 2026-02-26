package com.google.android.material.tabs;

import a20.AbstractC0078i;
import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.C1612g;
import androidx.core.util.C1613h;
import androidx.core.util.InterfaceC1611f;
import androidx.core.view.C1711y;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.badge.AbstractC10792a;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import d20.AbstractC13952c;
import e20.AbstractC14121b;
import g20.AbstractC14700i;
import j20.C17386a;
import j20.C17387b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17641i;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import l10.AbstractC18834a;
import p007a3.C0105y;
import p354k4.AbstractC17674a;
import p378l0.AbstractC18824j;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;
import v10.AbstractC22329c;

@ViewPager.DecorView
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: p0 */
    public static final int f34345p0 = AbstractC17644l.f51239p;

    /* renamed from: q0 */
    public static final InterfaceC1611f f34346q0 = new C1613h(16);

    /* renamed from: A */
    public int f34347A;

    /* renamed from: B */
    public int f34348B;

    /* renamed from: C */
    public int f34349C;

    /* renamed from: D */
    public int f34350D;

    /* renamed from: E */
    public boolean f34351E;

    /* renamed from: F */
    public boolean f34352F;

    /* renamed from: G */
    public int f34353G;

    /* renamed from: H */
    public int f34354H;

    /* renamed from: I */
    public boolean f34355I;

    /* renamed from: J */
    public C11065a f34356J;

    /* renamed from: K */
    public final TimeInterpolator f34357K;

    /* renamed from: L */
    public InterfaceC11057c f34358L;

    /* renamed from: M */
    public final ArrayList f34359M;

    /* renamed from: N */
    public InterfaceC11057c f34360N;

    /* renamed from: O */
    public ValueAnimator f34361O;

    /* renamed from: P */
    public ViewPager f34362P;

    /* renamed from: Q */
    public AbstractC17674a f34363Q;

    /* renamed from: R */
    public DataSetObserver f34364R;

    /* renamed from: S */
    public C11062h f34365S;

    /* renamed from: V */
    public C11056b f34366V;

    /* renamed from: W */
    public boolean f34367W;

    /* renamed from: a */
    public int f34368a;

    /* renamed from: b */
    public final ArrayList f34369b;

    /* renamed from: c */
    public C11061g f34370c;

    /* renamed from: c0 */
    public int f34371c0;

    /* renamed from: d */
    public final C11060f f34372d;

    /* renamed from: e */
    public int f34373e;

    /* renamed from: f */
    public int f34374f;

    /* renamed from: g */
    public int f34375g;

    /* renamed from: h */
    public int f34376h;

    /* renamed from: i */
    public final int f34377i;

    /* renamed from: j */
    public final int f34378j;

    /* renamed from: k */
    public int f34379k;

    /* renamed from: k0 */
    public final InterfaceC1611f f34380k0;

    /* renamed from: l */
    public ColorStateList f34381l;

    /* renamed from: m */
    public ColorStateList f34382m;

    /* renamed from: n */
    public ColorStateList f34383n;

    /* renamed from: o */
    public Drawable f34384o;

    /* renamed from: p */
    public int f34385p;

    /* renamed from: q */
    public PorterDuff.Mode f34386q;

    /* renamed from: r */
    public float f34387r;

    /* renamed from: s */
    public float f34388s;

    /* renamed from: t */
    public float f34389t;

    /* renamed from: u */
    public final int f34390u;

    /* renamed from: v */
    public int f34391v;

    /* renamed from: w */
    public final int f34392w;

    /* renamed from: x */
    public final int f34393x;

    /* renamed from: y */
    public final int f34394y;

    /* renamed from: z */
    public int f34395z;

    /* loaded from: classes5.dex */
    public @interface LabelVisibility {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes5.dex */
    public @interface Mode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes5.dex */
    public @interface TabGravity {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes5.dex */
    public @interface TabIndicatorAnimationMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes5.dex */
    public @interface TabIndicatorGravity {
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$a */
    /* loaded from: classes5.dex */
    public class C11055a implements ValueAnimator.AnimatorUpdateListener {
        public C11055a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$b */
    /* loaded from: classes5.dex */
    public class C11056b implements ViewPager.InterfaceC2846h {

        /* renamed from: a */
        public boolean f34397a;

        public C11056b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2846h
        /* renamed from: a */
        public void mo13474a(ViewPager viewPager, AbstractC17674a abstractC17674a, AbstractC17674a abstractC17674a2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f34362P == viewPager) {
                tabLayout.m39890L(abstractC17674a2, this.f34397a);
            }
        }

        /* renamed from: b */
        public void m39920b(boolean z11) {
            this.f34397a = z11;
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$c */
    public interface InterfaceC11057c {
        /* renamed from: a */
        void mo39921a(C11061g c11061g);

        /* renamed from: b */
        void mo39922b(C11061g c11061g);

        /* renamed from: c */
        void mo39923c(C11061g c11061g);
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$d */
    public interface InterfaceC11058d extends InterfaceC11057c {
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$e */
    /* loaded from: classes5.dex */
    public class C11059e extends DataSetObserver {
        public C11059e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m39882D();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m39882D();
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$f */
    public class C11060f extends LinearLayout {

        /* renamed from: a */
        public ValueAnimator f34400a;

        /* renamed from: b */
        public int f34401b;

        /* renamed from: com.google.android.material.tabs.TabLayout$f$a */
        /* loaded from: classes5.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            public final /* synthetic */ View f34403a;

            /* renamed from: b */
            public final /* synthetic */ View f34404b;

            public a(View view, View view2) {
                this.f34403a = view;
                this.f34404b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C11060f.this.m39933j(this.f34403a, this.f34404b, valueAnimator.getAnimatedFraction());
            }
        }

        public C11060f(Context context) {
            super(context);
            this.f34401b = -1;
            setWillNotDraw(false);
        }

        /* renamed from: c */
        public void m39926c(int i11, int i12) {
            ValueAnimator valueAnimator = this.f34400a;
            if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f34368a != i11) {
                this.f34400a.cancel();
            }
            m39934k(true, i11, i12);
        }

        /* renamed from: d */
        public boolean m39927d() {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                if (getChildAt(i11).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int height;
            int iHeight = TabLayout.this.f34384o.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.f34384o.getIntrinsicHeight();
            }
            int i11 = TabLayout.this.f34349C;
            if (i11 == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i11 != 1) {
                height = 0;
                if (i11 != 2) {
                    iHeight = i11 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (TabLayout.this.f34384o.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f34384o.getBounds();
                TabLayout.this.f34384o.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout.this.f34384o.draw(canvas);
            }
            super.draw(canvas);
        }

        /* renamed from: e */
        public final void m39928e() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f34368a == -1) {
                tabLayout.f34368a = tabLayout.getSelectedTabPosition();
            }
            m39929f(TabLayout.this.f34368a);
        }

        /* renamed from: f */
        public final void m39929f(int i11) {
            if (TabLayout.this.f34371c0 == 0 || (TabLayout.this.getTabSelectedIndicator().getBounds().left == -1 && TabLayout.this.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i11);
                C11065a c11065a = TabLayout.this.f34356J;
                TabLayout tabLayout = TabLayout.this;
                c11065a.m39976c(tabLayout, childAt, tabLayout.f34384o);
                TabLayout.this.f34368a = i11;
            }
        }

        /* renamed from: g */
        public final void m39930g() {
            m39929f(TabLayout.this.getSelectedTabPosition());
        }

        /* renamed from: h */
        public void m39931h(int i11, float f11) {
            TabLayout.this.f34368a = Math.round(i11 + f11);
            ValueAnimator valueAnimator = this.f34400a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f34400a.cancel();
            }
            m39933j(getChildAt(i11), getChildAt(i11 + 1), f11);
        }

        /* renamed from: i */
        public void m39932i(int i11) {
            Rect bounds = TabLayout.this.f34384o.getBounds();
            TabLayout.this.f34384o.setBounds(bounds.left, 0, bounds.right, i11);
            requestLayout();
        }

        /* renamed from: j */
        public final void m39933j(View view, View view2, float f11) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = TabLayout.this.f34384o;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f34384o.getBounds().bottom);
            } else {
                C11065a c11065a = TabLayout.this.f34356J;
                TabLayout tabLayout = TabLayout.this;
                c11065a.mo39977d(tabLayout, view, view2, f11, tabLayout.f34384o);
            }
            ViewCompat.m7284p0(this);
        }

        /* renamed from: k */
        public final void m39934k(boolean z11, int i11, int i12) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f34368a == i11) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i11);
            if (childAt2 == null) {
                m39930g();
                return;
            }
            TabLayout.this.f34368a = i11;
            a aVar = new a(childAt, childAt2);
            if (!z11) {
                this.f34400a.removeAllUpdateListeners();
                this.f34400a.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f34400a = valueAnimator;
            valueAnimator.setInterpolator(TabLayout.this.f34357K);
            valueAnimator.setDuration(i12);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.start();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
            super.onLayout(z11, i11, i12, i13, i14);
            ValueAnimator valueAnimator = this.f34400a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m39928e();
            } else {
                m39934k(false, TabLayout.this.getSelectedTabPosition(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i11, int i12) {
            super.onMeasure(i11, i12);
            if (View.MeasureSpec.getMode(i11) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z11 = true;
            if (tabLayout.f34347A == 1 || tabLayout.f34350D == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i13 = 0; i13 < childCount; i13++) {
                    View childAt = getChildAt(i13);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) AbstractC10946e0.m39120g(getContext(), 16)) * 2)) {
                    boolean z12 = false;
                    for (int i14 = 0; i14 < childCount; i14++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i14).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z12 = true;
                        }
                    }
                    z11 = z12;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.f34347A = 0;
                    tabLayout2.m39899U(false);
                }
                if (z11) {
                    super.onMeasure(i11, i12);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i11) {
            super.onRtlPropertiesChanged(i11);
            if (Build.VERSION.SDK_INT >= 23 || this.f34401b == i11) {
                return;
            }
            requestLayout();
            this.f34401b = i11;
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$g */
    public static class C11061g {

        /* renamed from: a */
        public Object f34406a;

        /* renamed from: b */
        public Drawable f34407b;

        /* renamed from: c */
        public CharSequence f34408c;

        /* renamed from: d */
        public CharSequence f34409d;

        /* renamed from: f */
        public View f34411f;

        /* renamed from: h */
        public TabLayout f34413h;

        /* renamed from: i */
        public C11063i f34414i;

        /* renamed from: e */
        public int f34410e = -1;

        /* renamed from: g */
        public int f34412g = 1;

        /* renamed from: j */
        public int f34415j = -1;

        /* renamed from: e */
        public View m39939e() {
            return this.f34411f;
        }

        /* renamed from: f */
        public Drawable m39940f() {
            return this.f34407b;
        }

        /* renamed from: g */
        public int m39941g() {
            return this.f34410e;
        }

        /* renamed from: h */
        public int m39942h() {
            return this.f34412g;
        }

        /* renamed from: i */
        public CharSequence m39943i() {
            return this.f34408c;
        }

        /* renamed from: j */
        public boolean m39944j() {
            TabLayout tabLayout = this.f34413h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.f34410e;
        }

        /* renamed from: k */
        public void m39945k() {
            this.f34413h = null;
            this.f34414i = null;
            this.f34406a = null;
            this.f34407b = null;
            this.f34415j = -1;
            this.f34408c = null;
            this.f34409d = null;
            this.f34410e = -1;
            this.f34411f = null;
        }

        /* renamed from: l */
        public void m39946l() {
            TabLayout tabLayout = this.f34413h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.m39888J(this);
        }

        /* renamed from: m */
        public C11061g m39947m(View view) {
            this.f34411f = view;
            m39950p();
            return this;
        }

        /* renamed from: n */
        public void m39948n(int i11) {
            this.f34410e = i11;
        }

        /* renamed from: o */
        public C11061g m39949o(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f34409d) && !TextUtils.isEmpty(charSequence)) {
                this.f34414i.setContentDescription(charSequence);
            }
            this.f34408c = charSequence;
            m39950p();
            return this;
        }

        /* renamed from: p */
        public void m39950p() {
            C11063i c11063i = this.f34414i;
            if (c11063i != null) {
                c11063i.m39969r();
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$h */
    /* loaded from: classes5.dex */
    public static class C11062h implements ViewPager.InterfaceC2847i {

        /* renamed from: a */
        public final WeakReference f34416a;

        /* renamed from: b */
        public int f34417b;

        /* renamed from: c */
        public int f34418c;

        public C11062h(TabLayout tabLayout) {
            this.f34416a = new WeakReference(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: a */
        public void mo13475a(int i11, float f11, int i12) {
            TabLayout tabLayout = (TabLayout) this.f34416a.get();
            if (tabLayout != null) {
                int i13 = this.f34418c;
                boolean z11 = true;
                if (i13 == 2 && this.f34417b != 1) {
                    z11 = false;
                }
                boolean z12 = true;
                if (i13 == 2 && this.f34417b == 0) {
                    z12 = false;
                }
                tabLayout.m39893O(i11, f11, z11, z12, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: b */
        public void mo13476b(int i11) {
            this.f34417b = this.f34418c;
            this.f34418c = i11;
            TabLayout tabLayout = (TabLayout) this.f34416a.get();
            if (tabLayout != null) {
                tabLayout.m39900V(this.f34418c);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: c */
        public void mo13477c(int i11) {
            TabLayout tabLayout = (TabLayout) this.f34416a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i11 || i11 >= tabLayout.getTabCount()) {
                return;
            }
            int i12 = this.f34418c;
            tabLayout.m39889K(tabLayout.m39919z(i11), i12 == 0 || (i12 == 2 && this.f34417b == 0));
        }

        /* renamed from: d */
        public void m39951d() {
            this.f34418c = 0;
            this.f34417b = 0;
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$i */
    public final class C11063i extends LinearLayout {

        /* renamed from: a */
        public C11061g f34419a;

        /* renamed from: b */
        public TextView f34420b;

        /* renamed from: c */
        public ImageView f34421c;

        /* renamed from: d */
        public View f34422d;

        /* renamed from: e */
        public BadgeDrawable f34423e;

        /* renamed from: f */
        public View f34424f;

        /* renamed from: g */
        public TextView f34425g;

        /* renamed from: h */
        public ImageView f34426h;

        /* renamed from: i */
        public Drawable f34427i;

        /* renamed from: j */
        public int f34428j;

        /* renamed from: com.google.android.material.tabs.TabLayout$i$a */
        public class a implements View.OnLayoutChangeListener {

            /* renamed from: a */
            public final /* synthetic */ View f34430a;

            public a(View view) {
                this.f34430a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                if (this.f34430a.getVisibility() == 0) {
                    C11063i.this.m39968q(this.f34430a);
                }
            }
        }

        public C11063i(Context context) {
            super(context);
            this.f34428j = 2;
            m39970s(context);
            ViewCompat.m7234T0(this, TabLayout.this.f34373e, TabLayout.this.f34374f, TabLayout.this.f34375g, TabLayout.this.f34376h);
            setGravity(17);
            setOrientation(!TabLayout.this.f34351E ? 1 : 0);
            setClickable(true);
            ViewCompat.m7236U0(this, C1711y.m7731b(getContext(), 1002));
        }

        @Nullable
        private BadgeDrawable getBadge() {
            return this.f34423e;
        }

        @NonNull
        private BadgeDrawable getOrCreateBadge() {
            if (this.f34423e == null) {
                this.f34423e = BadgeDrawable.m37862d(getContext());
            }
            m39967p();
            BadgeDrawable badgeDrawable = this.f34423e;
            if (badgeDrawable != null) {
                return badgeDrawable;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* renamed from: d */
        public final void m39955d(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new a(view));
        }

        @Override // android.view.ViewGroup, android.view.View
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f34427i;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f34427i.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        /* renamed from: e */
        public final float m39956e(Layout layout, int i11, float f11) {
            return layout.getLineWidth(i11) * (f11 / layout.getPaint().getTextSize());
        }

        /* renamed from: f */
        public final void m39957f(boolean z11) {
            setClipChildren(z11);
            setClipToPadding(z11);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z11);
                viewGroup.setClipToPadding(z11);
            }
        }

        /* renamed from: g */
        public final FrameLayout m39958g() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        public int getContentHeight() {
            View[] viewArr = {this.f34420b, this.f34421c, this.f34424f};
            int iMax = 0;
            int iMin = 0;
            boolean z11 = false;
            for (int i11 = 0; i11 < 3; i11++) {
                View view = viewArr[i11];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z11 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z11 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z11 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f34420b, this.f34421c, this.f34424f};
            int iMax = 0;
            int iMin = 0;
            boolean z11 = false;
            for (int i11 = 0; i11 < 3; i11++) {
                View view = viewArr[i11];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z11 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z11 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z11 = true;
                }
            }
            return iMax - iMin;
        }

        @Nullable
        public C11061g getTab() {
            return this.f34419a;
        }

        /* renamed from: h */
        public final void m39959h(Canvas canvas) {
            Drawable drawable = this.f34427i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f34427i.draw(canvas);
            }
        }

        /* renamed from: i */
        public final FrameLayout m39960i(View view) {
            if ((view == this.f34421c || view == this.f34420b) && AbstractC10792a.f32775a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* renamed from: j */
        public final boolean m39961j() {
            return this.f34423e != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: k */
        public final void m39962k() {
            FrameLayout frameLayoutM39958g;
            if (AbstractC10792a.f32775a) {
                frameLayoutM39958g = m39958g();
                addView(frameLayoutM39958g, 0);
            } else {
                frameLayoutM39958g = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(AbstractC17641i.f51131e, (ViewGroup) frameLayoutM39958g, false);
            this.f34421c = imageView;
            frameLayoutM39958g.addView(imageView, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: l */
        public final void m39963l() {
            FrameLayout frameLayoutM39958g;
            if (AbstractC10792a.f32775a) {
                frameLayoutM39958g = m39958g();
                addView(frameLayoutM39958g);
            } else {
                frameLayoutM39958g = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(AbstractC17641i.f51132f, (ViewGroup) frameLayoutM39958g, false);
            this.f34420b = textView;
            frameLayoutM39958g.addView(textView);
        }

        /* renamed from: m */
        public void m39964m() {
            setTab(null);
            setSelected(false);
        }

        /* renamed from: n */
        public final void m39965n(View view) {
            if (m39961j() && view != null) {
                m39957f(false);
                AbstractC10792a.m38017a(this.f34423e, view, m39960i(view));
                this.f34422d = view;
            }
        }

        /* renamed from: o */
        public final void m39966o() {
            if (m39961j()) {
                m39957f(true);
                View view = this.f34422d;
                if (view != null) {
                    AbstractC10792a.m38020d(this.f34423e, view);
                    this.f34422d = null;
                }
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            BadgeDrawable badgeDrawable = this.f34423e;
            if (badgeDrawable != null && badgeDrawable.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + AVFSCacheConstants.COMMA_SEP + ((Object) this.f34423e.getContentDescription()));
            }
            C0105y c0105yM252W0 = C0105y.m252W0(accessibilityNodeInfo);
            c0105yM252W0.m336r0(C0105y.g.m367a(0, 1, this.f34419a.m39941g(), 1, false, isSelected()));
            if (isSelected()) {
                c0105yM252W0.m333p0(false);
                c0105yM252W0.m314f0(C0105y.a.f179i);
            }
            c0105yM252W0.m277J0(getResources().getString(AbstractC17643k.f51189k));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i11, int i12) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i11);
            int mode = View.MeasureSpec.getMode(i11);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i11 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f34391v, Integer.MIN_VALUE);
            }
            super.onMeasure(i11, i12);
            if (this.f34420b != null) {
                float f11 = TabLayout.this.f34387r;
                int i13 = this.f34428j;
                ImageView imageView = this.f34421c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f34420b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f11 = TabLayout.this.f34389t;
                    }
                } else {
                    i13 = 1;
                }
                float textSize = this.f34420b.getTextSize();
                int lineCount = this.f34420b.getLineCount();
                int iM7786d = TextViewCompat.m7786d(this.f34420b);
                if (f11 != textSize || (iM7786d >= 0 && i13 != iM7786d)) {
                    if (TabLayout.this.f34350D != 1 || f11 <= textSize || lineCount != 1 || ((layout = this.f34420b.getLayout()) != null && m39956e(layout, 0, f11) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        this.f34420b.setTextSize(0, f11);
                        this.f34420b.setMaxLines(i13);
                        super.onMeasure(i11, i12);
                    }
                }
            }
        }

        /* renamed from: p */
        public final void m39967p() {
            C11061g c11061g;
            C11061g c11061g2;
            if (m39961j()) {
                if (this.f34424f != null) {
                    m39966o();
                    return;
                }
                if (this.f34421c != null && (c11061g2 = this.f34419a) != null && c11061g2.m39940f() != null) {
                    View view = this.f34422d;
                    ImageView imageView = this.f34421c;
                    if (view == imageView) {
                        m39968q(imageView);
                        return;
                    } else {
                        m39966o();
                        m39965n(this.f34421c);
                        return;
                    }
                }
                if (this.f34420b == null || (c11061g = this.f34419a) == null || c11061g.m39942h() != 1) {
                    m39966o();
                    return;
                }
                View view2 = this.f34422d;
                TextView textView = this.f34420b;
                if (view2 == textView) {
                    m39968q(textView);
                } else {
                    m39966o();
                    m39965n(this.f34420b);
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f34419a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f34419a.m39946l();
            return true;
        }

        /* renamed from: q */
        public final void m39968q(View view) {
            if (m39961j() && view == this.f34422d) {
                AbstractC10792a.m38021e(this.f34423e, view, m39960i(view));
            }
        }

        /* renamed from: r */
        public final void m39969r() {
            m39972u();
            C11061g c11061g = this.f34419a;
            setSelected(c11061g != null && c11061g.m39944j());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.drawable.RippleDrawable] */
        /* renamed from: s */
        public final void m39970s(Context context) {
            int i11 = TabLayout.this.f34390u;
            if (i11 != 0) {
                Drawable drawableM60966b = AbstractC19008a.m60966b(context, i11);
                this.f34427i = drawableM60966b;
                if (drawableM60966b != null && drawableM60966b.isStateful()) {
                    this.f34427i.setState(getDrawableState());
                }
            } else {
                this.f34427i = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            if (TabLayout.this.f34383n != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListM49893a = AbstractC14121b.m49893a(TabLayout.this.f34383n);
                boolean z11 = TabLayout.this.f34355I;
                if (z11) {
                    gradientDrawable = null;
                }
                gradientDrawable = new RippleDrawable(colorStateListM49893a, gradientDrawable, z11 ? null : gradientDrawable2);
            }
            ViewCompat.m7206F0(this, gradientDrawable);
            TabLayout.this.invalidate();
        }

        @Override // android.view.View
        public void setSelected(boolean z11) {
            isSelected();
            super.setSelected(z11);
            TextView textView = this.f34420b;
            if (textView != null) {
                textView.setSelected(z11);
            }
            ImageView imageView = this.f34421c;
            if (imageView != null) {
                imageView.setSelected(z11);
            }
            View view = this.f34424f;
            if (view != null) {
                view.setSelected(z11);
            }
        }

        public void setTab(@Nullable C11061g c11061g) {
            if (c11061g != this.f34419a) {
                this.f34419a = c11061g;
                m39969r();
            }
        }

        /* renamed from: t */
        public final void m39971t() {
            setOrientation(!TabLayout.this.f34351E ? 1 : 0);
            TextView textView = this.f34425g;
            if (textView == null && this.f34426h == null) {
                m39973v(this.f34420b, this.f34421c, true);
            } else {
                m39973v(textView, this.f34426h, false);
            }
        }

        /* renamed from: u */
        public final void m39972u() {
            ViewParent parent;
            C11061g c11061g = this.f34419a;
            View viewM39939e = c11061g != null ? c11061g.m39939e() : null;
            if (viewM39939e != null) {
                ViewParent parent2 = viewM39939e.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(viewM39939e);
                    }
                    View view = this.f34424f;
                    if (view != null && (parent = view.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f34424f);
                    }
                    addView(viewM39939e);
                }
                this.f34424f = viewM39939e;
                TextView textView = this.f34420b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f34421c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f34421c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewM39939e.findViewById(R.id.text1);
                this.f34425g = textView2;
                if (textView2 != null) {
                    this.f34428j = TextViewCompat.m7786d(textView2);
                }
                this.f34426h = (ImageView) viewM39939e.findViewById(R.id.icon);
            } else {
                View view2 = this.f34424f;
                if (view2 != null) {
                    removeView(view2);
                    this.f34424f = null;
                }
                this.f34425g = null;
                this.f34426h = null;
            }
            if (this.f34424f == null) {
                if (this.f34421c == null) {
                    m39962k();
                }
                if (this.f34420b == null) {
                    m39963l();
                    this.f34428j = TextViewCompat.m7786d(this.f34420b);
                }
                TextViewCompat.m7799q(this.f34420b, TabLayout.this.f34377i);
                if (!isSelected() || TabLayout.this.f34379k == -1) {
                    TextViewCompat.m7799q(this.f34420b, TabLayout.this.f34378j);
                } else {
                    TextViewCompat.m7799q(this.f34420b, TabLayout.this.f34379k);
                }
                ColorStateList colorStateList = TabLayout.this.f34381l;
                if (colorStateList != null) {
                    this.f34420b.setTextColor(colorStateList);
                }
                m39973v(this.f34420b, this.f34421c, true);
                m39967p();
                m39955d(this.f34421c);
                m39955d(this.f34420b);
            } else {
                TextView textView3 = this.f34425g;
                if (textView3 != null || this.f34426h != null) {
                    m39973v(textView3, this.f34426h, false);
                }
            }
            if (c11061g == null || TextUtils.isEmpty(c11061g.f34409d)) {
                return;
            }
            setContentDescription(c11061g.f34409d);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
        /* renamed from: v */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m39973v(android.widget.TextView r8, android.widget.ImageView r9, boolean r10) {
            /*
                r7 = this;
                com.google.android.material.tabs.TabLayout$g r0 = r7.f34419a
                r1 = 0
                if (r0 == 0) goto L1a
                android.graphics.drawable.Drawable r0 = r0.m39940f()
                if (r0 == 0) goto L1a
                com.google.android.material.tabs.TabLayout$g r0 = r7.f34419a
                android.graphics.drawable.Drawable r0 = r0.m39940f()
                android.graphics.drawable.Drawable r0 = p613t2.AbstractC21672a.m69447r(r0)
                android.graphics.drawable.Drawable r0 = r0.mutate()
                goto L1b
            L1a:
                r0 = r1
            L1b:
                if (r0 == 0) goto L2d
                com.google.android.material.tabs.TabLayout r2 = com.google.android.material.tabs.TabLayout.this
                android.content.res.ColorStateList r2 = r2.f34382m
                p613t2.AbstractC21672a.m69444o(r0, r2)
                com.google.android.material.tabs.TabLayout r2 = com.google.android.material.tabs.TabLayout.this
                android.graphics.PorterDuff$Mode r2 = r2.f34386q
                if (r2 == 0) goto L2d
                p613t2.AbstractC21672a.m69445p(r0, r2)
            L2d:
                com.google.android.material.tabs.TabLayout$g r2 = r7.f34419a
                if (r2 == 0) goto L36
                java.lang.CharSequence r2 = r2.m39943i()
                goto L37
            L36:
                r2 = r1
            L37:
                r3 = 8
                r4 = 0
                if (r9 == 0) goto L4e
                if (r0 == 0) goto L48
                r9.setImageDrawable(r0)
                r9.setVisibility(r4)
                r7.setVisibility(r4)
                goto L4e
            L48:
                r9.setVisibility(r3)
                r9.setImageDrawable(r1)
            L4e:
                boolean r0 = android.text.TextUtils.isEmpty(r2)
                if (r8 == 0) goto L78
                if (r0 != 0) goto L60
                com.google.android.material.tabs.TabLayout$g r5 = r7.f34419a
                int r5 = com.google.android.material.tabs.TabLayout.C11061g.m39936b(r5)
                r6 = 1
                if (r5 != r6) goto L60
                goto L61
            L60:
                r6 = 0
            L61:
                if (r0 != 0) goto L65
                r5 = r2
                goto L66
            L65:
                r5 = r1
            L66:
                r8.setText(r5)
                if (r6 == 0) goto L6d
                r5 = 0
                goto L6f
            L6d:
                r5 = 8
            L6f:
                r8.setVisibility(r5)
                if (r0 != 0) goto L79
                r7.setVisibility(r4)
                goto L79
            L78:
                r6 = 0
            L79:
                if (r10 == 0) goto Lbd
                if (r9 == 0) goto Lbd
                android.view.ViewGroup$LayoutParams r8 = r9.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
                if (r6 == 0) goto L95
                int r10 = r9.getVisibility()
                if (r10 != 0) goto L95
                android.content.Context r10 = r7.getContext()
                float r10 = com.google.android.material.internal.AbstractC10946e0.m39120g(r10, r3)
                int r10 = (int) r10
                goto L96
            L95:
                r10 = 0
            L96:
                com.google.android.material.tabs.TabLayout r3 = com.google.android.material.tabs.TabLayout.this
                boolean r3 = r3.f34351E
                if (r3 == 0) goto Lae
                int r3 = androidx.core.view.AbstractC1682i.m7611a(r8)
                if (r10 == r3) goto Lbd
                androidx.core.view.AbstractC1682i.m7614d(r8, r10)
                r8.bottomMargin = r4
                r9.setLayoutParams(r8)
                r9.requestLayout()
                goto Lbd
            Lae:
                int r3 = r8.bottomMargin
                if (r10 == r3) goto Lbd
                r8.bottomMargin = r10
                androidx.core.view.AbstractC1682i.m7614d(r8, r4)
                r9.setLayoutParams(r8)
                r9.requestLayout()
            Lbd:
                com.google.android.material.tabs.TabLayout$g r8 = r7.f34419a
                if (r8 == 0) goto Lc5
                java.lang.CharSequence r1 = com.google.android.material.tabs.TabLayout.C11061g.m39937c(r8)
            Lc5:
                int r8 = android.os.Build.VERSION.SDK_INT
                r9 = 23
                if (r8 <= r9) goto Ld2
                if (r0 != 0) goto Lce
                goto Lcf
            Lce:
                r2 = r1
            Lcf:
                androidx.appcompat.widget.AbstractC0673t0.m2476a(r7, r2)
            Ld2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.C11063i.m39973v(android.widget.TextView, android.widget.ImageView, boolean):void");
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$j */
    /* loaded from: classes5.dex */
    public static class C11064j implements InterfaceC11058d {

        /* renamed from: a */
        public final ViewPager f34432a;

        public C11064j(ViewPager viewPager) {
            this.f34432a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC11057c
        /* renamed from: a */
        public void mo39921a(C11061g c11061g) throws Resources.NotFoundException {
            this.f34432a.setCurrentItem(c11061g.m39941g());
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC11057c
        /* renamed from: b */
        public void mo39922b(C11061g c11061g) {
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC11057c
        /* renamed from: c */
        public void mo39923c(C11061g c11061g) {
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    @Dimension
    private int getDefaultHeight() {
        int size = this.f34369b.size();
        for (int i11 = 0; i11 < size; i11++) {
            C11061g c11061g = (C11061g) this.f34369b.get(i11);
            if (c11061g != null && c11061g.m39940f() != null && !TextUtils.isEmpty(c11061g.m39943i())) {
                return !this.f34351E ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i11 = this.f34392w;
        if (i11 != -1) {
            return i11;
        }
        int i12 = this.f34350D;
        if (i12 == 0 || i12 == 2) {
            return this.f34394y;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f34372d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* renamed from: r */
    public static ColorStateList m39878r(int i11, int i12) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i12, i11});
    }

    private void setSelectedTabView(int i11) {
        int childCount = this.f34372d.getChildCount();
        if (i11 < childCount) {
            int i12 = 0;
            while (i12 < childCount) {
                View childAt = this.f34372d.getChildAt(i12);
                if ((i12 != i11 || childAt.isSelected()) && (i12 == i11 || !childAt.isSelected())) {
                    childAt.setSelected(i12 == i11);
                    childAt.setActivated(i12 == i11);
                } else {
                    childAt.setSelected(i12 == i11);
                    childAt.setActivated(i12 == i11);
                    if (childAt instanceof C11063i) {
                        ((C11063i) childAt).m39972u();
                    }
                }
                i12++;
            }
        }
    }

    /* renamed from: A */
    public final boolean m39879A() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    /* renamed from: B */
    public boolean m39880B() {
        return this.f34352F;
    }

    /* renamed from: C */
    public C11061g m39881C() {
        C11061g c11061gM39913t = m39913t();
        c11061gM39913t.f34413h = this;
        c11061gM39913t.f34414i = m39914u(c11061gM39913t);
        if (c11061gM39913t.f34415j != -1) {
            c11061gM39913t.f34414i.setId(c11061gM39913t.f34415j);
        }
        return c11061gM39913t;
    }

    /* renamed from: D */
    public void m39882D() {
        int currentItem;
        m39884F();
        AbstractC17674a abstractC17674a = this.f34363Q;
        if (abstractC17674a != null) {
            int iMo17375f = abstractC17674a.mo17375f();
            for (int i11 = 0; i11 < iMo17375f; i11++) {
                m39904j(m39881C().m39949o(this.f34363Q.m57582i(i11)), false);
            }
            ViewPager viewPager = this.f34362P;
            if (viewPager == null || iMo17375f <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            m39888J(m39919z(currentItem));
        }
    }

    /* renamed from: E */
    public boolean m39883E(C11061g c11061g) {
        return f34346q0.mo7159a(c11061g);
    }

    /* renamed from: F */
    public void m39884F() {
        for (int childCount = this.f34372d.getChildCount() - 1; childCount >= 0; childCount--) {
            m39887I(childCount);
        }
        Iterator it = this.f34369b.iterator();
        while (it.hasNext()) {
            C11061g c11061g = (C11061g) it.next();
            it.remove();
            c11061g.m39945k();
            m39883E(c11061g);
        }
        this.f34370c = null;
    }

    /* renamed from: G */
    public void m39885G(InterfaceC11057c interfaceC11057c) {
        this.f34359M.remove(interfaceC11057c);
    }

    /* renamed from: H */
    public void m39886H(InterfaceC11058d interfaceC11058d) {
        m39885G(interfaceC11058d);
    }

    /* renamed from: I */
    public final void m39887I(int i11) {
        C11063i c11063i = (C11063i) this.f34372d.getChildAt(i11);
        this.f34372d.removeViewAt(i11);
        if (c11063i != null) {
            c11063i.m39964m();
            this.f34380k0.mo7159a(c11063i);
        }
        requestLayout();
    }

    /* renamed from: J */
    public void m39888J(C11061g c11061g) {
        m39889K(c11061g, true);
    }

    /* renamed from: K */
    public void m39889K(C11061g c11061g, boolean z11) {
        C11061g c11061g2 = this.f34370c;
        if (c11061g2 == c11061g) {
            if (c11061g2 != null) {
                m39915v(c11061g);
                m39907m(c11061g.m39941g());
                return;
            }
            return;
        }
        int iM39941g = c11061g != null ? c11061g.m39941g() : -1;
        if (z11) {
            if ((c11061g2 == null || c11061g2.m39941g() == -1) && iM39941g != -1) {
                m39891M(iM39941g, 0.0f, true);
            } else {
                m39907m(iM39941g);
            }
            if (iM39941g != -1) {
                setSelectedTabView(iM39941g);
            }
        }
        this.f34370c = c11061g;
        if (c11061g2 != null && c11061g2.f34413h != null) {
            m39917x(c11061g2);
        }
        if (c11061g != null) {
            m39916w(c11061g);
        }
    }

    /* renamed from: L */
    public void m39890L(AbstractC17674a abstractC17674a, boolean z11) {
        DataSetObserver dataSetObserver;
        AbstractC17674a abstractC17674a2 = this.f34363Q;
        if (abstractC17674a2 != null && (dataSetObserver = this.f34364R) != null) {
            abstractC17674a2.m57591v(dataSetObserver);
        }
        this.f34363Q = abstractC17674a;
        if (z11 && abstractC17674a != null) {
            if (this.f34364R == null) {
                this.f34364R = new C11059e();
            }
            abstractC17674a.m57585n(this.f34364R);
        }
        m39882D();
    }

    /* renamed from: M */
    public void m39891M(int i11, float f11, boolean z11) {
        m39892N(i11, f11, z11, true);
    }

    /* renamed from: N */
    public void m39892N(int i11, float f11, boolean z11, boolean z12) {
        m39893O(i11, f11, z11, z12, true);
    }

    /* renamed from: O */
    public void m39893O(int i11, float f11, boolean z11, boolean z12, boolean z13) {
        int iRound = Math.round(i11 + f11);
        if (iRound < 0 || iRound >= this.f34372d.getChildCount()) {
            return;
        }
        if (z12) {
            this.f34372d.m39931h(i11, f11);
        }
        ValueAnimator valueAnimator = this.f34361O;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f34361O.cancel();
        }
        int iM39910p = m39910p(i11, f11);
        int scrollX = getScrollX();
        boolean z14 = (i11 < getSelectedTabPosition() && iM39910p >= scrollX) || (i11 > getSelectedTabPosition() && iM39910p <= scrollX) || i11 == getSelectedTabPosition();
        if (ViewCompat.m7209H(this) == 1) {
            z14 = (i11 < getSelectedTabPosition() && iM39910p <= scrollX) || (i11 > getSelectedTabPosition() && iM39910p >= scrollX) || i11 == getSelectedTabPosition();
        }
        if (z14 || this.f34371c0 == 1 || z13) {
            if (i11 < 0) {
                iM39910p = 0;
            }
            scrollTo(iM39910p, 0);
        }
        if (z11) {
            setSelectedTabView(iRound);
        }
    }

    /* renamed from: P */
    public void m39894P(int i11, int i12) {
        setTabTextColors(m39878r(i11, i12));
    }

    /* renamed from: Q */
    public void m39895Q(ViewPager viewPager, boolean z11) {
        m39896R(viewPager, z11, false);
    }

    /* renamed from: R */
    public final void m39896R(ViewPager viewPager, boolean z11, boolean z12) {
        ViewPager viewPager2 = this.f34362P;
        if (viewPager2 != null) {
            C11062h c11062h = this.f34365S;
            if (c11062h != null) {
                viewPager2.m13433J(c11062h);
            }
            C11056b c11056b = this.f34366V;
            if (c11056b != null) {
                this.f34362P.m13432I(c11056b);
            }
        }
        InterfaceC11057c interfaceC11057c = this.f34360N;
        if (interfaceC11057c != null) {
            m39885G(interfaceC11057c);
            this.f34360N = null;
        }
        if (viewPager != null) {
            this.f34362P = viewPager;
            if (this.f34365S == null) {
                this.f34365S = new C11062h(this);
            }
            this.f34365S.m39951d();
            viewPager.m13446c(this.f34365S);
            C11064j c11064j = new C11064j(viewPager);
            this.f34360N = c11064j;
            m39901g(c11064j);
            AbstractC17674a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m39890L(adapter, z11);
            }
            if (this.f34366V == null) {
                this.f34366V = new C11056b();
            }
            this.f34366V.m39920b(z11);
            viewPager.m13445b(this.f34366V);
            m39891M(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f34362P = null;
            m39890L(null, false);
        }
        this.f34367W = z12;
    }

    /* renamed from: S */
    public final void m39897S() {
        int size = this.f34369b.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((C11061g) this.f34369b.get(i11)).m39950p();
        }
    }

    /* renamed from: T */
    public final void m39898T(LinearLayout.LayoutParams layoutParams) {
        if (this.f34350D == 1 && this.f34347A == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    /* renamed from: U */
    public void m39899U(boolean z11) {
        for (int i11 = 0; i11 < this.f34372d.getChildCount(); i11++) {
            View childAt = this.f34372d.getChildAt(i11);
            childAt.setMinimumWidth(getTabMinWidth());
            m39898T((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z11) {
                childAt.requestLayout();
            }
        }
    }

    /* renamed from: V */
    public void m39900V(int i11) {
        this.f34371c0 = i11;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m39906l(view);
    }

    /* renamed from: g */
    public void m39901g(InterfaceC11057c interfaceC11057c) {
        if (this.f34359M.contains(interfaceC11057c)) {
            return;
        }
        this.f34359M.add(interfaceC11057c);
    }

    public int getSelectedTabPosition() {
        C11061g c11061g = this.f34370c;
        if (c11061g != null) {
            return c11061g.m39941g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f34369b.size();
    }

    public int getTabGravity() {
        return this.f34347A;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.f34382m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f34354H;
    }

    public int getTabIndicatorGravity() {
        return this.f34349C;
    }

    public int getTabMaxWidth() {
        return this.f34391v;
    }

    public int getTabMode() {
        return this.f34350D;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.f34383n;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f34384o;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f34381l;
    }

    /* renamed from: h */
    public void m39902h(InterfaceC11058d interfaceC11058d) {
        m39901g(interfaceC11058d);
    }

    /* renamed from: i */
    public void m39903i(C11061g c11061g, int i11, boolean z11) {
        if (c11061g.f34413h != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        m39911q(c11061g, i11);
        m39905k(c11061g);
        if (z11) {
            c11061g.m39946l();
        }
    }

    /* renamed from: j */
    public void m39904j(C11061g c11061g, boolean z11) {
        m39903i(c11061g, this.f34369b.size(), z11);
    }

    /* renamed from: k */
    public final void m39905k(C11061g c11061g) {
        C11063i c11063i = c11061g.f34414i;
        c11063i.setSelected(false);
        c11063i.setActivated(false);
        this.f34372d.addView(c11063i, c11061g.m39941g(), m39912s());
    }

    /* renamed from: l */
    public final void m39906l(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: m */
    public final void m39907m(int i11) {
        if (i11 == -1) {
            return;
        }
        if (getWindowToken() == null || !ViewCompat.m7257d0(this) || this.f34372d.m39927d()) {
            m39891M(i11, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iM39910p = m39910p(i11, 0.0f);
        if (scrollX != iM39910p) {
            m39918y();
            this.f34361O.setIntValues(scrollX, iM39910p);
            this.f34361O.start();
        }
        this.f34372d.m39926c(i11, this.f34348B);
    }

    /* renamed from: n */
    public final void m39908n(int i11) {
        if (i11 != 0) {
            if (i11 == 1) {
                this.f34372d.setGravity(1);
                return;
            } else if (i11 != 2) {
                return;
            }
        }
        this.f34372d.setGravity(8388611);
    }

    /* renamed from: o */
    public final void m39909o() {
        int i11 = this.f34350D;
        ViewCompat.m7234T0(this.f34372d, (i11 == 0 || i11 == 2) ? Math.max(0, this.f34395z - this.f34373e) : 0, 0, 0, 0);
        int i12 = this.f34350D;
        if (i12 == 0) {
            m39908n(this.f34347A);
        } else if (i12 == 1 || i12 == 2) {
            this.f34372d.setGravity(1);
        }
        m39899U(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC14700i.m51800e(this);
        if (this.f34362P == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m39896R((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f34367W) {
            setupWithViewPager(null);
            this.f34367W = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        for (int i11 = 0; i11 < this.f34372d.getChildCount(); i11++) {
            View childAt = this.f34372d.getChildAt(i11);
            if (childAt instanceof C11063i) {
                ((C11063i) childAt).m39959h(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0105y.m252W0(accessibilityNodeInfo).m335q0(C0105y.f.m366b(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return m39879A() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = com.google.android.material.internal.AbstractC10946e0.m39120g(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r0 = r0 + r8
            int r8 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r3)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.f34393x
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = com.google.android.material.internal.AbstractC10946e0.m39120g(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.f34391v = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Laa
            android.view.View r7 = r6.getChildAt(r3)
            int r0 = r6.f34350D
            if (r0 == 0) goto L82
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L82
            goto Laa
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L81
            goto L8c
        L81:
            return
        L82:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto Laa
        L8c:
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r0 = r0 + r1
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            int r1 = r1.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r0, r1)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            r7.measure(r0, r8)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || m39879A()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* renamed from: p */
    public final int m39910p(int i11, float f11) {
        View childAt;
        int i12 = this.f34350D;
        if ((i12 != 0 && i12 != 2) || (childAt = this.f34372d.getChildAt(i11)) == null) {
            return 0;
        }
        int i13 = i11 + 1;
        View childAt2 = i13 < this.f34372d.getChildCount() ? this.f34372d.getChildAt(i13) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i14 = (int) ((width + width2) * 0.5f * f11);
        return ViewCompat.m7209H(this) == 0 ? left + i14 : left - i14;
    }

    /* renamed from: q */
    public final void m39911q(C11061g c11061g, int i11) {
        c11061g.m39948n(i11);
        this.f34369b.add(i11, c11061g);
        int size = this.f34369b.size();
        int i12 = -1;
        for (int i13 = i11 + 1; i13 < size; i13++) {
            if (((C11061g) this.f34369b.get(i13)).m39941g() == this.f34368a) {
                i12 = i13;
            }
            ((C11061g) this.f34369b.get(i13)).m39948n(i13);
        }
        this.f34368a = i12;
    }

    /* renamed from: s */
    public final LinearLayout.LayoutParams m39912s() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m39898T(layoutParams);
        return layoutParams;
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f11) {
        super.setElevation(f11);
        AbstractC14700i.m51799d(this, f11);
    }

    public void setInlineLabel(boolean z11) {
        if (this.f34351E != z11) {
            this.f34351E = z11;
            for (int i11 = 0; i11 < this.f34372d.getChildCount(); i11++) {
                View childAt = this.f34372d.getChildAt(i11);
                if (childAt instanceof C11063i) {
                    ((C11063i) childAt).m39971t();
                }
            }
            m39909o();
        }
    }

    public void setInlineLabelResource(@BoolRes int i11) {
        setInlineLabel(getResources().getBoolean(i11));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable InterfaceC11058d interfaceC11058d) {
        setOnTabSelectedListener((InterfaceC11057c) interfaceC11058d);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m39918y();
        this.f34361O.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = AbstractC21672a.m69447r(drawable).mutate();
        this.f34384o = drawableMutate;
        AbstractC22329c.m71229n(drawableMutate, this.f34385p);
        int intrinsicHeight = this.f34353G;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f34384o.getIntrinsicHeight();
        }
        this.f34372d.m39932i(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i11) {
        this.f34385p = i11;
        AbstractC22329c.m71229n(this.f34384o, i11);
        m39899U(false);
    }

    public void setSelectedTabIndicatorGravity(int i11) {
        if (this.f34349C != i11) {
            this.f34349C = i11;
            ViewCompat.m7284p0(this.f34372d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i11) {
        this.f34353G = i11;
        this.f34372d.m39932i(i11);
    }

    public void setTabGravity(int i11) {
        if (this.f34347A != i11) {
            this.f34347A = i11;
            m39909o();
        }
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f34382m != colorStateList) {
            this.f34382m = colorStateList;
            m39897S();
        }
    }

    public void setTabIconTintResource(@ColorRes int i11) {
        setTabIconTint(AbstractC19008a.m60965a(getContext(), i11));
    }

    public void setTabIndicatorAnimationMode(int i11) {
        this.f34354H = i11;
        if (i11 == 0) {
            this.f34356J = new C11065a();
            return;
        }
        if (i11 == 1) {
            this.f34356J = new C17386a();
        } else {
            if (i11 == 2) {
                this.f34356J = new C17387b();
                return;
            }
            throw new IllegalArgumentException(i11 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z11) {
        this.f34352F = z11;
        this.f34372d.m39930g();
        ViewCompat.m7284p0(this.f34372d);
    }

    public void setTabMode(int i11) {
        if (i11 != this.f34350D) {
            this.f34350D = i11;
            m39909o();
        }
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f34383n != colorStateList) {
            this.f34383n = colorStateList;
            for (int i11 = 0; i11 < this.f34372d.getChildCount(); i11++) {
                View childAt = this.f34372d.getChildAt(i11);
                if (childAt instanceof C11063i) {
                    ((C11063i) childAt).m39970s(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(@ColorRes int i11) {
        setTabRippleColor(AbstractC19008a.m60965a(getContext(), i11));
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f34381l != colorStateList) {
            this.f34381l = colorStateList;
            m39897S();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable AbstractC17674a abstractC17674a) {
        m39890L(abstractC17674a, false);
    }

    public void setUnboundedRipple(boolean z11) {
        if (this.f34355I != z11) {
            this.f34355I = z11;
            for (int i11 = 0; i11 < this.f34372d.getChildCount(); i11++) {
                View childAt = this.f34372d.getChildAt(i11);
                if (childAt instanceof C11063i) {
                    ((C11063i) childAt).m39970s(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(@BoolRes int i11) {
        setUnboundedRipple(getResources().getBoolean(i11));
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        m39895Q(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* renamed from: t */
    public C11061g m39913t() {
        C11061g c11061g = (C11061g) f34346q0.mo7160b();
        return c11061g == null ? new C11061g() : c11061g;
    }

    /* renamed from: u */
    public final C11063i m39914u(C11061g c11061g) {
        InterfaceC1611f interfaceC1611f = this.f34380k0;
        C11063i c11063i = interfaceC1611f != null ? (C11063i) interfaceC1611f.mo7160b() : null;
        if (c11063i == null) {
            c11063i = new C11063i(getContext());
        }
        c11063i.setTab(c11061g);
        c11063i.setFocusable(true);
        c11063i.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(c11061g.f34409d)) {
            c11063i.setContentDescription(c11061g.f34408c);
            return c11063i;
        }
        c11063i.setContentDescription(c11061g.f34409d);
        return c11063i;
    }

    /* renamed from: v */
    public final void m39915v(C11061g c11061g) {
        for (int size = this.f34359M.size() - 1; size >= 0; size--) {
            ((InterfaceC11057c) this.f34359M.get(size)).mo39923c(c11061g);
        }
    }

    /* renamed from: w */
    public final void m39916w(C11061g c11061g) {
        for (int size = this.f34359M.size() - 1; size >= 0; size--) {
            ((InterfaceC11057c) this.f34359M.get(size)).mo39921a(c11061g);
        }
    }

    /* renamed from: x */
    public final void m39917x(C11061g c11061g) {
        for (int size = this.f34359M.size() - 1; size >= 0; size--) {
            ((InterfaceC11057c) this.f34359M.get(size)).mo39922b(c11061g);
        }
    }

    /* renamed from: y */
    public final void m39918y() {
        if (this.f34361O == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f34361O = valueAnimator;
            valueAnimator.setInterpolator(this.f34357K);
            this.f34361O.setDuration(this.f34348B);
            this.f34361O.addUpdateListener(new C11055a());
        }
    }

    /* renamed from: z */
    public C11061g m39919z(int i11) {
        if (i11 < 0 || i11 >= getTabCount()) {
            return null;
        }
        return (C11061g) this.f34369b.get(i11);
    }

    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50885n0);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i11) {
        m39906l(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable InterfaceC11057c interfaceC11057c) {
        InterfaceC11057c interfaceC11057c2 = this.f34358L;
        if (interfaceC11057c2 != null) {
            m39885G(interfaceC11057c2);
        }
        this.f34358L = interfaceC11057c;
        if (interfaceC11057c != null) {
            m39901g(interfaceC11057c);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        int i12 = f34345p0;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f34368a = -1;
        this.f34369b = new ArrayList();
        this.f34379k = -1;
        this.f34385p = 0;
        this.f34391v = Integer.MAX_VALUE;
        this.f34353G = -1;
        this.f34359M = new ArrayList();
        this.f34380k0 = new C1612g(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C11060f c11060f = new C11060f(context2);
        this.f34372d = c11060f;
        super.addView(c11060f, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51787ma, i11, i12, AbstractC17645m.f51415La);
        ColorStateList colorStateListM71222g = AbstractC22329c.m71222g(getBackground());
        if (colorStateListM71222g != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.setFillColor(colorStateListM71222g);
            materialShapeDrawable.m39485v(context2);
            materialShapeDrawable.setElevation(ViewCompat.m7197B(this));
            ViewCompat.m7206F0(this, materialShapeDrawable);
        }
        setSelectedTabIndicator(AbstractC13952c.m49401e(context2, typedArrayM39242i, AbstractC17645m.f51871sa));
        setSelectedTabIndicatorColor(typedArrayM39242i.getColor(AbstractC17645m.f51913va, 0));
        c11060f.m39932i(typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51955ya, -1));
        setSelectedTabIndicatorGravity(typedArrayM39242i.getInt(AbstractC17645m.f51941xa, 0));
        setTabIndicatorAnimationMode(typedArrayM39242i.getInt(AbstractC17645m.f51899ua, 0));
        setTabIndicatorFullWidth(typedArrayM39242i.getBoolean(AbstractC17645m.f51927wa, true));
        int dimensionPixelSize = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51303Da, 0);
        this.f34376h = dimensionPixelSize;
        this.f34375g = dimensionPixelSize;
        this.f34374f = dimensionPixelSize;
        this.f34373e = dimensionPixelSize;
        this.f34373e = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51345Ga, dimensionPixelSize);
        this.f34374f = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51359Ha, this.f34374f);
        this.f34375g = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51331Fa, this.f34375g);
        this.f34376h = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51317Ea, this.f34376h);
        if (AbstractC10968z.m39240g(context2)) {
            this.f34377i = AbstractC17635c.f50891q0;
        } else {
            this.f34377i = AbstractC17635c.f50887o0;
        }
        int resourceId = typedArrayM39242i.getResourceId(AbstractC17645m.f51415La, AbstractC17644l.f51228e);
        this.f34378j = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, AbstractC18824j.f54790c3);
        try {
            this.f34387r = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC18824j.f54796d3, 0);
            this.f34381l = AbstractC13952c.m49397a(context2, typedArrayObtainStyledAttributes, AbstractC18824j.f54812g3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayM39242i.hasValue(AbstractC17645m.f51387Ja)) {
                this.f34379k = typedArrayM39242i.getResourceId(AbstractC17645m.f51387Ja, resourceId);
            }
            int i13 = this.f34379k;
            if (i13 != -1) {
                typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(i13, AbstractC18824j.f54790c3);
                try {
                    this.f34388s = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC18824j.f54796d3, (int) this.f34387r);
                    ColorStateList colorStateListM49397a = AbstractC13952c.m49397a(context2, typedArrayObtainStyledAttributes, AbstractC18824j.f54812g3);
                    if (colorStateListM49397a != null) {
                        this.f34381l = m39878r(this.f34381l.getDefaultColor(), colorStateListM49397a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM49397a.getDefaultColor()));
                    }
                } finally {
                }
            }
            if (typedArrayM39242i.hasValue(AbstractC17645m.f51429Ma)) {
                this.f34381l = AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51429Ma);
            }
            if (typedArrayM39242i.hasValue(AbstractC17645m.f51401Ka)) {
                this.f34381l = m39878r(this.f34381l.getDefaultColor(), typedArrayM39242i.getColor(AbstractC17645m.f51401Ka, 0));
            }
            this.f34382m = AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51843qa);
            this.f34386q = AbstractC10946e0.m39129p(typedArrayM39242i.getInt(AbstractC17645m.f51857ra, -1), null);
            this.f34383n = AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51373Ia);
            this.f34348B = typedArrayM39242i.getInt(AbstractC17645m.f51885ta, 300);
            this.f34357K = AbstractC0078i.m218g(context2, AbstractC17635c.f50853V, AbstractC18834a.f54914b);
            this.f34392w = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51275Ba, -1);
            this.f34393x = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51261Aa, -1);
            this.f34390u = typedArrayM39242i.getResourceId(AbstractC17645m.f51801na, 0);
            this.f34395z = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51815oa, 0);
            this.f34350D = typedArrayM39242i.getInt(AbstractC17645m.f51289Ca, 1);
            this.f34347A = typedArrayM39242i.getInt(AbstractC17645m.f51829pa, 0);
            this.f34351E = typedArrayM39242i.getBoolean(AbstractC17645m.f51969za, false);
            this.f34355I = typedArrayM39242i.getBoolean(AbstractC17645m.f51443Na, false);
            typedArrayM39242i.recycle();
            Resources resources = getResources();
            this.f34389t = resources.getDimensionPixelSize(AbstractC17637e.f51004p);
            this.f34394y = resources.getDimensionPixelSize(AbstractC17637e.f51002o);
            m39909o();
        } finally {
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m39906l(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        m39906l(view);
    }

    public void setSelectedTabIndicator(@DrawableRes int i11) {
        if (i11 != 0) {
            setSelectedTabIndicator(AbstractC19008a.m60966b(getContext(), i11));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
