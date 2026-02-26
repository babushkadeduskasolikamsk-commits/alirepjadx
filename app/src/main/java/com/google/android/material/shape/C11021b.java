package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import g20.AbstractC14696e;
import g20.C14698g;
import g20.InterfaceC14695d;

/* renamed from: com.google.android.material.shape.b */
/* loaded from: classes.dex */
public class C11021b {

    /* renamed from: a */
    public final C11022c[] f34097a = new C11022c[4];

    /* renamed from: b */
    public final Matrix[] f34098b = new Matrix[4];

    /* renamed from: c */
    public final Matrix[] f34099c = new Matrix[4];

    /* renamed from: d */
    public final PointF f34100d = new PointF();

    /* renamed from: e */
    public final Path f34101e = new Path();

    /* renamed from: f */
    public final Path f34102f = new Path();

    /* renamed from: g */
    public final C11022c f34103g = new C11022c();

    /* renamed from: h */
    public final float[] f34104h = new float[2];

    /* renamed from: i */
    public final float[] f34105i = new float[2];

    /* renamed from: j */
    public final Path f34106j = new Path();

    /* renamed from: k */
    public final Path f34107k = new Path();

    /* renamed from: l */
    public boolean f34108l = true;

    /* renamed from: com.google.android.material.shape.b$a */
    public static class a {

        /* renamed from: a */
        public static final C11021b f34109a = new C11021b();
    }

    /* renamed from: com.google.android.material.shape.b$b */
    public interface b {
        /* renamed from: a */
        void mo39490a(C11022c c11022c, Matrix matrix, int i11);

        /* renamed from: b */
        void mo39491b(C11022c c11022c, Matrix matrix, int i11);
    }

    /* renamed from: com.google.android.material.shape.b$c */
    public static final class c {

        /* renamed from: a */
        public final C11020a f34110a;

        /* renamed from: b */
        public final Path f34111b;

        /* renamed from: c */
        public final RectF f34112c;

        /* renamed from: d */
        public final b f34113d;

        /* renamed from: e */
        public final float f34114e;

        public c(C11020a c11020a, float f11, RectF rectF, b bVar, Path path) {
            this.f34113d = bVar;
            this.f34110a = c11020a;
            this.f34114e = f11;
            this.f34112c = rectF;
            this.f34111b = path;
        }
    }

    public C11021b() {
        for (int i11 = 0; i11 < 4; i11++) {
            this.f34097a[i11] = new C11022c();
            this.f34098b[i11] = new Matrix();
            this.f34099c[i11] = new Matrix();
        }
    }

    /* renamed from: k */
    public static C11021b m39554k() {
        return a.f34109a;
    }

    /* renamed from: a */
    public final float m39555a(int i11) {
        return ((i11 + 1) % 4) * 90;
    }

