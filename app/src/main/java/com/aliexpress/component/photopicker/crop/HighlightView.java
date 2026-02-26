package com.aliexpress.component.photopicker.crop;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.View;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.UCExtension;

/* loaded from: classes4.dex */
public class HighlightView {

    /* renamed from: a */
    public RectF f24319a;

    /* renamed from: b */
    public Rect f24320b;

    /* renamed from: c */
    public Matrix f24321c;

    /* renamed from: d */
    public RectF f24322d;

    /* renamed from: i */
    public View f24327i;

    /* renamed from: j */
    public boolean f24328j;

    /* renamed from: k */
    public boolean f24329k;

    /* renamed from: l */
    public int f24330l;

    /* renamed from: p */
    public boolean f24334p;

    /* renamed from: q */
    public float f24335q;

    /* renamed from: r */
    public float f24336r;

    /* renamed from: s */
    public float f24337s;

    /* renamed from: t */
    public boolean f24338t;

    /* renamed from: u */
    public int f24339u;

    /* renamed from: v */
    public int f24340v;

    /* renamed from: e */
    public final Paint f24323e = new Paint();

    /* renamed from: f */
    public final Paint f24324f = new Paint();

    /* renamed from: g */
    public final Paint f24325g = new Paint();

    /* renamed from: h */
    public final Paint f24326h = new Paint();

    /* renamed from: m */
    public HandleDrawMode f24331m = HandleDrawMode.Rect;

    /* renamed from: n */
    public ModifyMode f24332n = ModifyMode.None;

    /* renamed from: o */
    public HandleMode f24333o = HandleMode.Changing;

    public enum HandleDrawMode {
        Rect,
        Circle
    }

    public enum HandleMode {
        Changing,
        Always,
        Never
    }

    public enum ModifyMode {
        None,
        Move,
        Grow
    }

    public HighlightView(View view) {
        this.f24327i = view;
        m29729m(view.getContext());
    }

    /* renamed from: a */
    public final Rect m29717a() {
        RectF rectF = this.f24319a;
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        this.f24321c.mapRect(rectF2);
        return new Rect(Math.round(rectF2.left), Math.round(rectF2.top), Math.round(rectF2.right), Math.round(rectF2.bottom));
    }

    /* renamed from: b */
    public final float m29718b(float f11) {
        return f11 * this.f24327i.getResources().getDisplayMetrics().density;
    }

