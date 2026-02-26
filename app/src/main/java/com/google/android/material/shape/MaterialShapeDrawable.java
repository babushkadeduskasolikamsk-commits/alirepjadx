package com.google.android.material.shape;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.AbstractC1609d;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.C11021b;
import com.google.android.material.shape.C11022c;
import f20.C14405a;
import g20.AbstractC14704m;
import g20.C14693b;
import g20.C14702k;
import g20.InterfaceC14695d;
import g20.InterfaceC14705n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.BitSet;
import k10.AbstractC17635c;
import kotlin.KotlinVersion;
import p613t2.InterfaceC21673b;
import t10.AbstractC21671a;
import v10.AbstractC22329c;
import w10.C22625a;

/* loaded from: classes.dex */
public class MaterialShapeDrawable extends Drawable implements InterfaceC21673b, InterfaceC14705n {

    /* renamed from: x */
    public static final Paint f34023x;

    /* renamed from: a */
    public C11019c f34024a;

    /* renamed from: b */
    public final C11022c.g[] f34025b;

    /* renamed from: c */
    public final C11022c.g[] f34026c;

    /* renamed from: d */
    public final BitSet f34027d;

    /* renamed from: e */
    public boolean f34028e;

    /* renamed from: f */
    public final Matrix f34029f;

    /* renamed from: g */
    public final Path f34030g;

    /* renamed from: h */
    public final Path f34031h;

    /* renamed from: i */
    public final RectF f34032i;

    /* renamed from: j */
    public final RectF f34033j;

    /* renamed from: k */
    public final Region f34034k;

    /* renamed from: l */
    public final Region f34035l;

    /* renamed from: m */
    public C11020a f34036m;

    /* renamed from: n */
    public final Paint f34037n;

    /* renamed from: o */
    public final Paint f34038o;

    /* renamed from: p */
    public final C14405a f34039p;

    /* renamed from: q */
    public final C11021b.b f34040q;

    /* renamed from: r */
    public final C11021b f34041r;

    /* renamed from: s */
    public PorterDuffColorFilter f34042s;

    /* renamed from: t */
    public PorterDuffColorFilter f34043t;

    /* renamed from: u */
    public int f34044u;

    /* renamed from: v */
    public final RectF f34045v;

    /* renamed from: w */
    public boolean f34046w;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface CompatibilityShadowMode {
    }

    /* renamed from: com.google.android.material.shape.MaterialShapeDrawable$a */
    public class C11017a implements C11021b.b {
        public C11017a() {
        }

        @Override // com.google.android.material.shape.C11021b.b
        /* renamed from: a */
        public void mo39490a(C11022c c11022c, Matrix matrix, int i11) {
            MaterialShapeDrawable.this.f34027d.set(i11, c11022c.m39573e());
            MaterialShapeDrawable.this.f34025b[i11] = c11022c.m39574f(matrix);
        }

        @Override // com.google.android.material.shape.C11021b.b
        /* renamed from: b */
        public void mo39491b(C11022c c11022c, Matrix matrix, int i11) {
            MaterialShapeDrawable.this.f34027d.set(i11 + 4, c11022c.m39573e());
            MaterialShapeDrawable.this.f34026c[i11] = c11022c.m39574f(matrix);
        }
    }

    /* renamed from: com.google.android.material.shape.MaterialShapeDrawable$b */
    public class C11018b implements C11020a.c {

        /* renamed from: a */
        public final /* synthetic */ float f34048a;

        public C11018b(float f11) {
            this.f34048a = f11;
        }

        @Override // com.google.android.material.shape.C11020a.c
        /* renamed from: a */
        public InterfaceC14695d mo39492a(InterfaceC14695d interfaceC14695d) {
            return interfaceC14695d instanceof C14702k ? interfaceC14695d : new C14693b(this.f34048a, interfaceC14695d);
        }
    }

