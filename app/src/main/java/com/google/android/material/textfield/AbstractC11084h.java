package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;

/* renamed from: com.google.android.material.textfield.h */
/* loaded from: classes5.dex */
public abstract class AbstractC11084h extends MaterialShapeDrawable {

    /* renamed from: y */
    public b f34563y;

    /* renamed from: com.google.android.material.textfield.h$c */
    public static class c extends AbstractC11084h {
        public c(b bVar) {
            super(bVar);
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable
        /* renamed from: r */
        public void mo39481r(Canvas canvas) {
            if (this.f34563y.f34564w.isEmpty()) {
                super.mo39481r(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f34563y.f34564w);
            } else {
                canvas.clipRect(this.f34563y.f34564w, Region.Op.DIFFERENCE);
            }
            super.mo39481r(canvas);
            canvas.restore();
        }
    }

    /* renamed from: K */
    public static AbstractC11084h m40102K(C11020a c11020a) {
        if (c11020a == null) {
            c11020a = new C11020a();
        }
        return m40103L(new b(c11020a, new RectF()));
    }

    /* renamed from: L */
    public static AbstractC11084h m40103L(b bVar) {
        return new c(bVar);
    }

    /* renamed from: M */
    public boolean m40104M() {
        return !this.f34563y.f34564w.isEmpty();
    }

    /* renamed from: N */
    public void m40105N() {
        m40106O(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: O */
    public void m40106O(float f11, float f12, float f13, float f14) {
        if (f11 == this.f34563y.f34564w.left && f12 == this.f34563y.f34564w.top && f13 == this.f34563y.f34564w.right && f14 == this.f34563y.f34564w.bottom) {
            return;
        }
        this.f34563y.f34564w.set(f11, f12, f13, f14);
        invalidateSelf();
    }

    /* renamed from: P */
    public void m40107P(RectF rectF) {
        m40106O(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f34563y = new b(this.f34563y);
        return this;
    }

    /* renamed from: com.google.android.material.textfield.h$b */
    public static final class b extends MaterialShapeDrawable.C11019c {

        /* renamed from: w */
        public final RectF f34564w;

        @Override // com.google.android.material.shape.MaterialShapeDrawable.C11019c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AbstractC11084h abstractC11084hM40103L = AbstractC11084h.m40103L(this);
            abstractC11084hM40103L.invalidateSelf();
            return abstractC11084hM40103L;
        }

        public b(C11020a c11020a, RectF rectF) {
            super(c11020a, null);
            this.f34564w = rectF;
        }

        public b(b bVar) {
            super(bVar);
            this.f34564w = bVar.f34564w;
        }
    }

    public AbstractC11084h(b bVar) {
        super(bVar);
        this.f34563y = bVar;
    }
}
