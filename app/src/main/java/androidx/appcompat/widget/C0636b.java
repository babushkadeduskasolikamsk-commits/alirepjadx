package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* renamed from: androidx.appcompat.widget.b */
/* loaded from: classes3.dex */
public class C0636b extends Drawable {

    /* renamed from: a */
    public final ActionBarContainer f2309a;

    /* renamed from: androidx.appcompat.widget.b$a */
    public static class a {
        /* renamed from: a */
        public static void m2173a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public C0636b(ActionBarContainer actionBarContainer) {
        this.f2309a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f2309a;
        if (actionBarContainer.f1812h) {
            Drawable drawable = actionBarContainer.f1811g;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f1809e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f2309a;
        Drawable drawable3 = actionBarContainer2.f1810f;
        if (drawable3 == null || !actionBarContainer2.f1813i) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f2309a;
        if (actionBarContainer.f1812h) {
            if (actionBarContainer.f1811g != null) {
                a.m2173a(actionBarContainer.f1809e, outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f1809e;
            if (drawable != null) {
                a.m2173a(drawable, outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
