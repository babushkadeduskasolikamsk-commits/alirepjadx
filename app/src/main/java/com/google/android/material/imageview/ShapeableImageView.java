package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.C11021b;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import g20.InterfaceC14705n;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p404m0.AbstractC19008a;

/* loaded from: classes5.dex */
public class ShapeableImageView extends AppCompatImageView implements InterfaceC14705n {

    /* renamed from: v */
    public static final int f33577v = AbstractC17644l.f51219O;

    /* renamed from: d */
    public final C11021b f33578d;

    /* renamed from: e */
    public final RectF f33579e;

    /* renamed from: f */
    public final RectF f33580f;

    /* renamed from: g */
    public final Paint f33581g;

    /* renamed from: h */
    public final Paint f33582h;

    /* renamed from: i */
    public final Path f33583i;

    /* renamed from: j */
    public ColorStateList f33584j;

    /* renamed from: k */
    public MaterialShapeDrawable f33585k;

    /* renamed from: l */
    public C11020a f33586l;

    /* renamed from: m */
    public float f33587m;

    /* renamed from: n */
    public Path f33588n;

    /* renamed from: o */
    public int f33589o;

    /* renamed from: p */
    public int f33590p;

    /* renamed from: q */
    public int f33591q;

    /* renamed from: r */
    public int f33592r;

    /* renamed from: s */
    public int f33593s;

    /* renamed from: t */
    public int f33594t;

    /* renamed from: u */
    public boolean f33595u;

    /* renamed from: com.google.android.material.imageview.ShapeableImageView$a */
    public class C10929a extends ViewOutlineProvider {

        /* renamed from: a */
        public final Rect f33596a = new Rect();

        public C10929a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f33586l == null) {
                return;
            }
            if (ShapeableImageView.this.f33585k == null) {
                ShapeableImageView.this.f33585k = new MaterialShapeDrawable(ShapeableImageView.this.f33586l);
            }
            ShapeableImageView.this.f33579e.round(this.f33596a);
            ShapeableImageView.this.f33585k.setBounds(this.f33596a);
            ShapeableImageView.this.f33585k.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    /* renamed from: i */
    private boolean m38938i() {
        return getLayoutDirection() == 1;
    }

    /* renamed from: g */
    public final void m38939g(Canvas canvas) {
        if (this.f33584j == null) {
            return;
        }
        this.f33581g.setStrokeWidth(this.f33587m);
        int colorForState = this.f33584j.getColorForState(getDrawableState(), this.f33584j.getDefaultColor());
        if (this.f33587m <= 0.0f || colorForState == 0) {
            return;
        }
        this.f33581g.setColor(colorForState);
        canvas.drawPath(this.f33583i, this.f33581g);
    }

    @Dimension
    public int getContentPaddingBottom() {
        return this.f33592r;
    }

    @Dimension
    public final int getContentPaddingEnd() {
        int i11 = this.f33594t;
        return i11 != Integer.MIN_VALUE ? i11 : m38938i() ? this.f33589o : this.f33591q;
    }

    @Dimension
    public int getContentPaddingLeft() {
        int i11;
        int i12;
        if (m38940h()) {
            if (m38938i() && (i12 = this.f33594t) != Integer.MIN_VALUE) {
                return i12;
            }
            if (!m38938i() && (i11 = this.f33593s) != Integer.MIN_VALUE) {
                return i11;
            }
        }
        return this.f33589o;
    }

    @Dimension
    public int getContentPaddingRight() {
        int i11;
        int i12;
        if (m38940h()) {
            if (m38938i() && (i12 = this.f33593s) != Integer.MIN_VALUE) {
                return i12;
            }
            if (!m38938i() && (i11 = this.f33594t) != Integer.MIN_VALUE) {
                return i11;
            }
        }
        return this.f33591q;
    }

    @Dimension
    public final int getContentPaddingStart() {
        int i11 = this.f33593s;
        return i11 != Integer.MIN_VALUE ? i11 : m38938i() ? this.f33591q : this.f33589o;
    }

    @Dimension
    public int getContentPaddingTop() {
        return this.f33590p;
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @Override // g20.InterfaceC14705n
    @NonNull
    public C11020a getShapeAppearanceModel() {
        return this.f33586l;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        return this.f33584j;
    }

    @Dimension
    public float getStrokeWidth() {
        return this.f33587m;
    }

    /* renamed from: h */
    public final boolean m38940h() {
        return (this.f33593s == Integer.MIN_VALUE && this.f33594t == Integer.MIN_VALUE) ? false : true;
    }

    /* renamed from: j */
    public final void m38941j(int i11, int i12) {
        this.f33579e.set(getPaddingLeft(), getPaddingTop(), i11 - getPaddingRight(), i12 - getPaddingBottom());
        this.f33578d.m39558d(this.f33586l, 1.0f, this.f33579e, this.f33583i);
        this.f33588n.rewind();
        this.f33588n.addPath(this.f33583i);
        this.f33580f.set(0.0f, 0.0f, i11, i12);
        this.f33588n.addRect(this.f33580f, Path.Direction.CCW);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f33588n, this.f33582h);
        m38939g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (!this.f33595u && isLayoutDirectionResolved()) {
            this.f33595u = true;
            if (isPaddingRelative() || m38940h()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        m38941j(i11, i12);
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        super.setPadding(i11 + getContentPaddingLeft(), i12 + getContentPaddingTop(), i13 + getContentPaddingRight(), i14 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i11, int i12, int i13, int i14) {
        super.setPaddingRelative(i11 + getContentPaddingStart(), i12 + getContentPaddingTop(), i13 + getContentPaddingEnd(), i14 + getContentPaddingBottom());
    }

    @Override // g20.InterfaceC14705n
    public void setShapeAppearanceModel(@NonNull C11020a c11020a) {
        this.f33586l = c11020a;
        MaterialShapeDrawable materialShapeDrawable = this.f33585k;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(c11020a);
        }
        m38941j(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        this.f33584j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(@ColorRes int i11) {
        setStrokeColor(AbstractC19008a.m60965a(getContext(), i11));
    }

    public void setStrokeWidth(@Dimension float f11) {
        if (this.f33587m != f11) {
            this.f33587m = f11;
            invalidate();
        }
    }

    public void setStrokeWidthResource(@DimenRes int i11) {
        setStrokeWidth(getResources().getDimensionPixelSize(i11));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f33577v;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f33578d = C11021b.m39554k();
        this.f33583i = new Path();
        this.f33595u = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f33582h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f33579e = new RectF();
        this.f33580f = new RectF();
        this.f33588n = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC17645m.f51646c9, i11, i12);
        setLayerType(2, null);
        this.f33584j = AbstractC13952c.m49397a(context2, typedArrayObtainStyledAttributes, AbstractC17645m.f51758k9);
        this.f33587m = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51772l9, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51660d9, 0);
        this.f33589o = dimensionPixelSize;
        this.f33590p = dimensionPixelSize;
        this.f33591q = dimensionPixelSize;
        this.f33592r = dimensionPixelSize;
        this.f33589o = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51702g9, dimensionPixelSize);
        this.f33590p = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51744j9, dimensionPixelSize);
        this.f33591q = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51716h9, dimensionPixelSize);
        this.f33592r = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51674e9, dimensionPixelSize);
        this.f33593s = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51730i9, Integer.MIN_VALUE);
        this.f33594t = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51688f9, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f33581g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f33586l = C11020a.m39497e(context2, attributeSet, i11, i12).m39541m();
        setOutlineProvider(new C10929a());
    }
}
