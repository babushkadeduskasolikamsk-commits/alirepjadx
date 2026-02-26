package p263ha;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: ha.a */
/* loaded from: classes4.dex */
public final class C15074a extends Animation {

    /* renamed from: q */
    public static final boolean f44615q;

    /* renamed from: r */
    public static final WeakHashMap f44616r;

    /* renamed from: a */
    public final WeakReference f44617a;

    /* renamed from: c */
    public boolean f44619c;

    /* renamed from: e */
    public float f44621e;

    /* renamed from: f */
    public float f44622f;

    /* renamed from: g */
    public float f44623g;

    /* renamed from: h */
    public float f44624h;

    /* renamed from: i */
    public float f44625i;

    /* renamed from: l */
    public float f44628l;

    /* renamed from: m */
    public float f44629m;

    /* renamed from: b */
    public final Camera f44618b = new Camera();

    /* renamed from: d */
    public float f44620d = 1.0f;

    /* renamed from: j */
    public float f44626j = 1.0f;

    /* renamed from: k */
    public float f44627k = 1.0f;

    /* renamed from: n */
    public final RectF f44630n = new RectF();

    /* renamed from: o */
    public final RectF f44631o = new RectF();

    /* renamed from: p */
    public final Matrix f44632p = new Matrix();

    static {
        f44615q = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f44616r = new WeakHashMap();
    }

    public C15074a(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f44617a = new WeakReference(view);
    }

    /* renamed from: h */
    public static C15074a m52658h(View view) {
        WeakHashMap weakHashMap = f44616r;
        C15074a c15074a = (C15074a) weakHashMap.get(view);
        if (c15074a != null && c15074a == view.getAnimation()) {
            return c15074a;
        }
        C15074a c15074a2 = new C15074a(view);
        weakHashMap.put(view, c15074a2);
        return c15074a2;
    }

    /* renamed from: a */
    public final void m52659a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f44632p;
        matrix.reset();
        m52663f(matrix, view);
        this.f44632p.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f11 = rectF.right;
        float f12 = rectF.left;
        if (f11 < f12) {
            rectF.right = f12;
            rectF.left = f11;
        }
        float f13 = rectF.bottom;
        float f14 = rectF.top;
        if (f13 < f14) {
            rectF.top = f13;
            rectF.bottom = f14;
        }
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f11, Transformation transformation) {
        View view = (View) this.f44617a.get();
        if (view != null) {
            transformation.setAlpha(this.f44620d);
            m52663f(transformation.getMatrix(), view);
        }
    }

    /* renamed from: c */
    public final void m52660c() {
        View view = (View) this.f44617a.get();
        if (view == null || view.getParent() == null) {
            return;
        }
        RectF rectF = this.f44631o;
        m52659a(rectF, view);
        rectF.union(this.f44630n);
        ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* renamed from: d */
    public final void m52661d() {
        View view = (View) this.f44617a.get();
        if (view != null) {
            m52659a(this.f44630n, view);
        }
    }

    /* renamed from: e */
    public void m52662e(float f11) {
        if (this.f44629m != f11) {
            m52661d();
            this.f44629m = f11;
            m52660c();
        }
    }

    /* renamed from: f */
    public final void m52663f(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z11 = this.f44619c;
        float f11 = z11 ? this.f44621e : width / 2.0f;
        float f12 = z11 ? this.f44622f : height / 2.0f;
        float f13 = this.f44623g;
        float f14 = this.f44624h;
        float f15 = this.f44625i;
        if (f13 != 0.0f || f14 != 0.0f || f15 != 0.0f) {
            Camera camera = this.f44618b;
            camera.save();
            camera.rotateX(f13);
            camera.rotateY(f14);
            camera.rotateZ(-f15);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f11, -f12);
            matrix.postTranslate(f11, f12);
        }
        float f16 = this.f44626j;
        float f17 = this.f44627k;
        if (f16 != 1.0f || f17 != 1.0f) {
            matrix.postScale(f16, f17);
            matrix.postTranslate((-(f11 / width)) * ((f16 * width) - width), (-(f12 / height)) * ((f17 * height) - height));
        }
        matrix.postTranslate(this.f44628l, this.f44629m);
    }
}
