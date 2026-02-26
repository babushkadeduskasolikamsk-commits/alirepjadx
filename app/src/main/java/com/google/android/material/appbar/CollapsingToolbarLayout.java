package com.google.android.material.appbar;

import a20.AbstractC0078i;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.util.AbstractC1609d;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.AbstractC10943d;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.C10939b;
import com.google.android.material.internal.InterfaceC10964v;
import com.p125uc.webview.export.extension.UCCore;
import d20.AbstractC13952c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17639g;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import kotlin.KotlinVersion;
import l10.AbstractC18834a;
import m10.C19021f;
import p378l0.AbstractC18823i;
import p613t2.AbstractC21672a;
import p695w2.AbstractC22626a;
import t10.AbstractC21671a;
import w10.C22625a;

/* loaded from: classes5.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: F */
    public static final int f32672F = AbstractC17644l.f51235l;

    /* renamed from: A */
    public WindowInsetsCompat f32673A;

    /* renamed from: B */
    public int f32674B;

    /* renamed from: C */
    public boolean f32675C;

    /* renamed from: D */
    public int f32676D;

    /* renamed from: E */
    public boolean f32677E;

    /* renamed from: a */
    public boolean f32678a;

    /* renamed from: b */
    public int f32679b;

    /* renamed from: c */
    public ViewGroup f32680c;

    /* renamed from: d */
    public View f32681d;

    /* renamed from: e */
    public View f32682e;

    /* renamed from: f */
    public int f32683f;

    /* renamed from: g */
    public int f32684g;

    /* renamed from: h */
    public int f32685h;

    /* renamed from: i */
    public int f32686i;

    /* renamed from: j */
    public final Rect f32687j;

    /* renamed from: k */
    public final C10939b f32688k;

    /* renamed from: l */
    public final C22625a f32689l;

    /* renamed from: m */
    public boolean f32690m;

    /* renamed from: n */
    public boolean f32691n;

    /* renamed from: o */
    public Drawable f32692o;

    /* renamed from: p */
    public Drawable f32693p;

    /* renamed from: q */
    public int f32694q;

    /* renamed from: r */
    public boolean f32695r;

    /* renamed from: s */
    public ValueAnimator f32696s;

    /* renamed from: t */
    public long f32697t;

    /* renamed from: u */
    public final TimeInterpolator f32698u;

    /* renamed from: v */
    public final TimeInterpolator f32699v;

    /* renamed from: w */
    public int f32700w;

    /* renamed from: x */
    public AppBarLayout.InterfaceC10784e f32701x;

    /* renamed from: y */
    public int f32702y;

    /* renamed from: z */
    public int f32703z;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TitleCollapseMode {
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$a */
    public class C10785a implements InterfaceC1706u {
        public C10785a() {
        }

        @Override // androidx.core.view.InterfaceC1706u
        /* renamed from: x0 */
        public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
            return CollapsingToolbarLayout.this.m37844o(windowInsetsCompat);
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$b */
    public class C10786b implements ValueAnimator.AnimatorUpdateListener {
        public C10786b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$d */
    public class C10788d implements AppBarLayout.InterfaceC10784e {
        public C10788d() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.InterfaceC10781b
        /* renamed from: a */
        public void mo27350a(AppBarLayout appBarLayout, int i11) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f32702y = i11;
            WindowInsetsCompat windowInsetsCompat = collapsingToolbarLayout.f32673A;
            int iM7466l = windowInsetsCompat != null ? windowInsetsCompat.m7466l() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i12);
                C10787c c10787c = (C10787c) childAt.getLayoutParams();
                C19021f c19021fM37832k = CollapsingToolbarLayout.m37832k(childAt);
                int i13 = c10787c.f32706a;
                if (i13 == 1) {
                    c19021fM37832k.m60999f(AbstractC22626a.m72048c(-i11, 0, CollapsingToolbarLayout.this.m37841i(childAt)));
                } else if (i13 == 2) {
                    c19021fM37832k.m60999f(Math.round((-i11) * c10787c.f32707b));
                }
            }
            CollapsingToolbarLayout.this.m37851v();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f32693p != null && iM7466l > 0) {
                ViewCompat.m7284p0(collapsingToolbarLayout2);
            }
            int height = (CollapsingToolbarLayout.this.getHeight() - ViewCompat.m7213J(CollapsingToolbarLayout.this)) - iM7466l;
            float f11 = height;
            CollapsingToolbarLayout.this.f32688k.m39013A0(Math.min(1.0f, (r0 - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f11));
            CollapsingToolbarLayout collapsingToolbarLayout3 = CollapsingToolbarLayout.this;
            collapsingToolbarLayout3.f32688k.m39076n0(collapsingToolbarLayout3.f32702y + height);
            CollapsingToolbarLayout.this.f32688k.m39098y0(Math.abs(i11) / f11);
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$e */
    public interface InterfaceC10789e extends InterfaceC10964v {
    }

    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50876j);
    }

    @ColorInt
    private int getDefaultContentScrimColorForTitleCollapseFadeMode() throws Resources.NotFoundException {
        ColorStateList colorStateListM69423h = AbstractC21671a.m69423h(getContext(), AbstractC17635c.f50896t);
        if (colorStateListM69423h != null) {
            return colorStateListM69423h.getDefaultColor();
        }
        return this.f32689l.m72043d(getResources().getDimension(AbstractC17637e.f50973a));
    }

    /* renamed from: h */
    public static int m37830h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: j */
    public static CharSequence m37831j(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    /* renamed from: k */
    public static C19021f m37832k(View view) {
        C19021f c19021f = (C19021f) view.getTag(AbstractC17639g.f51110w0);
        if (c19021f != null) {
            return c19021f;
        }
        C19021f c19021f2 = new C19021f(view);
        view.setTag(AbstractC17639g.f51110w0, c19021f2);
        return c19021f2;
    }

    /* renamed from: m */
    public static boolean m37833m(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    /* renamed from: a */
    public final void m37834a(int i11) {
        m37837d();
        ValueAnimator valueAnimator = this.f32696s;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f32696s = valueAnimator2;
            valueAnimator2.setInterpolator(i11 > this.f32694q ? this.f32698u : this.f32699v);
            this.f32696s.addUpdateListener(new C10786b());
        } else if (valueAnimator.isRunning()) {
            this.f32696s.cancel();
        }
        this.f32696s.setDuration(this.f32697t);
        this.f32696s.setIntValues(this.f32694q, i11);
        this.f32696s.start();
    }

    /* renamed from: b */
    public final TextUtils.TruncateAt m37835b(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START;
    }

    /* renamed from: c */
    public final void m37836c(AppBarLayout appBarLayout) {
        if (m37842l()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C10787c;
    }

    /* renamed from: d */
    public final void m37837d() {
        if (this.f32678a) {
            ViewGroup viewGroup = null;
            this.f32680c = null;
            this.f32681d = null;
            int i11 = this.f32679b;
            if (i11 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i11);
                this.f32680c = viewGroup2;
                if (viewGroup2 != null) {
                    this.f32681d = m37838e(viewGroup2);
                }
            }
            if (this.f32680c == null) {
                int childCount = getChildCount();
                int i12 = 0;
                while (true) {
                    if (i12 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i12);
                    if (m37833m(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                    i12++;
                }
                this.f32680c = viewGroup;
            }
            m37850u();
            this.f32678a = false;
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m37837d();
        if (this.f32680c == null && (drawable = this.f32692o) != null && this.f32694q > 0) {
            drawable.mutate().setAlpha(this.f32694q);
            this.f32692o.draw(canvas);
        }
        if (this.f32690m && this.f32691n) {
            if (this.f32680c == null || this.f32692o == null || this.f32694q <= 0 || !m37842l() || this.f32688k.m39022F() >= this.f32688k.m39024G()) {
                this.f32688k.m39071l(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f32692o.getBounds(), Region.Op.DIFFERENCE);
                this.f32688k.m39071l(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f32693p == null || this.f32694q <= 0) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.f32673A;
        int iM7466l = windowInsetsCompat != null ? windowInsetsCompat.m7466l() : 0;
        if (iM7466l > 0) {
            this.f32693p.setBounds(0, -this.f32702y, getWidth(), iM7466l - this.f32702y);
            this.f32693p.mutate().setAlpha(this.f32694q);
            this.f32693p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j11) {
        boolean z11;
        if (this.f32692o == null || this.f32694q <= 0 || !m37843n(view)) {
            z11 = false;
        } else {
            m37849t(this.f32692o, view, getWidth(), getHeight());
            this.f32692o.mutate().setAlpha(this.f32694q);
            this.f32692o.draw(canvas);
            z11 = true;
        }
        return super.drawChild(canvas, view, j11) || z11;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f32693p;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f32692o;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        C10939b c10939b = this.f32688k;
        if (c10939b != null) {
            state |= c10939b.m39029I0(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final View m37838e(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C10787c generateDefaultLayoutParams() {
        return new C10787c(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C10787c(layoutParams);
    }

    public int getCollapsedTitleGravity() {
        return this.f32688k.m39081q();
    }

    public float getCollapsedTitleTextSize() {
        return this.f32688k.m39089u();
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.f32688k.m39091v();
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.f32692o;
    }

    public int getExpandedTitleGravity() {
        return this.f32688k.m39014B();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f32686i;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f32685h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f32683f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f32684g;
    }

    public float getExpandedTitleTextSize() {
        return this.f32688k.m39018D();
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.f32688k.m39020E();
    }

    @RequiresApi
    @RestrictTo
    public int getHyphenationFrequency() {
        return this.f32688k.m39026H();
    }

    @RestrictTo
    public int getLineCount() {
        return this.f32688k.m39028I();
    }

    @RequiresApi
    @RestrictTo
    public float getLineSpacingAdd() {
        return this.f32688k.m39030J();
    }

    @RequiresApi
    @RestrictTo
    public float getLineSpacingMultiplier() {
        return this.f32688k.m39032K();
    }

    @RestrictTo
    public int getMaxLines() {
        return this.f32688k.m39034L();
    }

    public int getScrimAlpha() {
        return this.f32694q;
    }

    public long getScrimAnimationDuration() {
        return this.f32697t;
    }

    public int getScrimVisibleHeightTrigger() {
        int i11 = this.f32700w;
        if (i11 >= 0) {
            return i11 + this.f32674B + this.f32676D;
        }
        WindowInsetsCompat windowInsetsCompat = this.f32673A;
        int iM7466l = windowInsetsCompat != null ? windowInsetsCompat.m7466l() : 0;
        int iM7213J = ViewCompat.m7213J(this);
        return iM7213J > 0 ? Math.min((iM7213J * 2) + iM7466l, getHeight()) : getHeight() / 3;
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.f32693p;
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.f32690m) {
            return this.f32688k.m39040O();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f32703z;
    }

    @Nullable
    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f32688k.m39038N();
    }

    @NonNull
    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f32688k.m39044R();
    }

    /* renamed from: i */
    public final int m37841i(View view) {
        return ((getHeight() - m37832k(view).m60995b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((C10787c) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: l */
    public final boolean m37842l() {
        return this.f32703z == 1;
    }

    /* renamed from: n */
    public final boolean m37843n(View view) {
        View view2 = this.f32681d;
        return (view2 == null || view2 == this) ? view == this.f32680c : view == view2;
    }

    /* renamed from: o */
    public WindowInsetsCompat m37844o(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.m7203E(this) ? windowInsetsCompat : null;
        if (!AbstractC1609d.m7151a(this.f32673A, windowInsetsCompat2)) {
            this.f32673A = windowInsetsCompat2;
            requestLayout();
        }
        return windowInsetsCompat.m7457c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            m37836c(appBarLayout);
            ViewCompat.m7216K0(this, ViewCompat.m7203E(appBarLayout));
            if (this.f32701x == null) {
                this.f32701x = new C10788d();
            }
            appBarLayout.m37746d(this.f32701x);
            ViewCompat.m7296v0(this);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f32688k.m39049Y(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.InterfaceC10784e interfaceC10784e = this.f32701x;
        if (interfaceC10784e != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).m37764v(interfaceC10784e);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) throws NoSuchMethodException, SecurityException {
        super.onLayout(z11, i11, i12, i13, i14);
        WindowInsetsCompat windowInsetsCompat = this.f32673A;
        if (windowInsetsCompat != null) {
            int iM7466l = windowInsetsCompat.m7466l();
            int childCount = getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = getChildAt(i15);
                if (!ViewCompat.m7203E(childAt) && childAt.getTop() < iM7466l) {
                    ViewCompat.m7272j0(childAt, iM7466l);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            m37832k(getChildAt(i16)).m60997d();
        }
        m37852w(i11, i12, i13, i14, false);
        m37853x();
        m37851v();
        int childCount3 = getChildCount();
        for (int i17 = 0; i17 < childCount3; i17++) {
            m37832k(getChildAt(i17)).m60994a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) throws NoSuchMethodException, SecurityException {
        CollapsingToolbarLayout collapsingToolbarLayout;
        m37837d();
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i12);
        WindowInsetsCompat windowInsetsCompat = this.f32673A;
        int iM7466l = windowInsetsCompat != null ? windowInsetsCompat.m7466l() : 0;
        if ((mode == 0 || this.f32675C) && iM7466l > 0) {
            this.f32674B = iM7466l;
            super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iM7466l, UCCore.VERIFY_POLICY_QUICK));
        }
        if (!this.f32677E || this.f32688k.m39034L() <= 1) {
            collapsingToolbarLayout = this;
        } else {
            m37853x();
            collapsingToolbarLayout = this;
            collapsingToolbarLayout.m37852w(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int iM39099z = collapsingToolbarLayout.f32688k.m39099z();
            if (iM39099z > 1) {
                collapsingToolbarLayout.f32676D = Math.round(collapsingToolbarLayout.f32688k.m39012A()) * (iM39099z - 1);
                super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + collapsingToolbarLayout.f32676D, UCCore.VERIFY_POLICY_QUICK));
            }
        }
        ViewGroup viewGroup = collapsingToolbarLayout.f32680c;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.f32681d;
            if (view == null || view == collapsingToolbarLayout) {
                setMinimumHeight(m37830h(viewGroup));
            } else {
                setMinimumHeight(m37830h(view));
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        Drawable drawable = this.f32692o;
        if (drawable != null) {
            m37848s(drawable, i11, i12);
        }
    }

    /* renamed from: p */
    public void m37845p(boolean z11, boolean z12) {
        if (this.f32695r != z11) {
            if (z12) {
                m37834a(z11 ? KotlinVersion.MAX_COMPONENT_VALUE : 0);
            } else {
                setScrimAlpha(z11 ? KotlinVersion.MAX_COMPONENT_VALUE : 0);
            }
            this.f32695r = z11;
        }
    }

    /* renamed from: q */
    public final void m37846q(boolean z11) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.f32681d;
        if (view == null) {
            view = this.f32680c;
        }
        int iM37841i = m37841i(view);
        AbstractC10943d.m39105a(this, this.f32682e, this.f32687j);
        ViewGroup viewGroup = this.f32680c;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.getTitleMarginStart();
            titleMarginEnd = toolbar.getTitleMarginEnd();
            titleMarginTop = toolbar.getTitleMarginTop();
            titleMarginBottom = toolbar.getTitleMarginBottom();
        } else if (Build.VERSION.SDK_INT < 24 || !(viewGroup instanceof android.widget.Toolbar)) {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        } else {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        }
        C10939b c10939b = this.f32688k;
        Rect rect = this.f32687j;
        int i11 = rect.left + (z11 ? titleMarginEnd : titleMarginStart);
        int i12 = rect.top + iM37841i + titleMarginTop;
        int i13 = rect.right;
        if (!z11) {
            titleMarginStart = titleMarginEnd;
        }
        c10939b.m39058e0(i11, i12, i13 - titleMarginStart, (rect.bottom + iM37841i) - titleMarginBottom);
    }

    /* renamed from: r */
    public final void m37847r() {
        setContentDescription(getTitle());
    }

    /* renamed from: s */
    public final void m37848s(Drawable drawable, int i11, int i12) {
        m37849t(drawable, this.f32680c, i11, i12);
    }

    public void setCollapsedTitleGravity(int i11) {
        this.f32688k.m39068j0(i11);
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int i11) {
        this.f32688k.m39062g0(i11);
    }

    public void setCollapsedTitleTextColor(@ColorInt int i11) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i11));
    }

    public void setCollapsedTitleTextSize(float f11) {
        this.f32688k.m39070k0(f11);
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface typeface) {
        this.f32688k.m39072l0(typeface);
    }

    public void setContentScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f32692o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f32692o = drawableMutate;
            if (drawableMutate != null) {
                m37848s(drawableMutate, getWidth(), getHeight());
                this.f32692o.setCallback(this);
                this.f32692o.setAlpha(this.f32694q);
            }
            ViewCompat.m7284p0(this);
        }
    }

    public void setContentScrimColor(@ColorInt int i11) {
        setContentScrim(new ColorDrawable(i11));
    }

    public void setContentScrimResource(@DrawableRes int i11) {
        setContentScrim(ContextCompat.m6903g(getContext(), i11));
    }

    public void setExpandedTitleColor(@ColorInt int i11) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i11));
    }

    public void setExpandedTitleGravity(int i11) {
        this.f32688k.m39090u0(i11);
    }

    public void setExpandedTitleMarginBottom(int i11) {
        this.f32686i = i11;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i11) {
        this.f32685h = i11;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i11) {
        this.f32683f = i11;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i11) {
        this.f32684g = i11;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int i11) {
        this.f32688k.m39084r0(i11);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f32688k.m39088t0(colorStateList);
    }

    public void setExpandedTitleTextSize(float f11) {
        this.f32688k.m39092v0(f11);
    }

    public void setExpandedTitleTypeface(@Nullable Typeface typeface) {
        this.f32688k.m39094w0(typeface);
    }

    @RestrictTo
    public void setExtraMultilineHeightEnabled(boolean z11) {
        this.f32677E = z11;
    }

    @RestrictTo
    public void setForceApplySystemWindowInsetTop(boolean z11) {
        this.f32675C = z11;
    }

    @RequiresApi
    @RestrictTo
    public void setHyphenationFrequency(int i11) {
        this.f32688k.m39015B0(i11);
    }

    @RequiresApi
    @RestrictTo
    public void setLineSpacingAdd(float f11) {
        this.f32688k.m39019D0(f11);
    }

    @RequiresApi
    @RestrictTo
    public void setLineSpacingMultiplier(@FloatRange float f11) {
        this.f32688k.m39021E0(f11);
    }

    @RestrictTo
    public void setMaxLines(int i11) {
        this.f32688k.m39023F0(i11);
    }

    @RestrictTo
    public void setRtlTextDirectionHeuristicsEnabled(boolean z11) {
        this.f32688k.m39027H0(z11);
    }

    public void setScrimAlpha(int i11) {
        ViewGroup viewGroup;
        if (i11 != this.f32694q) {
            if (this.f32692o != null && (viewGroup = this.f32680c) != null) {
                ViewCompat.m7284p0(viewGroup);
            }
            this.f32694q = i11;
            ViewCompat.m7284p0(this);
        }
    }

    public void setScrimAnimationDuration(@IntRange long j11) {
        this.f32697t = j11;
    }

    public void setScrimVisibleHeightTrigger(@IntRange int i11) {
        if (this.f32700w != i11) {
            this.f32700w = i11;
            m37851v();
        }
    }

    public void setScrimsShown(boolean z11) {
        m37845p(z11, ViewCompat.m7257d0(this) && !isInEditMode());
    }

    @RequiresApi
    @RestrictTo
    public void setStaticLayoutBuilderConfigurer(@Nullable InterfaceC10789e interfaceC10789e) throws NoSuchMethodException, SecurityException {
        this.f32688k.m39031J0(interfaceC10789e);
    }

    public void setStatusBarScrim(@Nullable Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Drawable drawable2 = this.f32693p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f32693p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f32693p.setState(getDrawableState());
                }
                AbstractC21672a.m69442m(this.f32693p, ViewCompat.m7209H(this));
                this.f32693p.setVisible(getVisibility() == 0, false);
                this.f32693p.setCallback(this);
                this.f32693p.setAlpha(this.f32694q);
            }
            ViewCompat.m7284p0(this);
        }
    }

    public void setStatusBarScrimColor(@ColorInt int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setStatusBarScrim(new ColorDrawable(i11));
    }

    public void setStatusBarScrimResource(@DrawableRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setStatusBarScrim(ContextCompat.m6903g(getContext(), i11));
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f32688k.m39033K0(charSequence);
        m37847r();
    }

    public void setTitleCollapseMode(int i11) {
        this.f32703z = i11;
        boolean zM37842l = m37842l();
        this.f32688k.m39100z0(zM37842l);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            m37836c((AppBarLayout) parent);
        }
        if (zM37842l && this.f32692o == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(@NonNull TextUtils.TruncateAt truncateAt) {
        this.f32688k.m39037M0(truncateAt);
    }

    public void setTitleEnabled(boolean z11) {
        if (z11 != this.f32690m) {
            this.f32690m = z11;
            m37847r();
            m37850u();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(@Nullable TimeInterpolator timeInterpolator) {
        this.f32688k.m39025G0(timeInterpolator);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        boolean z11 = i11 == 0;
        Drawable drawable = this.f32693p;
        if (drawable != null && drawable.isVisible() != z11) {
            this.f32693p.setVisible(z11, false);
        }
        Drawable drawable2 = this.f32692o;
        if (drawable2 == null || drawable2.isVisible() == z11) {
            return;
        }
        this.f32692o.setVisible(z11, false);
    }

    /* renamed from: t */
    public final void m37849t(Drawable drawable, View view, int i11, int i12) {
        if (m37842l() && view != null && this.f32690m) {
            i12 = view.getBottom();
        }
        drawable.setBounds(0, 0, i11, i12);
    }

    /* renamed from: u */
    public final void m37850u() {
        View view;
        if (!this.f32690m && (view = this.f32682e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f32682e);
            }
        }
        if (!this.f32690m || this.f32680c == null) {
            return;
        }
        if (this.f32682e == null) {
            this.f32682e = new View(getContext());
        }
        if (this.f32682e.getParent() == null) {
            this.f32680c.addView(this.f32682e, -1, -1);
        }
    }

    /* renamed from: v */
    public final void m37851v() {
        if (this.f32692o == null && this.f32693p == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f32702y < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f32692o || drawable == this.f32693p;
    }

    /* renamed from: w */
    public final void m37852w(int i11, int i12, int i13, int i14, boolean z11) throws NoSuchMethodException, SecurityException {
        View view;
        if (!this.f32690m || (view = this.f32682e) == null) {
            return;
        }
        boolean z12 = ViewCompat.m7254c0(view) && this.f32682e.getVisibility() == 0;
        this.f32691n = z12;
        if (z12 || z11) {
            boolean z13 = ViewCompat.m7209H(this) == 1;
            m37846q(z13);
            this.f32688k.m39078o0(z13 ? this.f32685h : this.f32683f, this.f32687j.top + this.f32684g, (i13 - i11) - (z13 ? this.f32683f : this.f32685h), (i14 - i12) - this.f32686i);
            this.f32688k.m39053b0(z11);
        }
    }

    /* renamed from: x */
    public final void m37853x() {
        if (this.f32680c != null && this.f32690m && TextUtils.isEmpty(this.f32688k.m39040O())) {
            setTitle(m37831j(this.f32680c));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i12 = f32672F;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f32678a = true;
        this.f32687j = new Rect();
        this.f32700w = -1;
        this.f32674B = 0;
        this.f32676D = 0;
        Context context2 = getContext();
        C10939b c10939b = new C10939b(this);
        this.f32688k = c10939b;
        c10939b.m39035L0(AbstractC18834a.f54917e);
        c10939b.m39027H0(false);
        this.f32689l = new C22625a(context2);
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51253A2, i11, i12, new int[0]);
        c10939b.m39090u0(typedArrayM39242i.getInt(AbstractC17645m.f51323F2, 8388691));
        c10939b.m39068j0(typedArrayM39242i.getInt(AbstractC17645m.f51267B2, 8388627));
        int dimensionPixelSize = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51337G2, 0);
        this.f32686i = dimensionPixelSize;
        this.f32685h = dimensionPixelSize;
        this.f32684g = dimensionPixelSize;
        this.f32683f = dimensionPixelSize;
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51379J2)) {
            this.f32683f = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51379J2, 0);
        }
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51365I2)) {
            this.f32685h = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51365I2, 0);
        }
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51393K2)) {
            this.f32684g = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51393K2, 0);
        }
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51351H2)) {
            this.f32686i = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51351H2, 0);
        }
        this.f32690m = typedArrayM39242i.getBoolean(AbstractC17645m.f51546V2, true);
        setTitle(typedArrayM39242i.getText(AbstractC17645m.f51519T2));
        c10939b.m39084r0(AbstractC17644l.f51227d);
        c10939b.m39062g0(AbstractC18823i.f54640c);
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51407L2)) {
            c10939b.m39084r0(typedArrayM39242i.getResourceId(AbstractC17645m.f51407L2, 0));
        }
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51281C2)) {
            c10939b.m39062g0(typedArrayM39242i.getResourceId(AbstractC17645m.f51281C2, 0));
        }
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51572X2)) {
            setTitleEllipsize(m37835b(typedArrayM39242i.getInt(AbstractC17645m.f51572X2, -1)));
        }
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51421M2)) {
            c10939b.m39088t0(AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51421M2));
        }
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51295D2)) {
            c10939b.m39066i0(AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51295D2));
        }
        this.f32700w = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51491R2, -1);
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51463P2)) {
            c10939b.m39023F0(typedArrayM39242i.getInt(AbstractC17645m.f51463P2, 1));
        }
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51559W2)) {
            c10939b.m39025G0(AnimationUtils.loadInterpolator(context2, typedArrayM39242i.getResourceId(AbstractC17645m.f51559W2, 0)));
        }
        this.f32697t = typedArrayM39242i.getInt(AbstractC17645m.f51477Q2, 600);
        this.f32698u = AbstractC0078i.m218g(context2, AbstractC17635c.f50857Z, AbstractC18834a.f54915c);
        this.f32699v = AbstractC0078i.m218g(context2, AbstractC17635c.f50857Z, AbstractC18834a.f54916d);
        setContentScrim(typedArrayM39242i.getDrawable(AbstractC17645m.f51309E2));
        setStatusBarScrim(typedArrayM39242i.getDrawable(AbstractC17645m.f51505S2));
        setTitleCollapseMode(typedArrayM39242i.getInt(AbstractC17645m.f51533U2, 0));
        this.f32679b = typedArrayM39242i.getResourceId(AbstractC17645m.f51585Y2, -1);
        this.f32675C = typedArrayM39242i.getBoolean(AbstractC17645m.f51449O2, false);
        this.f32677E = typedArrayM39242i.getBoolean(AbstractC17645m.f51435N2, false);
        typedArrayM39242i.recycle();
        setWillNotDraw(false);
        ViewCompat.m7230R0(this, new C10785a());
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f32688k.m39066i0(colorStateList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C10787c(getContext(), attributeSet);
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$c */
    public static class C10787c extends FrameLayout.LayoutParams {

        /* renamed from: a */
        public int f32706a;

        /* renamed from: b */
        public float f32707b;

        public C10787c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f32706a = 0;
            this.f32707b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51598Z2);
            this.f32706a = typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51612a3, 0);
            m37854a(typedArrayObtainStyledAttributes.getFloat(AbstractC17645m.f51626b3, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m37854a(float f11) {
            this.f32707b = f11;
        }

        public C10787c(int i11, int i12) {
            super(i11, i12);
            this.f32706a = 0;
            this.f32707b = 0.5f;
        }

        public C10787c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f32706a = 0;
            this.f32707b = 0.5f;
        }
    }
}
