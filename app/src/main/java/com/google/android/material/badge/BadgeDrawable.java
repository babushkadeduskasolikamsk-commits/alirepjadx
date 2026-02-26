package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.PluralsRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.view.ViewCompat;
import com.google.android.material.badge.BadgeState;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.C10965w;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import d20.C13953d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.Locale;
import k10.AbstractC17635c;
import k10.AbstractC17639g;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import l10.AbstractC18834a;

/* loaded from: classes.dex */
public class BadgeDrawable extends Drawable implements C10965w.b {

    /* renamed from: n */
    public static final int f32716n = AbstractC17644l.f51247x;

    /* renamed from: o */
    public static final int f32717o = AbstractC17635c.f50862c;

    /* renamed from: a */
    public final WeakReference f32718a;

    /* renamed from: b */
    public final MaterialShapeDrawable f32719b;

    /* renamed from: c */
    public final C10965w f32720c;

    /* renamed from: d */
    public final Rect f32721d;

    /* renamed from: e */
    public final BadgeState f32722e;

    /* renamed from: f */
    public float f32723f;

    /* renamed from: g */
    public float f32724g;

    /* renamed from: h */
    public int f32725h;

    /* renamed from: i */
    public float f32726i;

    /* renamed from: j */
    public float f32727j;

    /* renamed from: k */
    public float f32728k;

    /* renamed from: l */
    public WeakReference f32729l;

    /* renamed from: m */
    public WeakReference f32730m;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface BadgeGravity {
    }

    /* renamed from: com.google.android.material.badge.BadgeDrawable$a */
    /* loaded from: classes5.dex */
    public class RunnableC10790a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f32731a;

        /* renamed from: b */
        public final /* synthetic */ FrameLayout f32732b;

