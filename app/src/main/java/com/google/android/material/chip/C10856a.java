package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.C10965w;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.p125uc.webview.export.extension.UCExtension;
import d20.AbstractC13952c;
import d20.C13953d;
import e20.AbstractC14121b;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import k10.AbstractC17645m;
import kotlin.KotlinVersion;
import l10.C18840g;
import p10.AbstractC20008a;
import p404m0.AbstractC19008a;
import p598s2.AbstractC21373b;
import p613t2.AbstractC21672a;
import p613t2.InterfaceC21673b;
import p802z2.C23299a;
import t10.AbstractC21671a;
import v10.AbstractC22329c;

/* renamed from: com.google.android.material.chip.a */
/* loaded from: classes5.dex */
public class C10856a extends MaterialShapeDrawable implements InterfaceC21673b, Drawable.Callback, C10965w.b {

    /* renamed from: X0 */
    public static final int[] f33172X0 = {R.attr.state_enabled};

    /* renamed from: Y0 */
    public static final ShapeDrawable f33173Y0 = new ShapeDrawable(new OvalShape());

    /* renamed from: A */
    public float f33174A;

    /* renamed from: A0 */
    public final Path f33175A0;

    /* renamed from: B */
    public float f33176B;

    /* renamed from: B0 */
    public final C10965w f33177B0;

    /* renamed from: C */
    public ColorStateList f33178C;

    /* renamed from: C0 */
    public int f33179C0;

    /* renamed from: D */
    public float f33180D;

    /* renamed from: D0 */
    public int f33181D0;

    /* renamed from: E */
    public ColorStateList f33182E;

    /* renamed from: E0 */
    public int f33183E0;

    /* renamed from: F */
    public CharSequence f33184F;

    /* renamed from: F0 */
    public int f33185F0;

    /* renamed from: G */
    public boolean f33186G;

    /* renamed from: G0 */
    public int f33187G0;

    /* renamed from: H */
    public Drawable f33188H;

    /* renamed from: H0 */
    public int f33189H0;

    /* renamed from: I */
    public ColorStateList f33190I;

    /* renamed from: I0 */
    public boolean f33191I0;

    /* renamed from: J */
    public float f33192J;

    /* renamed from: J0 */
    public int f33193J0;

    /* renamed from: K */
    public boolean f33194K;

    /* renamed from: K0 */
    public int f33195K0;

    /* renamed from: L */
    public boolean f33196L;

    /* renamed from: L0 */
    public ColorFilter f33197L0;

    /* renamed from: M */
    public Drawable f33198M;

    /* renamed from: M0 */
    public PorterDuffColorFilter f33199M0;

    /* renamed from: N */
    public Drawable f33200N;

    /* renamed from: N0 */
    public ColorStateList f33201N0;

    /* renamed from: O */
    public ColorStateList f33202O;

    /* renamed from: O0 */
    public PorterDuff.Mode f33203O0;

    /* renamed from: P */
    public float f33204P;

    /* renamed from: P0 */
    public int[] f33205P0;

    /* renamed from: Q */
    public CharSequence f33206Q;

    /* renamed from: Q0 */
    public boolean f33207Q0;

    /* renamed from: R */
    public boolean f33208R;

    /* renamed from: R0 */
    public ColorStateList f33209R0;

    /* renamed from: S */
    public boolean f33210S;

    /* renamed from: S0 */
    public WeakReference f33211S0;

    /* renamed from: T0 */
    public TextUtils.TruncateAt f33212T0;

    /* renamed from: U0 */
    public boolean f33213U0;

    /* renamed from: V */
    public Drawable f33214V;

    /* renamed from: V0 */
    public int f33215V0;

    /* renamed from: W */
    public ColorStateList f33216W;

    /* renamed from: W0 */
    public boolean f33217W0;

    /* renamed from: X */
    public C18840g f33218X;

    /* renamed from: Y */
    public C18840g f33219Y;

    /* renamed from: Z */
    public float f33220Z;

    /* renamed from: c0 */
    public float f33221c0;

    /* renamed from: k0 */
    public float f33222k0;

    /* renamed from: p0 */
    public float f33223p0;

    /* renamed from: q0 */
    public float f33224q0;

    /* renamed from: r0 */
    public float f33225r0;

    /* renamed from: s0 */
    public float f33226s0;

    /* renamed from: t0 */
    public float f33227t0;

    /* renamed from: u0 */
    public final Context f33228u0;

    /* renamed from: v0 */
    public final Paint f33229v0;

    /* renamed from: w0 */
    public final Paint f33230w0;

    /* renamed from: x0 */
    public final Paint.FontMetrics f33231x0;

    /* renamed from: y */
    public ColorStateList f33232y;

    /* renamed from: y0 */
    public final RectF f33233y0;

    /* renamed from: z */
    public ColorStateList f33234z;

    /* renamed from: z0 */
    public final PointF f33235z0;

    /* renamed from: com.google.android.material.chip.a$a */
    public interface a {
        /* renamed from: a */
        void mo38480a();
    }

    public C10856a(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f33176B = -1.0f;
        this.f33229v0 = new Paint(1);
        this.f33231x0 = new Paint.FontMetrics();
        this.f33233y0 = new RectF();
        this.f33235z0 = new PointF();
        this.f33175A0 = new Path();
        this.f33195K0 = KotlinVersion.MAX_COMPONENT_VALUE;
        this.f33203O0 = PorterDuff.Mode.SRC_IN;
        this.f33211S0 = new WeakReference(null);
        m39485v(context);
        this.f33228u0 = context;
        C10965w c10965w = new C10965w(this);
        this.f33177B0 = c10965w;
        this.f33184F = "";
        c10965w.m39225g().density = context.getResources().getDisplayMetrics().density;
        this.f33230w0 = null;
        int[] iArr = f33172X0;
        setState(iArr);
        m38547p0(iArr);
        this.f33213U0 = true;
        if (AbstractC14121b.f41721a) {
            f33173Y0.setTint(-1);
        }
    }

