package ba;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: ba.a */
/* loaded from: classes4.dex */
public class C3337a extends ImageView {

    /* renamed from: a */
    public int f11847a;

    /* renamed from: b */
    public C3339c f11848b;

    public C3337a(Context context) {
        super(context);
        this.f11847a = 0;
        this.f11848b = new C3339c(this, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        C3339c c3339c = this.f11848b;
        if (c3339c != null) {
            c3339c.m15099g(f11, f12);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3339c c3339c = this.f11848b;
        if (c3339c != null) {
            c3339c.m15095c();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C3339c c3339c = this.f11848b;
        if (c3339c != null) {
            c3339c.m15094b(canvas);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        C3339c c3339c = this.f11848b;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        C3339c c3339c = this.f11848b;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    public void setForeground(int i11) {
        if (i11 == 0 || i11 != this.f11847a) {
            this.f11847a = i11;
            this.f11848b.m15097e(i11 != 0 ? getResources().getDrawable(i11, getContext().getTheme()) : null);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C3339c c3339c = this.f11848b;
        return (c3339c == null ? null : c3339c.m15096d()) == drawable || super.verifyDrawable(drawable);
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        if (drawable == this.f11848b.m15096d()) {
            return;
        }
        this.f11847a = 0;
        this.f11848b.m15097e(drawable);
    }
}