    /* renamed from: c */
    public void m29719c(Canvas canvas) {
        canvas.save();
        Path path = new Path();
        this.f24324f.setStrokeWidth(this.f24337s);
        if (!m29728l()) {
            this.f24324f.setColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
            canvas.drawRect(this.f24320b, this.f24324f);
            return;
        }
        Rect rect = new Rect();
        this.f24327i.getDrawingRect(rect);
        path.addRect(new RectF(this.f24320b), Path.Direction.CW);
        this.f24324f.setColor(this.f24330l);
        if (m29731o(canvas)) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawRect(rect, this.f24323e);
        } else {
            m29722f(canvas);
        }
        canvas.restore();
        canvas.drawPath(path, this.f24324f);
        if (this.f24328j) {
            m29723g(canvas);
        }
        if (this.f24329k) {
            m29720d(canvas);
        }
        HandleMode handleMode = this.f24333o;
        if (handleMode == HandleMode.Always || (handleMode == HandleMode.Changing && this.f24332n == ModifyMode.Grow)) {
            m29721e(canvas);
        }
    }

    /* renamed from: d */
    public final void m29720d(Canvas canvas) {
        this.f24324f.setStrokeWidth(1.0f);
        canvas.drawOval(new RectF(this.f24320b), this.f24324f);
    }

    /* renamed from: e */
    public final void m29721e(Canvas canvas) {
        if (this.f24331m == HandleDrawMode.Circle) {
            this.f24326h.setStyle(Paint.Style.FILL);
            Rect rect = this.f24320b;
            int i11 = rect.left;
            int i12 = ((rect.right - i11) / 2) + i11;
            int i13 = rect.top;
            int i14 = i13 + ((rect.bottom - i13) / 2);
            float f11 = i11;
            float f12 = i14;
            canvas.drawCircle(f11, f12, this.f24336r, this.f24326h);
            float f13 = i12;
            canvas.drawCircle(f13, this.f24320b.top, this.f24336r, this.f24326h);
            canvas.drawCircle(this.f24320b.right, f12, this.f24336r, this.f24326h);
            canvas.drawCircle(f13, this.f24320b.bottom, this.f24336r, this.f24326h);
            return;
        }
        this.f24326h.setStyle(Paint.Style.STROKE);
        this.f24326h.setStrokeWidth(this.f24339u);
        int i15 = this.f24339u / 2;
        Rect rect2 = this.f24320b;
        int i16 = rect2.left;
        canvas.drawLine(i16 + i15, rect2.top, i16 + i15, r1 + this.f24340v, this.f24326h);
        Rect rect3 = this.f24320b;
        int i17 = rect3.left;
        int i18 = rect3.top;
        canvas.drawLine(i17, i18 + i15, i17 + this.f24340v, i18 + i15, this.f24326h);
        Rect rect4 = this.f24320b;
        int i19 = rect4.right;
        int i21 = rect4.top;
        canvas.drawLine(i19, i21 + i15, i19 - this.f24340v, i21 + i15, this.f24326h);
        Rect rect5 = this.f24320b;
        int i22 = rect5.right;
        canvas.drawLine(i22 - i15, rect5.top, i22 - i15, r0 + this.f24340v, this.f24326h);
        Rect rect6 = this.f24320b;
        int i23 = rect6.left;
        canvas.drawLine(i23 + i15, rect6.bottom, i23 + i15, r0 - this.f24340v, this.f24326h);
        Rect rect7 = this.f24320b;
        int i24 = rect7.left;
        int i25 = rect7.bottom;
        canvas.drawLine(i24, i25 - i15, i24 + this.f24340v, i25 - i15, this.f24326h);
        Rect rect8 = this.f24320b;
        int i26 = rect8.right;
        canvas.drawLine(i26 - i15, rect8.bottom, i26 - i15, r0 - this.f24340v, this.f24326h);
        Rect rect9 = this.f24320b;
        int i27 = rect9.right;
        int i28 = rect9.bottom;
        canvas.drawLine(i27, i28 - i15, i27 - this.f24340v, i28 - i15, this.f24326h);
    }

    /* renamed from: f */
    public final void m29722f(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), this.f24320b.top, this.f24323e);
        canvas.drawRect(0.0f, this.f24320b.bottom, canvas.getWidth(), canvas.getHeight(), this.f24323e);
        Rect rect = this.f24320b;
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom, this.f24323e);
        Rect rect2 = this.f24320b;
        canvas.drawRect(rect2.right, rect2.top, canvas.getWidth(), this.f24320b.bottom, this.f24323e);
    }

    /* renamed from: g */
    public final void m29723g(Canvas canvas) {
        this.f24325g.setStrokeWidth(m29718b(1.0f));
        Rect rect = this.f24320b;
        int i11 = rect.right;
        int i12 = rect.left;
        float f11 = (i11 - i12) / 3;
        int i13 = rect.bottom;
        int i14 = rect.top;
        float f12 = (i13 - i14) / 3;
        canvas.drawLine(i12 + f11, i14, i12 + f11, i13, this.f24325g);
        int i15 = this.f24320b.left;
        float f13 = f11 * 2.0f;
        canvas.drawLine(i15 + f13, r1.top, i15 + f13, r1.bottom, this.f24325g);
        Rect rect2 = this.f24320b;
        float f14 = rect2.left;
        int i16 = rect2.top;
        canvas.drawLine(f14, i16 + f12, rect2.right, i16 + f12, this.f24325g);
        Rect rect3 = this.f24320b;
        float f15 = rect3.left;
        int i17 = rect3.top;
        float f16 = f12 * 2.0f;
        canvas.drawLine(f15, i17 + f16, rect3.right, i17 + f16, this.f24325g);
    }

    /* renamed from: h */
    public int m29724h(float f11, float f12) {
        Rect rectM29717a = m29717a();
        float fM29718b = m29718b(15.0f);
        boolean z11 = false;
        boolean z12 = f12 >= ((float) rectM29717a.top) - fM29718b && f12 < ((float) rectM29717a.bottom) + fM29718b;
        int i11 = rectM29717a.left;
        if (f11 >= i11 - fM29718b && f11 < rectM29717a.right + fM29718b) {
            z11 = true;
        }
        int i12 = (Math.abs(((float) i11) - f11) >= fM29718b || !z12) ? 1 : 3;
        if (Math.abs(rectM29717a.right - f11) < fM29718b && z12) {
            i12 |= 4;
        }
        if (Math.abs(rectM29717a.top - f12) < fM29718b && z11) {
            i12 |= 8;
        }
        if (Math.abs(rectM29717a.bottom - f12) < fM29718b && z11) {
            i12 |= 16;
        }
        if (i12 == 1 && rectM29717a.contains((int) f11, (int) f12)) {
            return 32;
        }
        return i12;
    }

    /* renamed from: i */
    public Rect m29725i(float f11) {
        RectF rectF = this.f24319a;
        return new Rect((int) (rectF.left * f11), (int) (rectF.top * f11), (int) (rectF.right * f11), (int) (rectF.bottom * f11));
    }

    /* renamed from: j */
    public void m29726j(float f11, float f12) {
        if (this.f24334p) {
            if (f11 != 0.0f) {
                f12 = f11 / this.f24335q;
            } else if (f12 != 0.0f) {
                f11 = this.f24335q * f12;
            }
        }
        RectF rectF = new RectF(this.f24319a);
        if (f11 > 0.0f && rectF.width() + (f11 * 2.0f) > this.f24322d.width()) {
            f11 = (this.f24322d.width() - rectF.width()) / 2.0f;
            if (this.f24334p) {
                f12 = f11 / this.f24335q;
            }
        }
        if (f12 > 0.0f && rectF.height() + (f12 * 2.0f) > this.f24322d.height()) {
            f12 = (this.f24322d.height() - rectF.height()) / 2.0f;
            if (this.f24334p) {
                f11 = this.f24335q * f12;
            }
        }
        rectF.inset(-f11, -f12);
        if (rectF.width() < 25.0f) {
            rectF.inset((-(25.0f - rectF.width())) / 2.0f, 0.0f);
        }
        float f13 = this.f24334p ? 25.0f / this.f24335q : 25.0f;
        if (rectF.height() < f13) {
            rectF.inset(0.0f, (-(f13 - rectF.height())) / 2.0f);
        }
        float f14 = rectF.left;
        RectF rectF2 = this.f24322d;
        float f15 = rectF2.left;
        if (f14 < f15) {
            rectF.offset(f15 - f14, 0.0f);
        } else {
            float f16 = rectF.right;
            float f17 = rectF2.right;
            if (f16 > f17) {
                rectF.offset(-(f16 - f17), 0.0f);
            }
        }
        float f18 = rectF.top;
        RectF rectF3 = this.f24322d;
        float f19 = rectF3.top;
        if (f18 < f19) {
            rectF.offset(0.0f, f19 - f18);
        } else {
            float f21 = rectF.bottom;
            float f22 = rectF3.bottom;
            if (f21 > f22) {
                rectF.offset(0.0f, -(f21 - f22));
            }
        }
        this.f24319a.set(rectF);
        this.f24320b = m29717a();
        this.f24327i.invalidate();
    }

    /* renamed from: k */
    public void m29727k(int i11, float f11, float f12) {
        Rect rectM29717a = m29717a();
        if (i11 == 32) {
            m29732p(f11 * (this.f24319a.width() / rectM29717a.width()), f12 * (this.f24319a.height() / rectM29717a.height()));
            return;
        }
        if ((i11 & 6) == 0) {
            f11 = 0.0f;
        }
        if ((i11 & 24) == 0) {
            f12 = 0.0f;
        }
        float fWidth = f11 * (this.f24319a.width() / rectM29717a.width());
        float fHeight = f12 * (this.f24319a.height() / rectM29717a.height());
        if (this.f24334p) {
            m29726j(((i11 & 2) != 0 ? -1 : 1) * fWidth, ((i11 & 8) != 0 ? -1 : 1) * fHeight);
        } else {
            m29733q(((i11 & 2) != 0 ? 1 : 0) * fWidth, ((i11 & 8) != 0 ? 1 : 0) * fHeight, ((i11 & 4) != 0 ? 1 : 0) * fWidth, ((i11 & 16) == 0 ? 0 : 1) * fHeight);
        }
    }

    /* renamed from: l */
    public boolean m29728l() {
        return this.f24338t;
    }

    /* renamed from: m */
    public final void m29729m(Context context) {
        this.f24328j = true;
        this.f24329k = false;
        this.f24330l = -1;
        this.f24333o = HandleMode.Always;
        this.f24339u = (int) m29718b(4.0f);
        this.f24340v = (int) m29718b(20.0f);
    }

    /* renamed from: n */
    public void m29730n() {
        this.f24320b = m29717a();
    }

    /* renamed from: o */
    public final boolean m29731o(Canvas canvas) {
        return true;
    }

    /* renamed from: p */
    public void m29732p(float f11, float f12) {
        Rect rect = new Rect(this.f24320b);
        this.f24319a.offset(f11, f12);
        RectF rectF = this.f24319a;
        rectF.offset(Math.max(0.0f, this.f24322d.left - rectF.left), Math.max(0.0f, this.f24322d.top - this.f24319a.top));
        RectF rectF2 = this.f24319a;
        rectF2.offset(Math.min(0.0f, this.f24322d.right - rectF2.right), Math.min(0.0f, this.f24322d.bottom - this.f24319a.bottom));
        Rect rectM29717a = m29717a();
        this.f24320b = rectM29717a;
        rect.union(rectM29717a);
        float f13 = this.f24336r;
        rect.inset(-((int) f13), -((int) f13));
        this.f24327i.invalidate(rect);
    }

    /* renamed from: q */
    public void m29733q(float f11, float f12, float f13, float f14) {
        RectF rectF = new RectF(this.f24319a);
        float f15 = rectF.left + f11;
        rectF.left = f15;
        rectF.top += f12;
        float f16 = rectF.right + f13;
        rectF.right = f16;
        rectF.bottom += f14;
        if (f15 + (this.f24340v * 2) > f16) {
            if (Math.abs(f11) > 0.0f) {
                rectF.left = rectF.right - (this.f24340v * 2);
            } else {
                rectF.right = rectF.left + (this.f24340v * 2);
            }
        }
        if (rectF.top + (this.f24340v * 2) > rectF.bottom) {
            if (Math.abs(f12) > 0.0f) {
                rectF.top = rectF.bottom - (this.f24340v * 2);
            } else {
                rectF.bottom = rectF.top + (this.f24340v * 2);
            }
        }
        float f17 = rectF.left;
        RectF rectF2 = this.f24322d;
        float f18 = rectF2.left;
        if (f17 < f18) {
            rectF.left = f18;
        } else {
            float f19 = rectF.right;
            float f21 = rectF2.right;
            if (f19 > f21) {
                rectF.right = f21;
            }
        }
        float f22 = rectF.top;
        float f23 = rectF2.top;
        if (f22 < f23) {
            rectF.top = f23;
        } else {
            float f24 = rectF.bottom;
            float f25 = rectF2.bottom;
            if (f24 > f25) {
                rectF.bottom = f25;
            }
        }
        this.f24319a.set(rectF);
        this.f24320b = m29717a();
        this.f24327i.invalidate();
    }

    /* renamed from: r */
    public void m29734r(boolean z11) {
        this.f24338t = z11;
    }

    /* renamed from: s */
    public void m29735s(ModifyMode modifyMode) {
        if (modifyMode != this.f24332n) {
            this.f24332n = modifyMode;
            this.f24327i.invalidate();
        }
    }

    /* renamed from: t */
    public void m29736t(Matrix matrix, Rect rect, RectF rectF, boolean z11) {
        this.f24321c = new Matrix(matrix);
        this.f24319a = rectF;
        this.f24322d = new RectF(rect);
        this.f24334p = z11;
        this.f24335q = this.f24319a.width() / this.f24319a.height();
        this.f24320b = m29717a();
        this.f24323e.setARGB(SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, 0, 0, 0);
        this.f24324f.setStyle(Paint.Style.STROKE);
        this.f24324f.setAntiAlias(true);
        this.f24337s = m29718b(2.0f);
        this.f24326h.setColor(this.f24330l);
        this.f24326h.setAntiAlias(true);
        this.f24336r = m29718b(6.0f);
        this.f24325g.setColor(this.f24330l);
        this.f24325g.setAlpha(150);
        this.f24325g.setAntiAlias(true);
        this.f24332n = ModifyMode.None;
    }
}