    /* renamed from: b */
    public final void m39556b(c cVar, int i11) {
        this.f34104h[0] = this.f34097a[i11].m39579k();
        this.f34104h[1] = this.f34097a[i11].m39580l();
        this.f34098b[i11].mapPoints(this.f34104h);
        if (i11 == 0) {
            Path path = cVar.f34111b;
            float[] fArr = this.f34104h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f34111b;
            float[] fArr2 = this.f34104h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f34097a[i11].m39572d(this.f34098b[i11], cVar.f34111b);
        b bVar = cVar.f34113d;
        if (bVar != null) {
            bVar.mo39490a(this.f34097a[i11], this.f34098b[i11], i11);
        }
    }

    /* renamed from: c */
    public final void m39557c(c cVar, int i11) {
        int i12 = (i11 + 1) % 4;
        this.f34104h[0] = this.f34097a[i11].m39577i();
        this.f34104h[1] = this.f34097a[i11].m39578j();
        this.f34098b[i11].mapPoints(this.f34104h);
        this.f34105i[0] = this.f34097a[i12].m39579k();
        this.f34105i[1] = this.f34097a[i12].m39580l();
        this.f34098b[i12].mapPoints(this.f34105i);
        float f11 = this.f34104h[0];
        float[] fArr = this.f34105i;
        float fMax = Math.max(((float) Math.hypot(f11 - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float fM39563i = m39563i(cVar.f34112c, i11);
        this.f34103g.m39582n(0.0f, 0.0f);
        C14698g c14698gM39564j = m39564j(i11, cVar.f34110a);
        c14698gM39564j.mo38122c(fMax, fM39563i, cVar.f34114e, this.f34103g);
        this.f34106j.reset();
        this.f34103g.m39572d(this.f34099c[i11], this.f34106j);
        if (this.f34108l && (c14698gM39564j.mo51795a() || m39565l(this.f34106j, i11) || m39565l(this.f34106j, i12))) {
            Path path = this.f34106j;
            path.op(path, this.f34102f, Path.Op.DIFFERENCE);
            this.f34104h[0] = this.f34103g.m39579k();
            this.f34104h[1] = this.f34103g.m39580l();
            this.f34099c[i11].mapPoints(this.f34104h);
            Path path2 = this.f34101e;
            float[] fArr2 = this.f34104h;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.f34103g.m39572d(this.f34099c[i11], this.f34101e);
        } else {
            this.f34103g.m39572d(this.f34099c[i11], cVar.f34111b);
        }
        b bVar = cVar.f34113d;
        if (bVar != null) {
            bVar.mo39491b(this.f34103g, this.f34099c[i11], i11);
        }
    }

    /* renamed from: d */
    public void m39558d(C11020a c11020a, float f11, RectF rectF, Path path) {
        m39559e(c11020a, f11, rectF, null, path);
    }

    /* renamed from: e */
    public void m39559e(C11020a c11020a, float f11, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f34101e.rewind();
        this.f34102f.rewind();
        this.f34102f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(c11020a, f11, rectF, bVar, path);
        for (int i11 = 0; i11 < 4; i11++) {
            m39566m(cVar, i11);
            m39568o(i11);
        }
        for (int i12 = 0; i12 < 4; i12++) {
            m39556b(cVar, i12);
            m39557c(cVar, i12);
        }
        path.close();
        this.f34101e.close();
        if (this.f34101e.isEmpty()) {
            return;
        }
        path.op(this.f34101e, Path.Op.UNION);
    }

    /* renamed from: f */
    public final void m39560f(int i11, RectF rectF, PointF pointF) {
        if (i11 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i11 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i11 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    /* renamed from: g */
    public final InterfaceC14695d m39561g(int i11, C11020a c11020a) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? c11020a.m39512t() : c11020a.m39510r() : c11020a.m39503j() : c11020a.m39505l();
    }

    /* renamed from: h */
    public final AbstractC14696e m39562h(int i11, C11020a c11020a) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? c11020a.m39511s() : c11020a.m39509q() : c11020a.m39502i() : c11020a.m39504k();
    }

    /* renamed from: i */
    public final float m39563i(RectF rectF, int i11) {
        float[] fArr = this.f34104h;
        C11022c c11022c = this.f34097a[i11];
        fArr[0] = c11022c.f34117c;
        fArr[1] = c11022c.f34118d;
        this.f34098b[i11].mapPoints(fArr);
        return (i11 == 1 || i11 == 3) ? Math.abs(rectF.centerX() - this.f34104h[0]) : Math.abs(rectF.centerY() - this.f34104h[1]);
    }

    /* renamed from: j */
    public final C14698g m39564j(int i11, C11020a c11020a) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? c11020a.m39507o() : c11020a.m39508p() : c11020a.m39506n() : c11020a.m39501h();
    }

    /* renamed from: l */
    public final boolean m39565l(Path path, int i11) {
        this.f34107k.reset();
        this.f34097a[i11].m39572d(this.f34098b[i11], this.f34107k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f34107k.computeBounds(rectF, true);
        path.op(this.f34107k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* renamed from: m */
    public final void m39566m(c cVar, int i11) {
        m39562h(i11, cVar.f34110a).m51794b(this.f34097a[i11], 90.0f, cVar.f34114e, cVar.f34112c, m39561g(i11, cVar.f34110a));
        float fM39555a = m39555a(i11);
        this.f34098b[i11].reset();
        m39560f(i11, cVar.f34112c, this.f34100d);
        Matrix matrix = this.f34098b[i11];
        PointF pointF = this.f34100d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f34098b[i11].preRotate(fM39555a);
    }

    /* renamed from: n */
    public void m39567n(boolean z11) {
        this.f34108l = z11;
    }

    /* renamed from: o */
    public final void m39568o(int i11) {
        this.f34104h[0] = this.f34097a[i11].m39577i();
        this.f34104h[1] = this.f34097a[i11].m39578j();
        this.f34098b[i11].mapPoints(this.f34104h);
        float fM39555a = m39555a(i11);
        this.f34099c[i11].reset();
        Matrix matrix = this.f34099c[i11];
        float[] fArr = this.f34104h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f34099c[i11].preRotate(fM39555a);
    }
}
