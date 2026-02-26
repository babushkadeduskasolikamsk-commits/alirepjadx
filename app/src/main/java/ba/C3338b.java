package ba;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import p620t9.AbstractC21819l;

/* renamed from: ba.b */
/* loaded from: classes4.dex */
public class C3338b extends LinearLayout {

    /* renamed from: a */
    public int f11849a;

    /* renamed from: b */
    public C3339c f11850b;

    public C3338b(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m15092a(Drawable drawable, int i11) {
        if (drawable == this.f11850b.m15096d()) {
            return;
        }
        this.f11849a = 0;
        setWillNotDraw(false);
        this.f11850b.m15097e(drawable);
        this.f11850b.m15098f(i11);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        try {
            super.draw(canvas);
            C3339c c3339c = this.f11850b;
            if (c3339c != null) {
                c3339c.m15094b(canvas);
            }
        } catch (Exception | StackOverflowError unused) {
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        C3339c c3339c = this.f11850b;
        if (c3339c != null) {
            c3339c.m15099g(f11, f12);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3339c c3339c = this.f11850b;
        if (c3339c != null) {
            c3339c.m15095c();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        C3339c c3339c = this.f11850b;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        C3339c c3339c = this.f11850b;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    public void setForeground(int i11) {
        if (i11 == 0 || i11 != this.f11849a) {
            this.f11849a = i11;
            Drawable drawable = i11 != 0 ? getResources().getDrawable(i11, getContext().getTheme()) : null;
            setWillNotDraw(false);
            this.f11850b.m15097e(drawable);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C3339c c3339c = this.f11850b;
        return (c3339c == null ? null : c3339c.m15096d()) == drawable || super.verifyDrawable(drawable);
    }

    public C3338b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11849a = 0;
        this.f11850b = new C3339c(this, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64689h3, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64696i3);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64703j3, 0);
            if (drawable != null) {
                m15092a(drawable, dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