        public RunnableC10790a(View view, FrameLayout frameLayout) {
            this.f32731a = view;
            this.f32732b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            BadgeDrawable.this.m37865C(this.f32731a, this.f32732b);
        }
    }

    public BadgeDrawable(Context context, int i11, int i12, int i13, BadgeState.State state) {
        this.f32718a = new WeakReference(context);
        AbstractC10968z.m39236c(context);
        this.f32721d = new Rect();
        C10965w c10965w = new C10965w(this);
        this.f32720c = c10965w;
        c10965w.m39225g().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i11, i12, i13, state);
        this.f32722e = badgeState;
        this.f32719b = new MaterialShapeDrawable(C11020a.m39494b(context, m37876k() ? badgeState.m37941m() : badgeState.m37934i(), m37876k() ? badgeState.m37940l() : badgeState.m37932h()).m39541m());
        m37891z();
    }

    /* renamed from: B */
    public static void m37861B(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    /* renamed from: d */
    public static BadgeDrawable m37862d(Context context) {
        return new BadgeDrawable(context, 0, f32717o, f32716n, null);
    }

    /* renamed from: e */
    public static BadgeDrawable m37863e(Context context, BadgeState.State state) {
        return new BadgeDrawable(context, 0, f32717o, f32716n, state);
    }

    @Nullable
    private String getBadgeContent() {
        if (m37878m()) {
            return getTextBadgeText();
        }
        if (m37877l()) {
            return getNumberBadgeText();
        }
        return null;
    }

    private CharSequence getEmptyContentDescription() {
        return this.f32722e.m37944p();
    }

    @NonNull
    private String getNumberBadgeText() {
        if (this.f32725h == -2 || getNumber() <= this.f32725h) {
            return NumberFormat.getInstance(this.f32722e.m37952x()).format(getNumber());
        }
        Context context = (Context) this.f32718a.get();
        return context == null ? "" : String.format(this.f32722e.m37952x(), context.getString(AbstractC17643k.f51200v), Integer.valueOf(this.f32725h), "+");
    }

    @Nullable
    private String getNumberContentDescription() {
        Context context;
        if (this.f32722e.m37945q() == 0 || (context = (Context) this.f32718a.get()) == null) {
            return null;
        }
        return (this.f32725h == -2 || getNumber() <= this.f32725h) ? context.getResources().getQuantityString(this.f32722e.m37945q(), getNumber(), Integer.valueOf(getNumber())) : context.getString(this.f32722e.m37942n(), Integer.valueOf(this.f32725h));
    }

    @Nullable
    private String getTextBadgeText() {
        String text = getText();
        int maxCharacterCount = getMaxCharacterCount();
        if (maxCharacterCount == -2 || text == null || text.length() <= maxCharacterCount) {
            return text;
        }
        Context context = (Context) this.f32718a.get();
        if (context == null) {
            return "";
        }
        return String.format(context.getString(AbstractC17643k.f51190l), text.substring(0, maxCharacterCount - 1), "…");
    }

    @Nullable
    private CharSequence getTextContentDescription() {
        CharSequence charSequenceM37943o = this.f32722e.m37943o();
        return charSequenceM37943o != null ? charSequenceM37943o : getText();
    }

    private int getTotalHorizontalOffsetForState() {
        int iM37946r = m37876k() ? this.f32722e.m37946r() : this.f32722e.m37947s();
        if (this.f32722e.f32744k == 1) {
            iM37946r += m37876k() ? this.f32722e.f32743j : this.f32722e.f32742i;
        }
        return iM37946r + this.f32722e.m37920b();
    }

    private int getTotalVerticalOffsetForState() {
        int iM37895C = this.f32722e.m37895C();
        if (m37876k()) {
            iM37895C = this.f32722e.m37894B();
            Context context = (Context) this.f32718a.get();
            if (context != null) {
                iM37895C = AbstractC18834a.m60536c(iM37895C, iM37895C - this.f32722e.m37948t(), AbstractC18834a.m60535b(0.0f, 1.0f, 0.3f, 1.0f, AbstractC13952c.m49402f(context) - 1.0f));
            }
        }
        if (this.f32722e.f32744k == 0) {
            iM37895C -= Math.round(this.f32728k);
        }
        return iM37895C + this.f32722e.m37922c();
    }

    /* renamed from: A */
    public final void m37864A(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != AbstractC17639g.f51111x) {
            WeakReference weakReference = this.f32730m;
            if (weakReference == null || weakReference.get() != viewGroup) {
                m37861B(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(AbstractC17639g.f51111x);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.f32730m = new WeakReference(frameLayout);
                frameLayout.post(new RunnableC10790a(view, frameLayout));
            }
        }
    }

    /* renamed from: C */
    public void m37865C(View view, FrameLayout frameLayout) {
        this.f32729l = new WeakReference(view);
        boolean z11 = AbstractC10792a.f32775a;
        if (z11 && frameLayout == null) {
            m37864A(view);
        } else {
            this.f32730m = new WeakReference(frameLayout);
        }
        if (!z11) {
            m37861B(view);
        }
        m37866D();
        invalidateSelf();
    }

    /* renamed from: D */
    public final void m37866D() {
        Context context = (Context) this.f32718a.get();
        WeakReference weakReference = this.f32729l;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f32721d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference weakReference2 = this.f32730m;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup != null || AbstractC10792a.f32775a) {
            if (viewGroup == null) {
                viewGroup = (ViewGroup) view.getParent();
            }
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        m37870c(rect2, view);
        AbstractC10792a.m38022f(this.f32721d, this.f32723f, this.f32724g, this.f32727j, this.f32728k);
        float f11 = this.f32726i;
        if (f11 != -1.0f) {
            this.f32719b.setCornerSize(f11);
        }
        if (rect.equals(this.f32721d)) {
            return;
        }
        this.f32719b.setBounds(this.f32721d);
    }

    /* renamed from: E */
    public final void m37867E() {
        if (getMaxCharacterCount() != -2) {
            this.f32725h = ((int) Math.pow(10.0d, getMaxCharacterCount() - 1.0d)) - 1;
        } else {
            this.f32725h = getMaxNumber();
        }
    }

    @Override // com.google.android.material.internal.C10965w.b
    /* renamed from: a */
    public void mo37868a() {
        invalidateSelf();
    }

    /* renamed from: b */
    public final void m37869b(View view) {
        float y11;
        float x11;
        View customBadgeParent = getCustomBadgeParent();
        if (customBadgeParent == null) {
            if (!(view.getParent() instanceof View)) {
                return;
            }
            float y12 = view.getY();
            x11 = view.getX();
            customBadgeParent = (View) view.getParent();
            y11 = y12;
        } else if (!m37879n()) {
            y11 = 0.0f;
            x11 = 0.0f;
        } else {
            if (!(customBadgeParent.getParent() instanceof View)) {
                return;
            }
            y11 = customBadgeParent.getY();
            x11 = customBadgeParent.getX();
            customBadgeParent = (View) customBadgeParent.getParent();
        }
        float fM37875j = m37875j(customBadgeParent, y11);
        float fM37873h = m37873h(customBadgeParent, x11);
        float fM37872g = m37872g(customBadgeParent, y11);
        float fM37874i = m37874i(customBadgeParent, x11);
        if (fM37875j < 0.0f) {
            this.f32724g += Math.abs(fM37875j);
        }
        if (fM37873h < 0.0f) {
            this.f32723f += Math.abs(fM37873h);
        }
        if (fM37872g > 0.0f) {
            this.f32724g -= Math.abs(fM37872g);
        }
        if (fM37874i > 0.0f) {
            this.f32723f -= Math.abs(fM37874i);
        }
    }

    /* renamed from: c */
    public final void m37870c(Rect rect, View view) {
        float f11 = m37876k() ? this.f32722e.f32737d : this.f32722e.f32736c;
        this.f32726i = f11;
        if (f11 != -1.0f) {
            this.f32727j = f11;
            this.f32728k = f11;
        } else {
            this.f32727j = Math.round((m37876k() ? this.f32722e.f32740g : this.f32722e.f32738e) / 2.0f);
            this.f32728k = Math.round((m37876k() ? this.f32722e.f32741h : this.f32722e.f32739f) / 2.0f);
        }
        if (m37876k()) {
            String badgeContent = getBadgeContent();
            this.f32727j = Math.max(this.f32727j, (this.f32720c.m39226h(badgeContent) / 2.0f) + this.f32722e.m37930g());
            float fMax = Math.max(this.f32728k, (this.f32720c.m39224f(badgeContent) / 2.0f) + this.f32722e.m37938k());
            this.f32728k = fMax;
            this.f32727j = Math.max(this.f32727j, fMax);
        }
        int totalVerticalOffsetForState = getTotalVerticalOffsetForState();
        int iM37928f = this.f32722e.m37928f();
        if (iM37928f == 8388691 || iM37928f == 8388693) {
            this.f32724g = rect.bottom - totalVerticalOffsetForState;
        } else {
            this.f32724g = rect.top + totalVerticalOffsetForState;
        }
        int totalHorizontalOffsetForState = getTotalHorizontalOffsetForState();
        int iM37928f2 = this.f32722e.m37928f();
        if (iM37928f2 == 8388659 || iM37928f2 == 8388691) {
            this.f32723f = ViewCompat.m7209H(view) == 0 ? (rect.left - this.f32727j) + totalHorizontalOffsetForState : (rect.right + this.f32727j) - totalHorizontalOffsetForState;
        } else {
            this.f32723f = ViewCompat.m7209H(view) == 0 ? (rect.right + this.f32727j) - totalHorizontalOffsetForState : (rect.left - this.f32727j) + totalHorizontalOffsetForState;
        }
        if (this.f32722e.m37898F()) {
            m37869b(view);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f32719b.draw(canvas);
        if (m37876k()) {
            m37871f(canvas);
        }
    }

    /* renamed from: f */
    public final void m37871f(Canvas canvas) {
        String badgeContent = getBadgeContent();
        if (badgeContent != null) {
            Rect rect = new Rect();
            this.f32720c.m39225g().getTextBounds(badgeContent, 0, badgeContent.length(), rect);
            float fExactCenterY = this.f32724g - rect.exactCenterY();
            canvas.drawText(badgeContent, this.f32723f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), this.f32720c.m39225g());
        }
    }

    /* renamed from: g */
    public final float m37872g(View view, float f11) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.f32724g + this.f32728k) - (((View) view.getParent()).getHeight() - view.getY())) + f11;
    }

    public int getAdditionalHorizontalOffset() {
        return this.f32722e.m37920b();
    }

    @Px
    public int getAdditionalVerticalOffset() {
        return this.f32722e.m37922c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f32722e.m37924d();
    }

    @ColorInt
    public int getBackgroundColor() {
        return this.f32719b.getFillColor().getDefaultColor();
    }

    public int getBadgeGravity() {
        return this.f32722e.m37928f();
    }

    @NonNull
    public Locale getBadgeNumberLocale() {
        return this.f32722e.m37952x();
    }

    @ColorInt
    public int getBadgeTextColor() {
        return this.f32720c.m39225g().getColor();
    }

    @Nullable
    public CharSequence getContentDescription() {
        if (isVisible()) {
            return m37878m() ? getTextContentDescription() : m37877l() ? getNumberContentDescription() : getEmptyContentDescription();
        }
        return null;
    }

    @Nullable
    public FrameLayout getCustomBadgeParent() {
        WeakReference weakReference = this.f32730m;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public int getHorizontalOffset() {
        return this.f32722e.m37947s();
    }

    @Px
    public int getHorizontalOffsetWithText() {
        return this.f32722e.m37946r();
    }

    @Px
    public int getHorizontalOffsetWithoutText() {
        return this.f32722e.m37947s();
    }

    @Px
    public int getHorizontalPadding() {
        return this.f32722e.m37930g();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f32721d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f32721d.width();
    }

    @Px
    public int getLargeFontVerticalOffsetAdjustment() {
        return this.f32722e.m37948t();
    }

    public int getMaxCharacterCount() {
        return this.f32722e.m37949u();
    }

    public int getMaxNumber() {
        return this.f32722e.m37950v();
    }

    public int getNumber() {
        if (this.f32722e.m37896D()) {
            return this.f32722e.m37951w();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @NonNull
    public BadgeState.State getSavedState() {
        return this.f32722e.m37953y();
    }

    @Nullable
    public String getText() {
        return this.f32722e.m37954z();
    }

    public int getVerticalOffset() {
        return this.f32722e.m37895C();
    }

    @Px
    public int getVerticalOffsetWithText() {
        return this.f32722e.m37894B();
    }

    @Px
    public int getVerticalOffsetWithoutText() {
        return this.f32722e.m37895C();
    }

    @Px
    public int getVerticalPadding() {
        return this.f32722e.m37938k();
    }

    /* renamed from: h */
    public final float m37873h(View view, float f11) {
        return (this.f32723f - this.f32727j) + view.getX() + f11;
    }

    /* renamed from: i */
    public final float m37874i(View view, float f11) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.f32723f + this.f32727j) - (((View) view.getParent()).getWidth() - view.getX())) + f11;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    /* renamed from: j */
    public final float m37875j(View view, float f11) {
        return (this.f32724g - this.f32728k) + view.getY() + f11;
    }

    /* renamed from: k */
    public final boolean m37876k() {
        return m37878m() || m37877l();
    }

    /* renamed from: l */
    public boolean m37877l() {
        return !this.f32722e.m37897E() && this.f32722e.m37896D();
    }

    /* renamed from: m */
    public boolean m37878m() {
        return this.f32722e.m37897E();
    }

    /* renamed from: n */
    public final boolean m37879n() {
        FrameLayout customBadgeParent = getCustomBadgeParent();
        return customBadgeParent != null && customBadgeParent.getId() == AbstractC17639g.f51111x;
    }

    /* renamed from: o */
    public final void m37880o() {
        this.f32720c.m39225g().setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C10965w.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* renamed from: p */
    public final void m37881p() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.f32722e.m37926e());
        if (this.f32719b.getFillColor() != colorStateListValueOf) {
            this.f32719b.setFillColor(colorStateListValueOf);
            invalidateSelf();
        }
    }

    /* renamed from: q */
    public final void m37882q() {
        this.f32720c.m39230l(true);
        m37884s();
        m37866D();
        invalidateSelf();
    }

    /* renamed from: r */
    public final void m37883r() {
        WeakReference weakReference = this.f32729l;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f32729l.get();
        WeakReference weakReference2 = this.f32730m;
        m37865C(view, weakReference2 != null ? (FrameLayout) weakReference2.get() : null);
    }

    /* renamed from: s */
    public final void m37884s() {
        Context context = (Context) this.f32718a.get();
        if (context == null) {
            return;
        }
        this.f32719b.setShapeAppearanceModel(C11020a.m39494b(context, m37876k() ? this.f32722e.m37941m() : this.f32722e.m37934i(), m37876k() ? this.f32722e.m37940l() : this.f32722e.m37932h()).m39541m());
        invalidateSelf();
    }

    public void setAdditionalHorizontalOffset(int i11) {
        this.f32722e.m37900I(i11);
        m37866D();
    }

    public void setAdditionalVerticalOffset(@Px int i11) {
        this.f32722e.m37901J(i11);
        m37866D();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f32722e.m37902K(i11);
        m37880o();
    }

    public void setAutoAdjustToWithinGrandparentBounds(boolean z11) {
        if (this.f32722e.m37898F() == z11) {
            return;
        }
        this.f32722e.m37903L(z11);
        WeakReference weakReference = this.f32729l;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        m37869b((View) this.f32729l.get());
    }

    public void setBackgroundColor(@ColorInt int i11) {
        this.f32722e.m37904M(i11);
        m37881p();
    }

    public void setBadgeGravity(int i11) {
        if (i11 != 8388691) {
        }
        if (this.f32722e.m37928f() != i11) {
            this.f32722e.m37905N(i11);
            m37883r();
        }
    }

    public void setBadgeNumberLocale(@NonNull Locale locale) {
        if (locale.equals(this.f32722e.m37952x())) {
            return;
        }
        this.f32722e.m37929f0(locale);
        invalidateSelf();
    }

    public void setBadgeTextColor(@ColorInt int i11) {
        if (this.f32720c.m39225g().getColor() != i11) {
            this.f32722e.m37909R(i11);
            m37886u();
        }
    }

    public void setBadgeWithTextShapeAppearance(@StyleRes int i11) {
        this.f32722e.m37912U(i11);
        m37884s();
    }

    public void setBadgeWithTextShapeAppearanceOverlay(@StyleRes int i11) {
        this.f32722e.m37911T(i11);
        m37884s();
    }

    public void setBadgeWithoutTextShapeAppearance(@StyleRes int i11) {
        this.f32722e.m37908Q(i11);
        m37884s();
    }

    public void setBadgeWithoutTextShapeAppearanceOverlay(@StyleRes int i11) {
        this.f32722e.m37907P(i11);
        m37884s();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void setContentDescriptionExceedsMaxBadgeNumberStringResource(@StringRes int i11) {
        this.f32722e.m37913V(i11);
    }

    public void setContentDescriptionForText(@Nullable CharSequence charSequence) {
        this.f32722e.m37914W(charSequence);
    }

    public void setContentDescriptionNumberless(CharSequence charSequence) {
        this.f32722e.m37915X(charSequence);
    }

    public void setContentDescriptionQuantityStringsResource(@PluralsRes int i11) {
        this.f32722e.m37916Y(i11);
    }

    public void setHorizontalOffset(int i11) {
        setHorizontalOffsetWithoutText(i11);
        setHorizontalOffsetWithText(i11);
    }

    public void setHorizontalOffsetWithText(@Px int i11) {
        this.f32722e.m37917Z(i11);
        m37866D();
    }

    public void setHorizontalOffsetWithoutText(@Px int i11) {
        this.f32722e.m37919a0(i11);
        m37866D();
    }

    public void setHorizontalPadding(@Px int i11) {
        if (i11 != this.f32722e.m37930g()) {
            this.f32722e.m37906O(i11);
            m37866D();
        }
    }

    public void setLargeFontVerticalOffsetAdjustment(@Px int i11) {
        this.f32722e.m37921b0(i11);
        m37866D();
    }

    public void setMaxCharacterCount(int i11) {
        if (this.f32722e.m37949u() != i11) {
            this.f32722e.m37923c0(i11);
            m37887v();
        }
    }

    public void setMaxNumber(int i11) {
        if (this.f32722e.m37950v() != i11) {
            this.f32722e.m37925d0(i11);
            m37887v();
        }
    }

    public void setNumber(int i11) {
        int iMax = Math.max(0, i11);
        if (this.f32722e.m37951w() != iMax) {
            this.f32722e.m37927e0(iMax);
            m37888w();
        }
    }

    public void setText(@Nullable String str) {
        if (TextUtils.equals(this.f32722e.m37954z(), str)) {
            return;
        }
        this.f32722e.m37931g0(str);
        m37889x();
    }

    public void setTextAppearance(@StyleRes int i11) {
        this.f32722e.m37933h0(i11);
        m37885t();
    }

    public void setVerticalOffset(int i11) {
        setVerticalOffsetWithoutText(i11);
        setVerticalOffsetWithText(i11);
    }

    public void setVerticalOffsetWithText(@Px int i11) {
        this.f32722e.m37935i0(i11);
        m37866D();
    }

    public void setVerticalOffsetWithoutText(@Px int i11) {
        this.f32722e.m37937j0(i11);
        m37866D();
    }

    public void setVerticalPadding(@Px int i11) {
        if (i11 != this.f32722e.m37938k()) {
            this.f32722e.m37910S(i11);
            m37866D();
        }
    }

    public void setVisible(boolean z11) {
        this.f32722e.m37939k0(z11);
        m37890y();
    }

    /* renamed from: t */
    public final void m37885t() {
        C13953d c13953d;
        Context context = (Context) this.f32718a.get();
        if (context == null || this.f32720c.m39223e() == (c13953d = new C13953d(context, this.f32722e.m37893A()))) {
            return;
        }
        this.f32720c.m39229k(c13953d, context);
        m37886u();
        m37866D();
        invalidateSelf();
    }

    /* renamed from: u */
    public final void m37886u() {
        this.f32720c.m39225g().setColor(this.f32722e.m37936j());
        invalidateSelf();
    }

    /* renamed from: v */
    public final void m37887v() {
        m37867E();
        this.f32720c.m39230l(true);
        m37866D();
        invalidateSelf();
    }

    /* renamed from: w */
    public final void m37888w() {
        if (m37878m()) {
            return;
        }
        m37882q();
    }

    /* renamed from: x */
    public final void m37889x() {
        m37882q();
    }

    /* renamed from: y */
    public final void m37890y() {
        boolean zM37899G = this.f32722e.m37899G();
        setVisible(zM37899G, false);
        if (!AbstractC10792a.f32775a || getCustomBadgeParent() == null || zM37899G) {
            return;
        }
        ((ViewGroup) getCustomBadgeParent().getParent()).invalidate();
    }

    /* renamed from: z */
    public final void m37891z() {
        m37884s();
        m37885t();
        m37887v();
        m37882q();
        m37880o();
        m37881p();
        m37886u();
        m37883r();
        m37866D();
        m37890y();
    }
}
