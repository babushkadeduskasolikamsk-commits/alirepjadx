package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import f20.C14405a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.material.shape.c */
/* loaded from: classes.dex */
public class C11022c {

    /* renamed from: a */
    public float f34115a;

    /* renamed from: b */
    public float f34116b;

    /* renamed from: c */
    public float f34117c;

    /* renamed from: d */
    public float f34118d;

    /* renamed from: e */
    public float f34119e;

    /* renamed from: f */
    public float f34120f;

    /* renamed from: g */
    public final List f34121g = new ArrayList();

    /* renamed from: h */
    public final List f34122h = new ArrayList();

    /* renamed from: i */
    public boolean f34123i;

    /* renamed from: com.google.android.material.shape.c$a */
    public class a extends g {

        /* renamed from: c */
        public final /* synthetic */ List f34124c;

        /* renamed from: d */
        public final /* synthetic */ Matrix f34125d;

        public a(List list, Matrix matrix) {
            this.f34124c = list;
            this.f34125d = matrix;
        }

        @Override // com.google.android.material.shape.C11022c.g
        /* renamed from: a */
        public void mo39590a(Matrix matrix, C14405a c14405a, int i11, Canvas canvas) {
            Iterator it = this.f34124c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).mo39590a(this.f34125d, c14405a, i11, canvas);
            }
        }
    }

    /* renamed from: com.google.android.material.shape.c$b */
    public static class b extends g {

        /* renamed from: c */
        public final d f34127c;

        public b(d dVar) {
            this.f34127c = dVar;
        }

        @Override // com.google.android.material.shape.C11022c.g
        /* renamed from: a */
        public void mo39590a(Matrix matrix, C14405a c14405a, int i11, Canvas canvas) {
            c14405a.m50774a(canvas, matrix, new RectF(this.f34127c.m39602k(), this.f34127c.m39606o(), this.f34127c.m39603l(), this.f34127c.m39601j()), i11, this.f34127c.m39604m(), this.f34127c.m39605n());
        }
    }

    /* renamed from: com.google.android.material.shape.c$c */
    public static class c extends g {

        /* renamed from: c */
        public final e f34128c;

        /* renamed from: d */
        public final float f34129d;

        /* renamed from: e */
        public final float f34130e;

        public c(e eVar, float f11, float f12) {
            this.f34128c = eVar;
            this.f34129d = f11;
            this.f34130e = f12;
        }

        @Override // com.google.android.material.shape.C11022c.g
        /* renamed from: a */
        public void mo39590a(Matrix matrix, C14405a c14405a, int i11, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f34128c.f34139c - this.f34130e, this.f34128c.f34138b - this.f34129d), 0.0f);
            this.f34142a.set(matrix);
            this.f34142a.preTranslate(this.f34129d, this.f34130e);
            this.f34142a.preRotate(m39591c());
            c14405a.m50775b(canvas, this.f34142a, rectF, i11);
        }

        /* renamed from: c */
        public float m39591c() {
            return (float) Math.toDegrees(Math.atan((this.f34128c.f34139c - this.f34130e) / (this.f34128c.f34138b - this.f34129d)));
        }
    }

    /* renamed from: com.google.android.material.shape.c$d */
    public static class d extends f {

        /* renamed from: h */
        public static final RectF f34131h = new RectF();

        /* renamed from: b */
        public float f34132b;

        /* renamed from: c */
        public float f34133c;

        /* renamed from: d */
        public float f34134d;

        /* renamed from: e */
        public float f34135e;

        /* renamed from: f */
        public float f34136f;

        /* renamed from: g */
        public float f34137g;

        public d(float f11, float f12, float f13, float f14) {
            m39608q(f11);
            m39612u(f12);
            m39609r(f13);
            m39607p(f14);
        }

        @Override // com.google.android.material.shape.C11022c.f
        /* renamed from: a */
        public void mo39600a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f34140a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f34131h;
            rectF.set(m39602k(), m39606o(), m39603l(), m39601j());
            path.arcTo(rectF, m39604m(), m39605n(), false);
            path.transform(matrix);
        }

        /* renamed from: j */
        public final float m39601j() {
            return this.f34135e;
        }

        /* renamed from: k */
        public final float m39602k() {
            return this.f34132b;
        }

        /* renamed from: l */
        public final float m39603l() {
            return this.f34134d;
        }

        /* renamed from: m */
        public final float m39604m() {
            return this.f34136f;
        }

        /* renamed from: n */
        public final float m39605n() {
            return this.f34137g;
        }

        /* renamed from: o */
        public final float m39606o() {
            return this.f34133c;
        }

        /* renamed from: p */
        public final void m39607p(float f11) {
            this.f34135e = f11;
        }

        /* renamed from: q */
        public final void m39608q(float f11) {
            this.f34132b = f11;
        }

        /* renamed from: r */
        public final void m39609r(float f11) {
            this.f34134d = f11;
        }

        /* renamed from: s */
        public final void m39610s(float f11) {
            this.f34136f = f11;
        }

        /* renamed from: t */
        public final void m39611t(float f11) {
            this.f34137g = f11;
        }

        /* renamed from: u */
        public final void m39612u(float f11) {
            this.f34133c = f11;
        }
    }

    /* renamed from: com.google.android.material.shape.c$e */
    public static class e extends f {

        /* renamed from: b */
        public float f34138b;

        /* renamed from: c */
        public float f34139c;

        @Override // com.google.android.material.shape.C11022c.f
        /* renamed from: a */
        public void mo39600a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f34140a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f34138b, this.f34139c);
            path.transform(matrix);
        }
    }

    /* renamed from: com.google.android.material.shape.c$f */
    public static abstract class f {

        /* renamed from: a */
        public final Matrix f34140a = new Matrix();

        /* renamed from: a */
        public abstract void mo39600a(Matrix matrix, Path path);
    }

    /* renamed from: com.google.android.material.shape.c$g */
    public static abstract class g {

        /* renamed from: b */
        public static final Matrix f34141b = new Matrix();

        /* renamed from: a */
        public final Matrix f34142a = new Matrix();

        /* renamed from: a */
        public abstract void mo39590a(Matrix matrix, C14405a c14405a, int i11, Canvas canvas);

        /* renamed from: b */
        public final void m39617b(C14405a c14405a, int i11, Canvas canvas) {
            mo39590a(f34141b, c14405a, i11, canvas);
        }
    }

    public C11022c() {
        m39582n(0.0f, 0.0f);
    }

    /* renamed from: a */
    public void m39569a(float f11, float f12, float f13, float f14, float f15, float f16) {
        d dVar = new d(f11, f12, f13, f14);
        dVar.m39610s(f15);
        dVar.m39611t(f16);
        this.f34121g.add(dVar);
        b bVar = new b(dVar);
        float f17 = f15 + f16;
        boolean z11 = f16 < 0.0f;
        if (z11) {
            f15 = (f15 + 180.0f) % 360.0f;
        }
        m39571c(bVar, f15, z11 ? (180.0f + f17) % 360.0f : f17);
        double d11 = f17;
        m39586r(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.cos(Math.toRadians(d11)))));
        m39587s(((f12 + f14) * 0.5f) + (((f14 - f12) / 2.0f) * ((float) Math.sin(Math.toRadians(d11)))));
    }

    /* renamed from: b */
    public final void m39570b(float f11) {
        if (m39575g() == f11) {
            return;
        }
        float fM39575g = ((f11 - m39575g()) + 360.0f) % 360.0f;
        if (fM39575g > 180.0f) {
            return;
        }
        d dVar = new d(m39577i(), m39578j(), m39577i(), m39578j());
        dVar.m39610s(m39575g());
        dVar.m39611t(fM39575g);
        this.f34122h.add(new b(dVar));
        m39584p(f11);
    }

    /* renamed from: c */
    public final void m39571c(g gVar, float f11, float f12) {
        m39570b(f11);
        this.f34122h.add(gVar);
        m39584p(f12);
    }

    /* renamed from: d */
    public void m39572d(Matrix matrix, Path path) {
        int size = this.f34121g.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((f) this.f34121g.get(i11)).mo39600a(matrix, path);
        }
    }

    /* renamed from: e */
    public boolean m39573e() {
        return this.f34123i;
    }

    /* renamed from: f */
    public g m39574f(Matrix matrix) {
        m39570b(m39576h());
        return new a(new ArrayList(this.f34122h), new Matrix(matrix));
    }

    /* renamed from: g */
    public final float m39575g() {
        return this.f34119e;
    }

    /* renamed from: h */
    public final float m39576h() {
        return this.f34120f;
    }

    /* renamed from: i */
    public float m39577i() {
        return this.f34117c;
    }

    /* renamed from: j */
    public float m39578j() {
        return this.f34118d;
    }

    /* renamed from: k */
    public float m39579k() {
        return this.f34115a;
    }

    /* renamed from: l */
    public float m39580l() {
        return this.f34116b;
    }

    /* renamed from: m */
    public void m39581m(float f11, float f12) {
        e eVar = new e();
        eVar.f34138b = f11;
        eVar.f34139c = f12;
        this.f34121g.add(eVar);
        c cVar = new c(eVar, m39577i(), m39578j());
        m39571c(cVar, cVar.m39591c() + 270.0f, cVar.m39591c() + 270.0f);
        m39586r(f11);
        m39587s(f12);
    }

    /* renamed from: n */
    public void m39582n(float f11, float f12) {
        m39583o(f11, f12, 270.0f, 0.0f);
    }

    /* renamed from: o */
    public void m39583o(float f11, float f12, float f13, float f14) {
        m39588t(f11);
        m39589u(f12);
        m39586r(f11);
        m39587s(f12);
        m39584p(f13);
        m39585q((f13 + f14) % 360.0f);
        this.f34121g.clear();
        this.f34122h.clear();
        this.f34123i = false;
    }

    /* renamed from: p */
    public final void m39584p(float f11) {
        this.f34119e = f11;
    }

    /* renamed from: q */
    public final void m39585q(float f11) {
        this.f34120f = f11;
    }

    /* renamed from: r */
    public final void m39586r(float f11) {
        this.f34117c = f11;
    }

    /* renamed from: s */
    public final void m39587s(float f11) {
        this.f34118d = f11;
    }

    /* renamed from: t */
    public final void m39588t(float f11) {
        this.f34115a = f11;
    }

    /* renamed from: u */
    public final void m39589u(float f11) {
        this.f34116b = f11;
    }
}