    static {
        Paint paint = new Paint(1);
        f34023x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public MaterialShapeDrawable() {
        this(new C11020a());
    }

    /* renamed from: A */
    public static int m39456A(int i11, int i12) {
        return (i11 * (i12 + (i12 >>> 7))) >>> 8;
    }

    @NonNull
    private RectF getBoundsInsetByStroke() {
        this.f34033j.set(getBoundsAsRectF());
        float strokeInsetLength = getStrokeInsetLength();
        this.f34033j.inset(strokeInsetLength, strokeInsetLength);
        return this.f34033j;
    }

    private float getStrokeInsetLength() {
        if (m39484u()) {
            return this.f34038o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: m */
    public static MaterialShapeDrawable m39461m(Context context, float f11, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(AbstractC21671a.m69418c(context, AbstractC17635c.f50894s, MaterialShapeDrawable.class.getSimpleName()));
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.m39485v(context);
        materialShapeDrawable.setFillColor(colorStateList);
        materialShapeDrawable.setElevation(f11);
        return materialShapeDrawable;
    }

    /* renamed from: B */
    public final void m39462B(Canvas canvas) {
        canvas.translate(getShadowOffsetX(), getShadowOffsetY());
    }

    /* renamed from: C */
    public boolean m39463C() {
        return (m39488y() || this.f34030g.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    /* renamed from: D */
    public void m39464D(int i11, int i12, int i13, int i14) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34058i == null) {
            c11019c.f34058i = new Rect();
        }
        this.f34024a.f34058i.set(i11, i12, i13, i14);
        invalidateSelf();
    }

    /* renamed from: E */
    public void m39465E(float f11, int i11) {
        setStrokeWidth(f11);
        setStrokeColor(ColorStateList.valueOf(i11));
    }

    /* renamed from: F */
    public void m39466F(float f11, ColorStateList colorStateList) {
        setStrokeWidth(f11);
        setStrokeColor(colorStateList);
    }

    /* renamed from: G */
    public final boolean m39467G(int[] iArr) {
        boolean z11;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f34024a.f34053d == null || color2 == (colorForState2 = this.f34024a.f34053d.getColorForState(iArr, (color2 = this.f34037n.getColor())))) {
            z11 = false;
        } else {
            this.f34037n.setColor(colorForState2);
            z11 = true;
        }
        if (this.f34024a.f34054e == null || color == (colorForState = this.f34024a.f34054e.getColorForState(iArr, (color = this.f34038o.getColor())))) {
            return z11;
        }
        this.f34038o.setColor(colorForState);
        return true;
    }

    /* renamed from: H */
    public final boolean m39468H() {
        PorterDuffColorFilter porterDuffColorFilter = this.f34042s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f34043t;
        C11019c c11019c = this.f34024a;
        this.f34042s = m39475k(c11019c.f34056g, c11019c.f34057h, this.f34037n, true);
        C11019c c11019c2 = this.f34024a;
        this.f34043t = m39475k(c11019c2.f34055f, c11019c2.f34057h, this.f34038o, false);
        C11019c c11019c3 = this.f34024a;
        if (c11019c3.f34070u) {
            this.f34039p.m50777d(c11019c3.f34056g.getColorForState(getState(), 0));
        }
        return (AbstractC1609d.m7151a(porterDuffColorFilter, this.f34042s) && AbstractC1609d.m7151a(porterDuffColorFilter2, this.f34043t)) ? false : true;
    }

    /* renamed from: I */
    public final void m39469I() {
        float z11 = getZ();
        this.f34024a.f34067r = (int) Math.ceil(0.75f * z11);
        this.f34024a.f34068s = (int) Math.ceil(z11 * 0.25f);
        m39468H();
        m39486w();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f34037n.setColorFilter(this.f34042s);
        int alpha = this.f34037n.getAlpha();
        this.f34037n.setAlpha(m39456A(alpha, this.f34024a.f34062m));
        this.f34038o.setColorFilter(this.f34043t);
        this.f34038o.setStrokeWidth(this.f34024a.f34061l);
        int alpha2 = this.f34038o.getAlpha();
        this.f34038o.setAlpha(m39456A(alpha2, this.f34024a.f34062m));
        if (this.f34028e) {
            m39473i();
            m39471g(getBoundsAsRectF(), this.f34030g);
            this.f34028e = false;
        }
        m39489z(canvas);
        if (m39483t()) {
            m39478o(canvas);
        }
        if (m39484u()) {
            mo39481r(canvas);
        }
        this.f34037n.setAlpha(alpha);
        this.f34038o.setAlpha(alpha2);
    }

    /* renamed from: f */
    public final PorterDuffColorFilter m39470f(Paint paint, boolean z11) {
        if (!z11) {
            return null;
        }
        int color = paint.getColor();
        int iM39476l = m39476l(color);
        this.f34044u = iM39476l;
        if (iM39476l != color) {
            return new PorterDuffColorFilter(iM39476l, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    /* renamed from: g */
    public final void m39471g(RectF rectF, Path path) {
        m39472h(rectF, path);
        if (this.f34024a.f34059j != 1.0f) {
            this.f34029f.reset();
            Matrix matrix = this.f34029f;
            float f11 = this.f34024a.f34059j;
            matrix.setScale(f11, f11, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f34029f);
        }
        path.computeBounds(this.f34045v, true);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f34024a.f34062m;
    }

    public float getBottomLeftCornerResolvedSize() {
        return this.f34024a.f34050a.m39503j().mo51789a(getBoundsAsRectF());
    }

    public float getBottomRightCornerResolvedSize() {
        return this.f34024a.f34050a.m39505l().mo51789a(getBoundsAsRectF());
    }

    @NonNull
    public RectF getBoundsAsRectF() {
        this.f34032i.set(getBounds());
        return this.f34032i;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.f34024a;
    }

    public float getElevation() {
        return this.f34024a.f34064o;
    }

    @Nullable
    public ColorStateList getFillColor() {
        return this.f34024a.f34053d;
    }

    public float getInterpolation() {
        return this.f34024a.f34060k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f34024a.f34066q == 2) {
            return;
        }
        if (m39488y()) {
            outline.setRoundRect(getBounds(), getTopLeftCornerResolvedSize() * this.f34024a.f34060k);
        } else {
            m39471g(getBoundsAsRectF(), this.f34030g);
            AbstractC22329c.m71227l(outline, this.f34030g);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f34024a.f34058i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public Paint.Style getPaintStyle() {
        return this.f34024a.f34071v;
    }

    public float getParentAbsoluteElevation() {
        return this.f34024a.f34063n;
    }

    @ColorInt
    public int getResolvedTintColor() {
        return this.f34044u;
    }

    public float getScale() {
        return this.f34024a.f34059j;
    }

    public int getShadowCompatRotation() {
        return this.f34024a.f34069t;
    }

    public int getShadowCompatibilityMode() {
        return this.f34024a.f34066q;
    }

    @Deprecated
    public int getShadowElevation() {
        return (int) getElevation();
    }

    public int getShadowOffsetX() {
        C11019c c11019c = this.f34024a;
        return (int) (c11019c.f34068s * Math.sin(Math.toRadians(c11019c.f34069t)));
    }

    public int getShadowOffsetY() {
        C11019c c11019c = this.f34024a;
        return (int) (c11019c.f34068s * Math.cos(Math.toRadians(c11019c.f34069t)));
    }

    public int getShadowRadius() {
        return this.f34024a.f34067r;
    }

    @RestrictTo
    public int getShadowVerticalOffset() {
        return this.f34024a.f34068s;
    }

    @Override // g20.InterfaceC14705n
    @NonNull
    public C11020a getShapeAppearanceModel() {
        return this.f34024a.f34050a;
    }

    @Nullable
    @Deprecated
    public AbstractC14704m getShapedViewModel() {
        getShapeAppearanceModel();
        return null;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        return this.f34024a.f34054e;
    }

    @Nullable
    public ColorStateList getStrokeTintList() {
        return this.f34024a.f34055f;
    }

    public float getStrokeWidth() {
        return this.f34024a.f34061l;
    }

    @Nullable
    public ColorStateList getTintList() {
        return this.f34024a.f34056g;
    }

    public float getTopLeftCornerResolvedSize() {
        return this.f34024a.f34050a.m39510r().mo51789a(getBoundsAsRectF());
    }

    public float getTopRightCornerResolvedSize() {
        return this.f34024a.f34050a.m39512t().mo51789a(getBoundsAsRectF());
    }

    public float getTranslationZ() {
        return this.f34024a.f34065p;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f34034k.set(getBounds());
        m39471g(getBoundsAsRectF(), this.f34030g);
        this.f34035l.setPath(this.f34030g, this.f34034k);
        this.f34034k.op(this.f34035l, Region.Op.DIFFERENCE);
        return this.f34034k;
    }

    public float getZ() {
        return getElevation() + getTranslationZ();
    }

    /* renamed from: h */
    public final void m39472h(RectF rectF, Path path) {
        C11021b c11021b = this.f34041r;
        C11019c c11019c = this.f34024a;
        c11021b.m39559e(c11019c.f34050a, c11019c.f34060k, rectF, this.f34040q, path);
    }

    /* renamed from: i */
    public final void m39473i() {
        C11020a c11020aM39517y = getShapeAppearanceModel().m39517y(new C11018b(-getStrokeInsetLength()));
        this.f34036m = c11020aM39517y;
        this.f34041r.m39558d(c11020aM39517y, this.f34024a.f34060k, getBoundsInsetByStroke(), this.f34031h);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f34028e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f34024a.f34056g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f34024a.f34055f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f34024a.f34054e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f34024a.f34053d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    /* renamed from: j */
    public final PorterDuffColorFilter m39474j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z11) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z11) {
            colorForState = m39476l(colorForState);
        }
        this.f34044u = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* renamed from: k */
    public final PorterDuffColorFilter m39475k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z11) {
        return (colorStateList == null || mode == null) ? m39470f(paint, z11) : m39474j(colorStateList, mode, z11);
    }

    /* renamed from: l */
    public int m39476l(int i11) {
        float z11 = getZ() + getParentAbsoluteElevation();
        C22625a c22625a = this.f34024a.f34051b;
        return c22625a != null ? c22625a.m72042c(i11, z11) : i11;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f34024a = new C11019c(this.f34024a);
        return this;
    }

    /* renamed from: n */
    public final void m39477n(Canvas canvas) {
        this.f34027d.cardinality();
        if (this.f34024a.f34068s != 0) {
            canvas.drawPath(this.f34030g, this.f34039p.m50776c());
        }
        for (int i11 = 0; i11 < 4; i11++) {
            this.f34025b[i11].m39617b(this.f34039p, this.f34024a.f34067r, canvas);
            this.f34026c[i11].m39617b(this.f34039p, this.f34024a.f34067r, canvas);
        }
        if (this.f34046w) {
            int shadowOffsetX = getShadowOffsetX();
            int shadowOffsetY = getShadowOffsetY();
            canvas.translate(-shadowOffsetX, -shadowOffsetY);
            canvas.drawPath(this.f34030g, f34023x);
            canvas.translate(shadowOffsetX, shadowOffsetY);
        }
    }

    /* renamed from: o */
    public final void m39478o(Canvas canvas) {
        m39480q(canvas, this.f34037n, this.f34030g, this.f34024a.f34050a, getBoundsAsRectF());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f34028e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C10965w.b
    public boolean onStateChange(int[] iArr) {
        boolean z11 = m39467G(iArr) || m39468H();
        if (z11) {
            invalidateSelf();
        }
        return z11;
    }

    /* renamed from: p */
    public void m39479p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m39480q(canvas, paint, path, this.f34024a.f34050a, rectF);
    }

    /* renamed from: q */
    public final void m39480q(Canvas canvas, Paint paint, Path path, C11020a c11020a, RectF rectF) {
        if (!c11020a.m39513u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fMo51789a = c11020a.m39512t().mo51789a(rectF) * this.f34024a.f34060k;
            canvas.drawRoundRect(rectF, fMo51789a, fMo51789a, paint);
        }
    }

    /* renamed from: r */
    public void mo39481r(Canvas canvas) {
        m39480q(canvas, this.f34038o, this.f34031h, this.f34036m, getBoundsInsetByStroke());
    }

    /* renamed from: s */
    public final boolean m39482s() {
        C11019c c11019c = this.f34024a;
        int i11 = c11019c.f34066q;
        if (i11 == 1 || c11019c.f34067r <= 0) {
            return false;
        }
        return i11 == 2 || m39463C();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange int i11) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34062m != i11) {
            c11019c.f34062m = i11;
            m39486w();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f34024a.f34052c = colorFilter;
        m39486w();
    }

    public void setCornerSize(float f11) {
        setShapeAppearanceModel(this.f34024a.f34050a.m39515w(f11));
    }

    @RestrictTo
    public void setEdgeIntersectionCheckEnable(boolean z11) {
        this.f34041r.m39567n(z11);
    }

    public void setElevation(float f11) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34064o != f11) {
            c11019c.f34064o = f11;
            m39469I();
        }
    }

    public void setFillColor(@Nullable ColorStateList colorStateList) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34053d != colorStateList) {
            c11019c.f34053d = colorStateList;
            onStateChange(getState());
        }
    }

    public void setInterpolation(float f11) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34060k != f11) {
            c11019c.f34060k = f11;
            this.f34028e = true;
            invalidateSelf();
        }
    }

    public void setPaintStyle(Paint.Style style) {
        this.f34024a.f34071v = style;
        m39486w();
    }

    public void setParentAbsoluteElevation(float f11) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34063n != f11) {
            c11019c.f34063n = f11;
            m39469I();
        }
    }

    public void setScale(float f11) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34059j != f11) {
            c11019c.f34059j = f11;
            invalidateSelf();
        }
    }

    @RestrictTo
    public void setShadowBitmapDrawingEnable(boolean z11) {
        this.f34046w = z11;
    }

    public void setShadowColor(int i11) {
        this.f34039p.m50777d(i11);
        this.f34024a.f34070u = false;
        m39486w();
    }

    public void setShadowCompatRotation(int i11) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34069t != i11) {
            c11019c.f34069t = i11;
            m39486w();
        }
    }

    public void setShadowCompatibilityMode(int i11) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34066q != i11) {
            c11019c.f34066q = i11;
            m39486w();
        }
    }

    @Deprecated
    public void setShadowElevation(int i11) {
        setElevation(i11);
    }

    @Deprecated
    public void setShadowEnabled(boolean z11) {
        setShadowCompatibilityMode(!z11 ? 1 : 0);
    }

    @Deprecated
    public void setShadowRadius(int i11) {
        this.f34024a.f34067r = i11;
    }

    @RestrictTo
    public void setShadowVerticalOffset(int i11) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34068s != i11) {
            c11019c.f34068s = i11;
            m39486w();
        }
    }

    @Override // g20.InterfaceC14705n
    public void setShapeAppearanceModel(@NonNull C11020a c11020a) {
        this.f34024a.f34050a = c11020a;
        invalidateSelf();
    }

    @Deprecated
    public void setShapedViewModel(@NonNull AbstractC14704m abstractC14704m) {
        setShapeAppearanceModel(abstractC14704m);
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34054e != colorStateList) {
            c11019c.f34054e = colorStateList;
            onStateChange(getState());
        }
    }

    public void setStrokeTint(ColorStateList colorStateList) {
        this.f34024a.f34055f = colorStateList;
        m39468H();
        m39486w();
    }

    public void setStrokeWidth(float f11) {
        this.f34024a.f34061l = f11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(@ColorInt int i11) {
        setTintList(ColorStateList.valueOf(i11));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.f34024a.f34056g = colorStateList;
        m39468H();
        m39486w();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@Nullable PorterDuff.Mode mode) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34057h != mode) {
            c11019c.f34057h = mode;
            m39468H();
            m39486w();
        }
    }

    public void setTranslationZ(float f11) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34065p != f11) {
            c11019c.f34065p = f11;
            m39469I();
        }
    }

    public void setUseTintColorForShadow(boolean z11) {
        C11019c c11019c = this.f34024a;
        if (c11019c.f34070u != z11) {
            c11019c.f34070u = z11;
            invalidateSelf();
        }
    }

    public void setZ(float f11) {
        setTranslationZ(f11 - getElevation());
    }

    /* renamed from: t */
    public final boolean m39483t() {
        Paint.Style style = this.f34024a.f34071v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* renamed from: u */
    public final boolean m39484u() {
        Paint.Style style = this.f34024a.f34071v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f34038o.getStrokeWidth() > 0.0f;
    }

    /* renamed from: v */
    public void m39485v(Context context) {
        this.f34024a.f34051b = new C22625a(context);
        m39469I();
    }

    /* renamed from: w */
    public final void m39486w() {
        super.invalidateSelf();
    }

    /* renamed from: x */
    public boolean m39487x() {
        C22625a c22625a = this.f34024a.f34051b;
        return c22625a != null && c22625a.m72044e();
    }

    /* renamed from: y */
    public boolean m39488y() {
        return this.f34024a.f34050a.m39513u(getBoundsAsRectF());
    }

    /* renamed from: z */
    public final void m39489z(Canvas canvas) {
        if (m39482s()) {
            canvas.save();
            m39462B(canvas);
            if (!this.f34046w) {
                m39477n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f34045v.width() - getBounds().width());
            int iHeight = (int) (this.f34045v.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f34045v.width()) + (this.f34024a.f34067r * 2) + iWidth, ((int) this.f34045v.height()) + (this.f34024a.f34067r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f11 = (getBounds().left - this.f34024a.f34067r) - iWidth;
            float f12 = (getBounds().top - this.f34024a.f34067r) - iHeight;
            canvas2.translate(-f11, -f12);
            m39477n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f11, f12, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    public MaterialShapeDrawable(Context context, AttributeSet attributeSet, int i11, int i12) {
        this(C11020a.m39497e(context, attributeSet, i11, i12).m39541m());
    }

    public void setCornerSize(@NonNull InterfaceC14695d interfaceC14695d) {
        setShapeAppearanceModel(this.f34024a.f34050a.m39516x(interfaceC14695d));
    }

    public MaterialShapeDrawable(C11020a c11020a) {
        this(new C11019c(c11020a, null));
    }

    public MaterialShapeDrawable(C11019c c11019c) {
        C11021b c11021b;
        this.f34025b = new C11022c.g[4];
        this.f34026c = new C11022c.g[4];
        this.f34027d = new BitSet(8);
        this.f34029f = new Matrix();
        this.f34030g = new Path();
        this.f34031h = new Path();
        this.f34032i = new RectF();
        this.f34033j = new RectF();
        this.f34034k = new Region();
        this.f34035l = new Region();
        Paint paint = new Paint(1);
        this.f34037n = paint;
        Paint paint2 = new Paint(1);
        this.f34038o = paint2;
        this.f34039p = new C14405a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            c11021b = C11021b.m39554k();
        } else {
            c11021b = new C11021b();
        }
        this.f34041r = c11021b;
        this.f34045v = new RectF();
        this.f34046w = true;
        this.f34024a = c11019c;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m39468H();
        m39467G(getState());
        this.f34040q = new C11017a();
    }

    public void setStrokeTint(@ColorInt int i11) {
        setStrokeTint(ColorStateList.valueOf(i11));
    }

    /* renamed from: com.google.android.material.shape.MaterialShapeDrawable$c */
    public static class C11019c extends Drawable.ConstantState {

        /* renamed from: a */
        public C11020a f34050a;

        /* renamed from: b */
        public C22625a f34051b;

        /* renamed from: c */
        public ColorFilter f34052c;

        /* renamed from: d */
        public ColorStateList f34053d;

        /* renamed from: e */
        public ColorStateList f34054e;

        /* renamed from: f */
        public ColorStateList f34055f;

        /* renamed from: g */
        public ColorStateList f34056g;

        /* renamed from: h */
        public PorterDuff.Mode f34057h;

        /* renamed from: i */
        public Rect f34058i;

        /* renamed from: j */
        public float f34059j;

        /* renamed from: k */
        public float f34060k;

        /* renamed from: l */
        public float f34061l;

        /* renamed from: m */
        public int f34062m;

        /* renamed from: n */
        public float f34063n;

        /* renamed from: o */
        public float f34064o;

        /* renamed from: p */
        public float f34065p;

        /* renamed from: q */
        public int f34066q;

        /* renamed from: r */
        public int f34067r;

        /* renamed from: s */
        public int f34068s;

        /* renamed from: t */
        public int f34069t;

        /* renamed from: u */
        public boolean f34070u;

        /* renamed from: v */
        public Paint.Style f34071v;

        public C11019c(C11020a c11020a, C22625a c22625a) {
            this.f34053d = null;
            this.f34054e = null;
            this.f34055f = null;
            this.f34056g = null;
            this.f34057h = PorterDuff.Mode.SRC_IN;
            this.f34058i = null;
            this.f34059j = 1.0f;
            this.f34060k = 1.0f;
            this.f34062m = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f34063n = 0.0f;
            this.f34064o = 0.0f;
            this.f34065p = 0.0f;
            this.f34066q = 0;
            this.f34067r = 0;
            this.f34068s = 0;
            this.f34069t = 0;
            this.f34070u = false;
            this.f34071v = Paint.Style.FILL_AND_STROKE;
            this.f34050a = c11020a;
            this.f34051b = c22625a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this);
            materialShapeDrawable.f34028e = true;
            return materialShapeDrawable;
        }

        public C11019c(C11019c c11019c) {
            this.f34053d = null;
            this.f34054e = null;
            this.f34055f = null;
            this.f34056g = null;
            this.f34057h = PorterDuff.Mode.SRC_IN;
            this.f34058i = null;
            this.f34059j = 1.0f;
            this.f34060k = 1.0f;
            this.f34062m = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f34063n = 0.0f;
            this.f34064o = 0.0f;
            this.f34065p = 0.0f;
            this.f34066q = 0;
            this.f34067r = 0;
            this.f34068s = 0;
            this.f34069t = 0;
            this.f34070u = false;
            this.f34071v = Paint.Style.FILL_AND_STROKE;
            this.f34050a = c11019c.f34050a;
            this.f34051b = c11019c.f34051b;
            this.f34061l = c11019c.f34061l;
            this.f34052c = c11019c.f34052c;
            this.f34053d = c11019c.f34053d;
            this.f34054e = c11019c.f34054e;
            this.f34057h = c11019c.f34057h;
            this.f34056g = c11019c.f34056g;
            this.f34062m = c11019c.f34062m;
            this.f34059j = c11019c.f34059j;
            this.f34068s = c11019c.f34068s;
            this.f34066q = c11019c.f34066q;
            this.f34070u = c11019c.f34070u;
            this.f34060k = c11019c.f34060k;
            this.f34063n = c11019c.f34063n;
            this.f34064o = c11019c.f34064o;
            this.f34065p = c11019c.f34065p;
            this.f34067r = c11019c.f34067r;
            this.f34069t = c11019c.f34069t;
            this.f34055f = c11019c.f34055f;
            this.f34071v = c11019c.f34071v;
            if (c11019c.f34058i != null) {
                this.f34058i = new Rect(c11019c.f34058i);
            }
        }
    }
}