    /* renamed from: U */
    public static C10856a m38515U(Context context, AttributeSet attributeSet, int i11, int i12) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = new C10856a(context, attributeSet, i11, i12);
        c10856a.m38544m0(attributeSet, i11, i12);
        return c10856a;
    }

    /* renamed from: f0 */
    public static boolean m38516f0(int[] iArr, int i11) {
        if (iArr == null) {
            return false;
        }
        for (int i12 : iArr) {
            if (i12 == i11) {
                return true;
            }
        }
        return false;
    }

    private float getCurrentChipIconHeight() {
        Drawable drawable = this.f33191I0 ? this.f33214V : this.f33188H;
        float fCeil = this.f33192J;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(AbstractC10946e0.m39120g(this.f33228u0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float getCurrentChipIconWidth() {
        Drawable drawable = this.f33191I0 ? this.f33214V : this.f33188H;
        float f11 = this.f33192J;
        return (f11 > 0.0f || drawable == null) ? f11 : drawable.getIntrinsicWidth();
    }

    @Nullable
    private ColorFilter getTintColorFilter() {
        ColorFilter colorFilter = this.f33197L0;
        return colorFilter != null ? colorFilter : this.f33199M0;
    }

    /* renamed from: j0 */
    public static boolean m38517j0(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: k0 */
    public static boolean m38518k0(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: l0 */
    public static boolean m38519l0(C13953d c13953d) {
        return (c13953d == null || c13953d.m49416i() == null || !c13953d.m49416i().isStateful()) ? false : true;
    }

    private void setChipSurfaceColor(@Nullable ColorStateList colorStateList) {
        if (this.f33232y != colorStateList) {
            this.f33232y = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: J */
    public final void m38520J(Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        AbstractC21672a.m69442m(drawable, AbstractC21672a.m69435f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f33198M) {
            if (drawable.isStateful()) {
                drawable.setState(getCloseIconState());
            }
            AbstractC21672a.m69444o(drawable, this.f33202O);
            return;
        }
        Drawable drawable2 = this.f33188H;
        if (drawable == drawable2 && this.f33194K) {
            AbstractC21672a.m69444o(drawable2, this.f33190I);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* renamed from: K */
    public final void m38521K(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m38550s0() || m38549r0()) {
            float f11 = this.f33220Z + this.f33221c0;
            float currentChipIconWidth = getCurrentChipIconWidth();
            if (AbstractC21672a.m69435f(this) == 0) {
                float f12 = rect.left + f11;
                rectF.left = f12;
                rectF.right = f12 + currentChipIconWidth;
            } else {
                float f13 = rect.right - f11;
                rectF.right = f13;
                rectF.left = f13 - currentChipIconWidth;
            }
            float currentChipIconHeight = getCurrentChipIconHeight();
            float fExactCenterY = rect.exactCenterY() - (currentChipIconHeight / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + currentChipIconHeight;
        }
    }

    /* renamed from: L */
    public float m38522L() {
        if (m38550s0() || m38549r0()) {
            return this.f33221c0 + getCurrentChipIconWidth() + this.f33222k0;
        }
        return 0.0f;
    }

    /* renamed from: M */
    public final void m38523M(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m38551t0()) {
            float f11 = this.f33227t0 + this.f33226s0 + this.f33204P + this.f33225r0 + this.f33224q0;
            if (AbstractC21672a.m69435f(this) == 0) {
                rectF.right = rect.right - f11;
            } else {
                rectF.left = rect.left + f11;
            }
        }
    }

    /* renamed from: N */
    public final void m38524N(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m38551t0()) {
            float f11 = this.f33227t0 + this.f33226s0;
            if (AbstractC21672a.m69435f(this) == 0) {
                float f12 = rect.right - f11;
                rectF.right = f12;
                rectF.left = f12 - this.f33204P;
            } else {
                float f13 = rect.left + f11;
                rectF.left = f13;
                rectF.right = f13 + this.f33204P;
            }
            float fExactCenterY = rect.exactCenterY();
            float f14 = this.f33204P;
            float f15 = fExactCenterY - (f14 / 2.0f);
            rectF.top = f15;
            rectF.bottom = f15 + f14;
        }
    }

    /* renamed from: O */
    public final void m38525O(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m38551t0()) {
            float f11 = this.f33227t0 + this.f33226s0 + this.f33204P + this.f33225r0 + this.f33224q0;
            if (AbstractC21672a.m69435f(this) == 0) {
                float f12 = rect.right;
                rectF.right = f12;
                rectF.left = f12 - f11;
            } else {
                int i11 = rect.left;
                rectF.left = i11;
                rectF.right = i11 + f11;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: P */
    public float m38526P() {
        if (m38551t0()) {
            return this.f33225r0 + this.f33204P + this.f33226s0;
        }
        return 0.0f;
    }

    /* renamed from: Q */
    public final void m38527Q(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f33184F != null) {
            float fM38522L = this.f33220Z + m38522L() + this.f33223p0;
            float fM38526P = this.f33227t0 + m38526P() + this.f33224q0;
            if (AbstractC21672a.m69435f(this) == 0) {
                rectF.left = rect.left + fM38522L;
                rectF.right = rect.right - fM38526P;
            } else {
                rectF.left = rect.left + fM38526P;
                rectF.right = rect.right - fM38522L;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: R */
    public final float m38528R() {
        this.f33177B0.m39225g().getFontMetrics(this.f33231x0);
        Paint.FontMetrics fontMetrics = this.f33231x0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: S */
    public Paint.Align m38529S(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f33184F != null) {
            float fM38522L = this.f33220Z + m38522L() + this.f33223p0;
            if (AbstractC21672a.m69435f(this) == 0) {
                pointF.x = rect.left + fM38522L;
            } else {
                pointF.x = rect.right - fM38522L;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m38528R();
        }
        return align;
    }

    /* renamed from: T */
    public final boolean m38530T() {
        return this.f33210S && this.f33214V != null && this.f33208R;
    }

    /* renamed from: V */
    public final void m38531V(Canvas canvas, Rect rect) {
        if (m38549r0()) {
            m38521K(rect, this.f33233y0);
            RectF rectF = this.f33233y0;
            float f11 = rectF.left;
            float f12 = rectF.top;
            canvas.translate(f11, f12);
            this.f33214V.setBounds(0, 0, (int) this.f33233y0.width(), (int) this.f33233y0.height());
            this.f33214V.draw(canvas);
            canvas.translate(-f11, -f12);
        }
    }

    /* renamed from: W */
    public final void m38532W(Canvas canvas, Rect rect) {
        if (this.f33217W0) {
            return;
        }
        this.f33229v0.setColor(this.f33181D0);
        this.f33229v0.setStyle(Paint.Style.FILL);
        this.f33229v0.setColorFilter(getTintColorFilter());
        this.f33233y0.set(rect);
        canvas.drawRoundRect(this.f33233y0, getChipCornerRadius(), getChipCornerRadius(), this.f33229v0);
    }

    /* renamed from: X */
    public final void m38533X(Canvas canvas, Rect rect) {
        if (m38550s0()) {
            m38521K(rect, this.f33233y0);
            RectF rectF = this.f33233y0;
            float f11 = rectF.left;
            float f12 = rectF.top;
            canvas.translate(f11, f12);
            this.f33188H.setBounds(0, 0, (int) this.f33233y0.width(), (int) this.f33233y0.height());
            this.f33188H.draw(canvas);
            canvas.translate(-f11, -f12);
        }
    }

    /* renamed from: Y */
    public final void m38534Y(Canvas canvas, Rect rect) {
        if (this.f33180D <= 0.0f || this.f33217W0) {
            return;
        }
        this.f33229v0.setColor(this.f33185F0);
        this.f33229v0.setStyle(Paint.Style.STROKE);
        if (!this.f33217W0) {
            this.f33229v0.setColorFilter(getTintColorFilter());
        }
        RectF rectF = this.f33233y0;
        float f11 = rect.left;
        float f12 = this.f33180D;
        rectF.set(f11 + (f12 / 2.0f), rect.top + (f12 / 2.0f), rect.right - (f12 / 2.0f), rect.bottom - (f12 / 2.0f));
        float f13 = this.f33176B - (this.f33180D / 2.0f);
        canvas.drawRoundRect(this.f33233y0, f13, f13, this.f33229v0);
    }

    /* renamed from: Z */
    public final void m38535Z(Canvas canvas, Rect rect) {
        if (this.f33217W0) {
            return;
        }
        this.f33229v0.setColor(this.f33179C0);
        this.f33229v0.setStyle(Paint.Style.FILL);
        this.f33233y0.set(rect);
        canvas.drawRoundRect(this.f33233y0, getChipCornerRadius(), getChipCornerRadius(), this.f33229v0);
    }

    @Override // com.google.android.material.internal.C10965w.b
    /* renamed from: a */
    public void mo37868a() {
        m38545n0();
        invalidateSelf();
    }

    /* renamed from: a0 */
    public final void m38536a0(Canvas canvas, Rect rect) {
        if (m38551t0()) {
            m38524N(rect, this.f33233y0);
            RectF rectF = this.f33233y0;
            float f11 = rectF.left;
            float f12 = rectF.top;
            canvas.translate(f11, f12);
            this.f33198M.setBounds(0, 0, (int) this.f33233y0.width(), (int) this.f33233y0.height());
            if (AbstractC14121b.f41721a) {
                this.f33200N.setBounds(this.f33198M.getBounds());
                this.f33200N.jumpToCurrentState();
                this.f33200N.draw(canvas);
            } else {
                this.f33198M.draw(canvas);
            }
            canvas.translate(-f11, -f12);
        }
    }

    /* renamed from: b0 */
    public final void m38537b0(Canvas canvas, Rect rect) {
        this.f33229v0.setColor(this.f33187G0);
        this.f33229v0.setStyle(Paint.Style.FILL);
        this.f33233y0.set(rect);
        if (!this.f33217W0) {
            canvas.drawRoundRect(this.f33233y0, getChipCornerRadius(), getChipCornerRadius(), this.f33229v0);
        } else {
            m39472h(new RectF(rect), this.f33175A0);
            super.m39479p(canvas, this.f33229v0, this.f33175A0, getBoundsAsRectF());
        }
    }

    /* renamed from: c0 */
    public final void m38538c0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f33230w0;
        if (paint != null) {
            paint.setColor(AbstractC21373b.m68586k(UCExtension.EXTEND_INPUT_TYPE_MASK, 127));
            canvas.drawRect(rect, this.f33230w0);
            if (m38550s0() || m38549r0()) {
                m38521K(rect, this.f33233y0);
                canvas.drawRect(this.f33233y0, this.f33230w0);
            }
            if (this.f33184F != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f33230w0);
            } else {
                canvas2 = canvas;
            }
            if (m38551t0()) {
                m38524N(rect, this.f33233y0);
                canvas2.drawRect(this.f33233y0, this.f33230w0);
            }
            this.f33230w0.setColor(AbstractC21373b.m68586k(-65536, 127));
            m38523M(rect, this.f33233y0);
            canvas2.drawRect(this.f33233y0, this.f33230w0);
            this.f33230w0.setColor(AbstractC21373b.m68586k(-16711936, 127));
            m38525O(rect, this.f33233y0);
            canvas2.drawRect(this.f33233y0, this.f33230w0);
        }
    }

    /* renamed from: d0 */
    public final void m38539d0(Canvas canvas, Rect rect) {
        if (this.f33184F != null) {
            Paint.Align alignM38529S = m38529S(rect, this.f33235z0);
            m38527Q(rect, this.f33233y0);
            if (this.f33177B0.m39223e() != null) {
                this.f33177B0.m39225g().drawableState = getState();
                this.f33177B0.m39232n(this.f33228u0);
            }
            this.f33177B0.m39225g().setTextAlign(alignM38529S);
            int iSave = 0;
            boolean z11 = Math.round(this.f33177B0.m39226h(getText().toString())) > Math.round(this.f33233y0.width());
            if (z11) {
                iSave = canvas.save();
                canvas.clipRect(this.f33233y0);
            }
            CharSequence charSequenceEllipsize = this.f33184F;
            if (z11 && this.f33212T0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f33177B0.m39225g(), this.f33233y0.width(), this.f33212T0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f33235z0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f33177B0.m39225g());
            if (z11) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iM64295a;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i11 = this.f33195K0;
        if (i11 < 255) {
            canvas2 = canvas;
            iM64295a = AbstractC20008a.m64295a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i11);
        } else {
            canvas2 = canvas;
            iM64295a = 0;
        }
        m38535Z(canvas2, bounds);
        m38532W(canvas2, bounds);
        if (this.f33217W0) {
            super.draw(canvas2);
        }
        m38534Y(canvas2, bounds);
        m38537b0(canvas2, bounds);
        m38533X(canvas2, bounds);
        m38531V(canvas2, bounds);
        if (this.f33213U0) {
            m38539d0(canvas2, bounds);
        }
        m38536a0(canvas2, bounds);
        m38538c0(canvas2, bounds);
        if (this.f33195K0 < 255) {
            canvas2.restoreToCount(iM64295a);
        }
    }

    /* renamed from: e0 */
    public void m38540e0(RectF rectF) {
        m38525O(getBounds(), rectF);
    }

    /* renamed from: g0 */
    public boolean m38541g0() {
        return this.f33208R;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f33195K0;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.f33214V;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.f33216W;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        return this.f33234z;
    }

    public float getChipCornerRadius() {
        return this.f33217W0 ? getTopLeftCornerResolvedSize() : this.f33176B;
    }

    public float getChipEndPadding() {
        return this.f33227t0;
    }

    @Nullable
    public Drawable getChipIcon() {
        Drawable drawable = this.f33188H;
        if (drawable != null) {
            return AbstractC21672a.m69446q(drawable);
        }
        return null;
    }

    public float getChipIconSize() {
        return this.f33192J;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        return this.f33190I;
    }

    public float getChipMinHeight() {
        return this.f33174A;
    }

    public float getChipStartPadding() {
        return this.f33220Z;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        return this.f33178C;
    }

    public float getChipStrokeWidth() {
        return this.f33180D;
    }

    @Nullable
    public Drawable getCloseIcon() {
        Drawable drawable = this.f33198M;
        if (drawable != null) {
            return AbstractC21672a.m69446q(drawable);
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        return this.f33206Q;
    }

    public float getCloseIconEndPadding() {
        return this.f33226s0;
    }

    public float getCloseIconSize() {
        return this.f33204P;
    }

    public float getCloseIconStartPadding() {
        return this.f33225r0;
    }

    @NonNull
    public int[] getCloseIconState() {
        return this.f33205P0;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        return this.f33202O;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public ColorFilter getColorFilter() {
        return this.f33197L0;
    }

    public TextUtils.TruncateAt getEllipsize() {
        return this.f33212T0;
    }

    @Nullable
    public C18840g getHideMotionSpec() {
        return this.f33219Y;
    }

    public float getIconEndPadding() {
        return this.f33222k0;
    }

    public float getIconStartPadding() {
        return this.f33221c0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f33174A;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f33220Z + m38522L() + this.f33223p0 + this.f33177B0.m39226h(getText().toString()) + this.f33224q0 + m38526P() + this.f33227t0), this.f33215V0);
    }

    @Px
    public int getMaxWidth() {
        return this.f33215V0;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f33217W0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f33176B);
        } else {
            outline.setRoundRect(bounds, this.f33176B);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    @Nullable
    public ColorStateList getRippleColor() {
        return this.f33182E;
    }

    @Nullable
    public C18840g getShowMotionSpec() {
        return this.f33218X;
    }

    @Nullable
    public CharSequence getText() {
        return this.f33184F;
    }

    @Nullable
    public C13953d getTextAppearance() {
        return this.f33177B0.m39223e();
    }

    public float getTextEndPadding() {
        return this.f33224q0;
    }

    public float getTextStartPadding() {
        return this.f33223p0;
    }

    public boolean getUseCompatRipple() {
        return this.f33207Q0;
    }

    /* renamed from: h0 */
    public boolean m38542h0() {
        return m38518k0(this.f33198M);
    }

    /* renamed from: i0 */
    public boolean m38543i0() {
        return this.f33196L;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (m38517j0(this.f33232y) || m38517j0(this.f33234z) || m38517j0(this.f33178C)) {
            return true;
        }
        return (this.f33207Q0 && m38517j0(this.f33209R0)) || m38519l0(this.f33177B0.m39223e()) || m38530T() || m38518k0(this.f33188H) || m38518k0(this.f33214V) || m38517j0(this.f33201N0);
    }

    /* renamed from: m0 */
    public final void m38544m0(AttributeSet attributeSet, int i11, int i12) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(this.f33228u0, attributeSet, AbstractC17645m.f51848r1, i11, i12, new int[0]);
        this.f33217W0 = typedArrayM39242i.hasValue(AbstractC17645m.f51653d2);
        setChipSurfaceColor(AbstractC13952c.m49397a(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51476Q1));
        setChipBackgroundColor(AbstractC13952c.m49397a(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51294D1));
        setChipMinHeight(typedArrayM39242i.getDimension(AbstractC17645m.f51406L1, 0.0f));
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51308E1)) {
            setChipCornerRadius(typedArrayM39242i.getDimension(AbstractC17645m.f51308E1, 0.0f));
        }
        setChipStrokeColor(AbstractC13952c.m49397a(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51448O1));
        setChipStrokeWidth(typedArrayM39242i.getDimension(AbstractC17645m.f51462P1, 0.0f));
        setRippleColor(AbstractC13952c.m49397a(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51639c2));
        setText(typedArrayM39242i.getText(AbstractC17645m.f51932x1));
        C13953d c13953dM49404h = AbstractC13952c.m49404h(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51862s1);
        c13953dM49404h.m49419l(typedArrayM39242i.getDimension(AbstractC17645m.f51876t1, c13953dM49404h.m49417j()));
        if (Build.VERSION.SDK_INT < 23) {
            c13953dM49404h.m49418k(AbstractC13952c.m49397a(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51890u1));
        }
        setTextAppearance(c13953dM49404h);
        int i13 = typedArrayM39242i.getInt(AbstractC17645m.f51904v1, 0);
        if (i13 == 1) {
            setEllipsize(TextUtils.TruncateAt.START);
        } else if (i13 == 2) {
            setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else if (i13 == 3) {
            setEllipsize(TextUtils.TruncateAt.END);
        }
        setChipIconVisible(typedArrayM39242i.getBoolean(AbstractC17645m.f51392K1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            setChipIconVisible(typedArrayM39242i.getBoolean(AbstractC17645m.f51350H1, false));
        }
        setChipIcon(AbstractC13952c.m49401e(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51336G1));
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51378J1)) {
            setChipIconTint(AbstractC13952c.m49397a(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51378J1));
        }
        setChipIconSize(typedArrayM39242i.getDimension(AbstractC17645m.f51364I1, -1.0f));
        setCloseIconVisible(typedArrayM39242i.getBoolean(AbstractC17645m.f51571X1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            setCloseIconVisible(typedArrayM39242i.getBoolean(AbstractC17645m.f51504S1, false));
        }
        setCloseIcon(AbstractC13952c.m49401e(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51490R1));
        setCloseIconTint(AbstractC13952c.m49397a(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51558W1));
        setCloseIconSize(typedArrayM39242i.getDimension(AbstractC17645m.f51532U1, 0.0f));
        setCheckable(typedArrayM39242i.getBoolean(AbstractC17645m.f51946y1, false));
        setCheckedIconVisible(typedArrayM39242i.getBoolean(AbstractC17645m.f51280C1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            setCheckedIconVisible(typedArrayM39242i.getBoolean(AbstractC17645m.f51252A1, false));
        }
        setCheckedIcon(AbstractC13952c.m49401e(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51960z1));
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51266B1)) {
            setCheckedIconTint(AbstractC13952c.m49397a(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51266B1));
        }
        setShowMotionSpec(C18840g.m60545c(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51667e2));
        setHideMotionSpec(C18840g.m60545c(this.f33228u0, typedArrayM39242i, AbstractC17645m.f51597Z1));
        setChipStartPadding(typedArrayM39242i.getDimension(AbstractC17645m.f51434N1, 0.0f));
        setIconStartPadding(typedArrayM39242i.getDimension(AbstractC17645m.f51625b2, 0.0f));
        setIconEndPadding(typedArrayM39242i.getDimension(AbstractC17645m.f51611a2, 0.0f));
        setTextStartPadding(typedArrayM39242i.getDimension(AbstractC17645m.f51695g2, 0.0f));
        setTextEndPadding(typedArrayM39242i.getDimension(AbstractC17645m.f51681f2, 0.0f));
        setCloseIconStartPadding(typedArrayM39242i.getDimension(AbstractC17645m.f51545V1, 0.0f));
        setCloseIconEndPadding(typedArrayM39242i.getDimension(AbstractC17645m.f51518T1, 0.0f));
        setChipEndPadding(typedArrayM39242i.getDimension(AbstractC17645m.f51322F1, 0.0f));
        setMaxWidth(typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51918w1, Integer.MAX_VALUE));
        typedArrayM39242i.recycle();
    }

    /* renamed from: n0 */
    public void m38545n0() {
        a aVar = (a) this.f33211S0.get();
        if (aVar != null) {
            aVar.mo38480a();
        }
    }

    /* renamed from: o0 */
    public final boolean m38546o0(int[] iArr, int[] iArr2) {
        boolean z11;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f33232y;
        int iM39476l = m39476l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f33179C0) : 0);
        boolean state = true;
        if (this.f33179C0 != iM39476l) {
            this.f33179C0 = iM39476l;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f33234z;
        int iM39476l2 = m39476l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f33181D0) : 0);
        if (this.f33181D0 != iM39476l2) {
            this.f33181D0 = iM39476l2;
            zOnStateChange = true;
        }
        int iM69425j = AbstractC21671a.m69425j(iM39476l, iM39476l2);
        if ((this.f33183E0 != iM69425j) | (getFillColor() == null)) {
            this.f33183E0 = iM69425j;
            setFillColor(ColorStateList.valueOf(iM69425j));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f33178C;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f33185F0) : 0;
        if (this.f33185F0 != colorForState) {
            this.f33185F0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f33209R0 == null || !AbstractC14121b.m49898f(iArr)) ? 0 : this.f33209R0.getColorForState(iArr, this.f33187G0);
        if (this.f33187G0 != colorForState2) {
            this.f33187G0 = colorForState2;
            if (this.f33207Q0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f33177B0.m39223e() == null || this.f33177B0.m39223e().m49416i() == null) ? 0 : this.f33177B0.m39223e().m49416i().getColorForState(iArr, this.f33189H0);
        if (this.f33189H0 != colorForState3) {
            this.f33189H0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z12 = m38516f0(getState(), R.attr.state_checked) && this.f33208R;
        if (this.f33191I0 == z12 || this.f33214V == null) {
            z11 = false;
        } else {
            float fM38522L = m38522L();
            this.f33191I0 = z12;
            if (fM38522L != m38522L()) {
                zOnStateChange = true;
                z11 = true;
            } else {
                zOnStateChange = true;
                z11 = false;
            }
        }
        ColorStateList colorStateList4 = this.f33201N0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f33193J0) : 0;
        if (this.f33193J0 != colorForState4) {
            this.f33193J0 = colorForState4;
            this.f33199M0 = AbstractC22329c.m71230o(this, this.f33201N0, this.f33203O0);
        } else {
            state = zOnStateChange;
        }
        if (m38518k0(this.f33188H)) {
            state |= this.f33188H.setState(iArr);
        }
        if (m38518k0(this.f33214V)) {
            state |= this.f33214V.setState(iArr);
        }
        if (m38518k0(this.f33198M)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f33198M.setState(iArr3);
        }
        if (AbstractC14121b.f41721a && m38518k0(this.f33200N)) {
            state |= this.f33200N.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z11) {
            m38545n0();
        }
        return state;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i11) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i11);
        if (m38550s0()) {
            zOnLayoutDirectionChanged |= AbstractC21672a.m69442m(this.f33188H, i11);
        }
        if (m38549r0()) {
            zOnLayoutDirectionChanged |= AbstractC21672a.m69442m(this.f33214V, i11);
        }
        if (m38551t0()) {
            zOnLayoutDirectionChanged |= AbstractC21672a.m69442m(this.f33198M, i11);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i11) {
        boolean zOnLevelChange = super.onLevelChange(i11);
        if (m38550s0()) {
            zOnLevelChange |= this.f33188H.setLevel(i11);
        }
        if (m38549r0()) {
            zOnLevelChange |= this.f33214V.setLevel(i11);
        }
        if (m38551t0()) {
            zOnLevelChange |= this.f33198M.setLevel(i11);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, com.google.android.material.internal.C10965w.b
    public boolean onStateChange(int[] iArr) {
        if (this.f33217W0) {
            super.onStateChange(iArr);
        }
        return m38546o0(iArr, getCloseIconState());
    }

    /* renamed from: p0 */
    public boolean m38547p0(int[] iArr) {
        if (Arrays.equals(this.f33205P0, iArr)) {
            return false;
        }
        this.f33205P0 = iArr;
        if (m38551t0()) {
            return m38546o0(getState(), iArr);
        }
        return false;
    }

    /* renamed from: q0 */
    public boolean m38548q0() {
        return this.f33213U0;
    }

    /* renamed from: r0 */
    public final boolean m38549r0() {
        return this.f33210S && this.f33214V != null && this.f33191I0;
    }

    /* renamed from: s0 */
    public final boolean m38550s0() {
        return this.f33186G && this.f33188H != null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j11);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        if (this.f33195K0 != i11) {
            this.f33195K0 = i11;
            invalidateSelf();
        }
    }

    public void setCheckable(boolean z11) {
        if (this.f33208R != z11) {
            this.f33208R = z11;
            float fM38522L = m38522L();
            if (!z11 && this.f33191I0) {
                this.f33191I0 = false;
            }
            float fM38522L2 = m38522L();
            invalidateSelf();
            if (fM38522L != fM38522L2) {
                m38545n0();
            }
        }
    }

    public void setCheckableResource(@BoolRes int i11) {
        setCheckable(this.f33228u0.getResources().getBoolean(i11));
    }

    public void setCheckedIcon(@Nullable Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f33214V != drawable) {
            float fM38522L = m38522L();
            this.f33214V = drawable;
            float fM38522L2 = m38522L();
            m38552u0(this.f33214V);
            m38520J(this.f33214V);
            invalidateSelf();
            if (fM38522L != fM38522L2) {
                m38545n0();
            }
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCheckedIconVisible(z11);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCheckedIconVisible(this.f33228u0.getResources().getBoolean(i11));
    }

    public void setCheckedIconResource(@DrawableRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCheckedIcon(AbstractC19008a.m60966b(this.f33228u0, i11));
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f33216W != colorStateList) {
            this.f33216W = colorStateList;
            if (m38530T()) {
                AbstractC21672a.m69444o(this.f33214V, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i11) {
        setCheckedIconTint(AbstractC19008a.m60965a(this.f33228u0, i11));
    }

    public void setCheckedIconVisible(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCheckedIconVisible(this.f33228u0.getResources().getBoolean(i11));
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        if (this.f33234z != colorStateList) {
            this.f33234z = colorStateList;
            onStateChange(getState());
        }
    }

    public void setChipBackgroundColorResource(@ColorRes int i11) {
        setChipBackgroundColor(AbstractC19008a.m60965a(this.f33228u0, i11));
    }

    @Deprecated
    public void setChipCornerRadius(float f11) {
        if (this.f33176B != f11) {
            this.f33176B = f11;
            setShapeAppearanceModel(getShapeAppearanceModel().m39515w(f11));
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i11) {
        setChipCornerRadius(this.f33228u0.getResources().getDimension(i11));
    }

    public void setChipEndPadding(float f11) {
        if (this.f33227t0 != f11) {
            this.f33227t0 = f11;
            invalidateSelf();
            m38545n0();
        }
    }

    public void setChipEndPaddingResource(@DimenRes int i11) {
        setChipEndPadding(this.f33228u0.getResources().getDimension(i11));
    }

    public void setChipIcon(@Nullable Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Drawable chipIcon = getChipIcon();
        if (chipIcon != drawable) {
            float fM38522L = m38522L();
            this.f33188H = drawable != null ? AbstractC21672a.m69447r(drawable).mutate() : null;
            float fM38522L2 = m38522L();
            m38552u0(chipIcon);
            if (m38550s0()) {
                m38520J(this.f33188H);
            }
            invalidateSelf();
            if (fM38522L != fM38522L2) {
                m38545n0();
            }
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setChipIconVisible(z11);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setChipIconVisible(i11);
    }

    public void setChipIconResource(@DrawableRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setChipIcon(AbstractC19008a.m60966b(this.f33228u0, i11));
    }

    public void setChipIconSize(float f11) {
        if (this.f33192J != f11) {
            float fM38522L = m38522L();
            this.f33192J = f11;
            float fM38522L2 = m38522L();
            invalidateSelf();
            if (fM38522L != fM38522L2) {
                m38545n0();
            }
        }
    }

    public void setChipIconSizeResource(@DimenRes int i11) {
        setChipIconSize(this.f33228u0.getResources().getDimension(i11));
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        this.f33194K = true;
        if (this.f33190I != colorStateList) {
            this.f33190I = colorStateList;
            if (m38550s0()) {
                AbstractC21672a.m69444o(this.f33188H, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setChipIconTintResource(@ColorRes int i11) {
        setChipIconTint(AbstractC19008a.m60965a(this.f33228u0, i11));
    }

    public void setChipIconVisible(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setChipIconVisible(this.f33228u0.getResources().getBoolean(i11));
    }

    public void setChipMinHeight(float f11) {
        if (this.f33174A != f11) {
            this.f33174A = f11;
            invalidateSelf();
            m38545n0();
        }
    }

    public void setChipMinHeightResource(@DimenRes int i11) {
        setChipMinHeight(this.f33228u0.getResources().getDimension(i11));
    }

    public void setChipStartPadding(float f11) {
        if (this.f33220Z != f11) {
            this.f33220Z = f11;
            invalidateSelf();
            m38545n0();
        }
    }

    public void setChipStartPaddingResource(@DimenRes int i11) {
        setChipStartPadding(this.f33228u0.getResources().getDimension(i11));
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        if (this.f33178C != colorStateList) {
            this.f33178C = colorStateList;
            if (this.f33217W0) {
                setStrokeColor(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i11) {
        setChipStrokeColor(AbstractC19008a.m60965a(this.f33228u0, i11));
    }

    public void setChipStrokeWidth(float f11) {
        if (this.f33180D != f11) {
            this.f33180D = f11;
            this.f33229v0.setStrokeWidth(f11);
            if (this.f33217W0) {
                super.setStrokeWidth(f11);
            }
            invalidateSelf();
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i11) {
        setChipStrokeWidth(this.f33228u0.getResources().getDimension(i11));
    }

    public void setCloseIcon(@Nullable Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Drawable closeIcon = getCloseIcon();
        if (closeIcon != drawable) {
            float fM38526P = m38526P();
            this.f33198M = drawable != null ? AbstractC21672a.m69447r(drawable).mutate() : null;
            if (AbstractC14121b.f41721a) {
                m38554w0();
            }
            float fM38526P2 = m38526P();
            m38552u0(closeIcon);
            if (m38551t0()) {
                m38520J(this.f33198M);
            }
            invalidateSelf();
            if (fM38526P != fM38526P2) {
                m38545n0();
            }
        }
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        if (this.f33206Q != charSequence) {
            this.f33206Q = C23299a.m73697c().m73702h(charSequence);
            invalidateSelf();
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCloseIconVisible(z11);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCloseIconVisible(i11);
    }

    public void setCloseIconEndPadding(float f11) {
        if (this.f33226s0 != f11) {
            this.f33226s0 = f11;
            invalidateSelf();
            if (m38551t0()) {
                m38545n0();
            }
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i11) {
        setCloseIconEndPadding(this.f33228u0.getResources().getDimension(i11));
    }

    public void setCloseIconResource(@DrawableRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCloseIcon(AbstractC19008a.m60966b(this.f33228u0, i11));
    }

    public void setCloseIconSize(float f11) {
        if (this.f33204P != f11) {
            this.f33204P = f11;
            invalidateSelf();
            if (m38551t0()) {
                m38545n0();
            }
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i11) {
        setCloseIconSize(this.f33228u0.getResources().getDimension(i11));
    }

    public void setCloseIconStartPadding(float f11) {
        if (this.f33225r0 != f11) {
            this.f33225r0 = f11;
            invalidateSelf();
            if (m38551t0()) {
                m38545n0();
            }
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i11) {
        setCloseIconStartPadding(this.f33228u0.getResources().getDimension(i11));
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f33202O != colorStateList) {
            this.f33202O = colorStateList;
            if (m38551t0()) {
                AbstractC21672a.m69444o(this.f33198M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setCloseIconTintResource(@ColorRes int i11) {
        setCloseIconTint(AbstractC19008a.m60965a(this.f33228u0, i11));
    }

    public void setCloseIconVisible(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCloseIconVisible(this.f33228u0.getResources().getBoolean(i11));
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        if (this.f33197L0 != colorFilter) {
            this.f33197L0 = colorFilter;
            invalidateSelf();
        }
    }

    public void setDelegate(@Nullable a aVar) {
        this.f33211S0 = new WeakReference(aVar);
    }

    public void setEllipsize(@Nullable TextUtils.TruncateAt truncateAt) {
        this.f33212T0 = truncateAt;
    }

    public void setHideMotionSpec(@Nullable C18840g c18840g) {
        this.f33219Y = c18840g;
    }

    public void setHideMotionSpecResource(@AnimatorRes int i11) {
        setHideMotionSpec(C18840g.m60546d(this.f33228u0, i11));
    }

    public void setIconEndPadding(float f11) {
        if (this.f33222k0 != f11) {
            float fM38522L = m38522L();
            this.f33222k0 = f11;
            float fM38522L2 = m38522L();
            invalidateSelf();
            if (fM38522L != fM38522L2) {
                m38545n0();
            }
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i11) {
        setIconEndPadding(this.f33228u0.getResources().getDimension(i11));
    }

    public void setIconStartPadding(float f11) {
        if (this.f33221c0 != f11) {
            float fM38522L = m38522L();
            this.f33221c0 = f11;
            float fM38522L2 = m38522L();
            invalidateSelf();
            if (fM38522L != fM38522L2) {
                m38545n0();
            }
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i11) {
        setIconStartPadding(this.f33228u0.getResources().getDimension(i11));
    }

    public void setMaxWidth(@Px int i11) {
        this.f33215V0 = i11;
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f33182E != colorStateList) {
            this.f33182E = colorStateList;
            m38553v0();
            onStateChange(getState());
        }
    }

    public void setRippleColorResource(@ColorRes int i11) {
        setRippleColor(AbstractC19008a.m60965a(this.f33228u0, i11));
    }

    public void setShouldDrawText(boolean z11) {
        this.f33213U0 = z11;
    }

    public void setShowMotionSpec(@Nullable C18840g c18840g) {
        this.f33218X = c18840g;
    }

    public void setShowMotionSpecResource(@AnimatorRes int i11) {
        setShowMotionSpec(C18840g.m60546d(this.f33228u0, i11));
    }

    public void setText(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f33184F, charSequence)) {
            return;
        }
        this.f33184F = charSequence;
        this.f33177B0.m39231m(true);
        invalidateSelf();
        m38545n0();
    }

    public void setTextAppearance(@Nullable C13953d c13953d) {
        this.f33177B0.m39229k(c13953d, this.f33228u0);
    }

    public void setTextAppearanceResource(@StyleRes int i11) {
        setTextAppearance(new C13953d(this.f33228u0, i11));
    }

    public void setTextColor(@ColorInt int i11) {
        setTextColor(ColorStateList.valueOf(i11));
    }

    public void setTextEndPadding(float f11) {
        if (this.f33224q0 != f11) {
            this.f33224q0 = f11;
            invalidateSelf();
            m38545n0();
        }
    }

    public void setTextEndPaddingResource(@DimenRes int i11) {
        setTextEndPadding(this.f33228u0.getResources().getDimension(i11));
    }

    public void setTextResource(@StringRes int i11) {
        setText(this.f33228u0.getResources().getString(i11));
    }

    public void setTextSize(@Dimension float f11) {
        C13953d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m49419l(f11);
            this.f33177B0.m39225g().setTextSize(f11);
            mo37868a();
        }
    }

    public void setTextStartPadding(float f11) {
        if (this.f33223p0 != f11) {
            this.f33223p0 = f11;
            invalidateSelf();
            m38545n0();
        }
    }

    public void setTextStartPaddingResource(@DimenRes int i11) {
        setTextStartPadding(this.f33228u0.getResources().getDimension(i11));
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        if (this.f33201N0 != colorStateList) {
            this.f33201N0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f33203O0 != mode) {
            this.f33203O0 = mode;
            this.f33199M0 = AbstractC22329c.m71230o(this, this.f33201N0, mode);
            invalidateSelf();
        }
    }

    public void setUseCompatRipple(boolean z11) {
        if (this.f33207Q0 != z11) {
            this.f33207Q0 = z11;
            m38553v0();
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        boolean visible = super.setVisible(z11, z12);
        if (m38550s0()) {
            visible |= this.f33188H.setVisible(z11, z12);
        }
        if (m38549r0()) {
            visible |= this.f33214V.setVisible(z11, z12);
        }
        if (m38551t0()) {
            visible |= this.f33198M.setVisible(z11, z12);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* renamed from: t0 */
    public final boolean m38551t0() {
        return this.f33196L && this.f33198M != null;
    }

    /* renamed from: u0 */
    public final void m38552u0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: v0 */
    public final void m38553v0() {
        this.f33209R0 = this.f33207Q0 ? AbstractC14121b.m49897e(this.f33182E) : null;
    }

    /* renamed from: w0 */
    public final void m38554w0() {
        this.f33200N = new RippleDrawable(AbstractC14121b.m49897e(getRippleColor()), this.f33198M, f33173Y0);
    }

    public void setCheckedIconVisible(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f33210S != z11) {
            boolean zM38549r0 = m38549r0();
            this.f33210S = z11;
            boolean zM38549r02 = m38549r0();
            if (zM38549r0 != zM38549r02) {
                if (zM38549r02) {
                    m38520J(this.f33214V);
                } else {
                    m38552u0(this.f33214V);
                }
                invalidateSelf();
                m38545n0();
            }
        }
    }

    public void setChipIconVisible(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f33186G != z11) {
            boolean zM38550s0 = m38550s0();
            this.f33186G = z11;
            boolean zM38550s02 = m38550s0();
            if (zM38550s0 != zM38550s02) {
                if (zM38550s02) {
                    m38520J(this.f33188H);
                } else {
                    m38552u0(this.f33188H);
                }
                invalidateSelf();
                m38545n0();
            }
        }
    }

    public void setCloseIconVisible(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f33196L != z11) {
            boolean zM38551t0 = m38551t0();
            this.f33196L = z11;
            boolean zM38551t02 = m38551t0();
            if (zM38551t0 != zM38551t02) {
                if (zM38551t02) {
                    m38520J(this.f33198M);
                } else {
                    m38552u0(this.f33198M);
                }
                invalidateSelf();
                m38545n0();
            }
        }
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        C13953d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m49418k(colorStateList);
            invalidateSelf();
        }
    }
}
