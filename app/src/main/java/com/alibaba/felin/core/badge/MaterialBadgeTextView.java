package com.alibaba.felin.core.badge;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class MaterialBadgeTextView extends AppCompatTextView {

    /* renamed from: h */
    public int f14524h;

    /* renamed from: i */
    public int f14525i;

    /* renamed from: j */
    public float f14526j;

    /* renamed from: k */
    public float f14527k;

    /* renamed from: l */
    public int f14528l;

    /* renamed from: m */
    public int f14529m;

    /* renamed from: n */
    public int f14530n;

    /* renamed from: o */
    public int f14531o;

    /* renamed from: p */
    public int f14532p;

    /* renamed from: q */
    public boolean f14533q;

    /* renamed from: com.alibaba.felin.core.badge.MaterialBadgeTextView$a */
    public class C4266a extends OvalShape {

        /* renamed from: a */
        public RadialGradient f14534a;

        /* renamed from: b */
        public Paint f14535b = new Paint();

        /* renamed from: c */
        public int f14536c;

        public C4266a(int i11, int i12) {
            MaterialBadgeTextView.this.f14529m = i11;
            this.f14536c = i12;
            int i13 = this.f14536c;
            RadialGradient radialGradient = new RadialGradient(i13 / 2, i13 / 2, MaterialBadgeTextView.this.f14529m, new int[]{1426063360, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f14534a = radialGradient;
            this.f14535b.setShader(radialGradient);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = MaterialBadgeTextView.this.getWidth() / 2;
            float height = MaterialBadgeTextView.this.getHeight() / 2;
            canvas.drawCircle(width, height, (this.f14536c / 2) + MaterialBadgeTextView.this.f14529m, this.f14535b);
            canvas.drawCircle(width, height, this.f14536c / 2, paint);
        }
    }

    /* renamed from: com.alibaba.felin.core.badge.MaterialBadgeTextView$b */
    public class C4267b extends Drawable {

        /* renamed from: a */
        public final Paint f14538a;

        /* renamed from: b */
        public RectF f14539b;

        public C4267b() {
            Paint paint = new Paint();
            this.f14538a = paint;
            paint.setAntiAlias(true);
        }

        /* renamed from: a */
        public Paint m18004a() {
            return this.f14538a;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = this.f14539b;
            float f11 = rectF.bottom;
            float f12 = (float) (f11 * 0.4d);
            float f13 = rectF.right;
            if (f13 < f11) {
                f12 = (float) (f13 * 0.4d);
            }
            if (canvas != null) {
                canvas.drawRoundRect(rectF, f12, f12, this.f14538a);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i11) {
            this.f14538a.setAlpha(i11);
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int i11, int i12, int i13, int i14) {
            super.setBounds(i11, i12, i13, i14);
            RectF rectF = this.f14539b;
            if (rectF == null) {
                this.f14539b = new RectF(i11 + MaterialBadgeTextView.this.f14532p, i12 + MaterialBadgeTextView.this.f14529m + 4, i13 - MaterialBadgeTextView.this.f14532p, (i14 - MaterialBadgeTextView.this.f14529m) - 4);
            } else {
                rectF.set(i11 + MaterialBadgeTextView.this.f14532p, i12 + MaterialBadgeTextView.this.f14529m + 4, i13 - MaterialBadgeTextView.this.f14532p, (i14 - MaterialBadgeTextView.this.f14529m) - 4);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.f14538a.setColorFilter(colorFilter);
        }
    }

    public MaterialBadgeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: t */
    public static int m17999t(Context context, float f11) {
        try {
            f11 *= context.getResources().getDisplayMetrics().density;
        } catch (Exception unused) {
        }
        return (int) (f11 + 0.5f);
    }

    /* renamed from: u */
    private void m18000u(Context context, AttributeSet attributeSet) {
        setGravity(17);
        float f11 = getContext().getResources().getDisplayMetrics().density;
        int i11 = (int) (3.5f * f11);
        this.f14529m = i11;
        this.f14530n = (int) (1.75f * f11);
        this.f14531o = (int) (f11 * 0.0f);
        int i12 = i11 * 2;
        float textSize = getTextSize();
        int iAbs = (int) (Math.abs(textSize - (textSize / 4.0f)) / 2.0f);
        this.f14532p = iAbs;
        int i13 = iAbs + i12;
        setPadding(i13, i12, i13, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64780u3);
        this.f14524h = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64787v3, -1);
        this.f14525i = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64801x3, 0);
        this.f14526j = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64808y3, 0.0f);
        this.f14527k = typedArrayObtainStyledAttributes.getFloat(AbstractC21819l.f64794w3, 1.0f);
        this.f14528l = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64815z3, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        m18001v(i11, i12);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
        String strTrim = charSequence == null ? "" : charSequence.toString().trim();
        if (!this.f14533q || "".equals(strTrim)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        setLayoutParams(layoutParams);
        this.f14533q = false;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f14524h = i11;
        m18001v(getWidth(), getHeight());
    }

    public void setBadgeCount(String str) throws NumberFormatException {
        m18003x(str, false);
    }

    public void setHighLightMode(boolean z11) {
        this.f14533q = true;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int iM17999t = m17999t(getContext(), 8.0f);
        layoutParams.width = iM17999t;
        layoutParams.height = iM17999t;
        if (z11 && (layoutParams instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = m17999t(getContext(), 8.0f);
            layoutParams2.rightMargin = m17999t(getContext(), 8.0f);
        }
        setLayoutParams(layoutParams);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        ViewCompat.m7228Q0(this, 1, shapeDrawable.getPaint());
        shapeDrawable.getPaint().setColor(this.f14524h);
        shapeDrawable.getPaint().setAntiAlias(true);
        setBackground(shapeDrawable);
        setText("");
        setVisibility(0);
    }

    /* renamed from: v */
    public final void m18001v(int i11, int i12) {
        CharSequence text;
        if (i11 <= 0 || i12 <= 0 || (text = getText()) == null) {
            return;
        }
        if (text.length() == 1) {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new C4266a(this.f14529m, Math.max(i11, i12) - (this.f14529m * 2)));
            ViewCompat.m7228Q0(this, 1, shapeDrawable.getPaint());
            shapeDrawable.getPaint().setShadowLayer(this.f14529m, this.f14531o, this.f14530n, 1426063360);
            shapeDrawable.getPaint().setColor(this.f14524h);
            setBackground(shapeDrawable);
            return;
        }
        if (text.length() > 1) {
            C4267b c4267b = new C4267b();
            ViewCompat.m7228Q0(this, 1, c4267b.m18004a());
            c4267b.m18004a().setShadowLayer(this.f14529m, this.f14531o, this.f14530n, 1426063360);
            c4267b.m18004a().setColor(this.f14524h);
            setBackground(c4267b);
        }
    }

    /* renamed from: w */
    public void m18002w(int i11, boolean z11) {
        if (i11 > 0 && i11 <= 99) {
            setText(String.valueOf(i11));
            setVisibility(0);
            return;
        }
        if (i11 > 99) {
            setText("99+");
            setVisibility(0);
        } else if (i11 <= 0) {
            setText("0");
            if (z11) {
                setVisibility(8);
            } else {
                setVisibility(0);
            }
        }
    }

    /* renamed from: x */
    public void m18003x(String str, boolean z11) throws NumberFormatException {
        int i11;
        try {
            i11 = Integer.parseInt(str);
        } catch (Exception unused) {
            i11 = -1;
        }
        if (i11 != -1) {
            m18002w(i11, z11);
        }
    }

    public MaterialBadgeTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18000u(context, attributeSet);
    }

    public void setBadgeCount(int i11) {
        m18002w(i11, true);
    }
}
