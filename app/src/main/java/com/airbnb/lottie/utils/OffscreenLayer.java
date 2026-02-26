package com.airbnb.lottie.utils;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import androidx.core.graphics.BlendModeCompat;
import kotlin.KotlinVersion;
import p450o6.C19577a;
import p598s2.AbstractC21375d;
import p669v6.AbstractC22417j;
import p669v6.AbstractC22418k;

/* loaded from: classes3.dex */
public class OffscreenLayer {

    /* renamed from: B */
    public static final Matrix f13625B = new Matrix();

    /* renamed from: A */
    public C4025a f13626A;

    /* renamed from: a */
    public Canvas f13627a;

    /* renamed from: b */
    public C4024a f13628b;

    /* renamed from: c */
    public RenderStrategy f13629c;

    /* renamed from: d */
    public RectF f13630d;

    /* renamed from: e */
    public RectF f13631e;

    /* renamed from: f */
    public Rect f13632f;

    /* renamed from: g */
    public RectF f13633g;

    /* renamed from: h */
    public RectF f13634h;

    /* renamed from: i */
    public Rect f13635i;

    /* renamed from: j */
    public RectF f13636j;

    /* renamed from: k */
    public Paint f13637k;

    /* renamed from: l */
    public Bitmap f13638l;

    /* renamed from: m */
    public Canvas f13639m;

    /* renamed from: n */
    public Rect f13640n;

    /* renamed from: o */
    public C19577a f13641o;

    /* renamed from: p */
    public Matrix f13642p;

    /* renamed from: q */
    public float[] f13643q;

    /* renamed from: r */
    public Bitmap f13644r;

    /* renamed from: s */
    public Bitmap f13645s;

    /* renamed from: t */
    public Canvas f13646t;

    /* renamed from: u */
    public Canvas f13647u;

    /* renamed from: v */
    public C19577a f13648v;

    /* renamed from: w */
    public BlurMaskFilter f13649w;

    /* renamed from: x */
    public float f13650x = 0.0f;

    /* renamed from: y */
    public RenderNode f13651y;

    /* renamed from: z */
    public RenderNode f13652z;

    public enum RenderStrategy {
        DIRECT,
        SAVE_LAYER,
        BITMAP,
        RENDER_NODE
    }

    /* renamed from: com.airbnb.lottie.utils.OffscreenLayer$a */
    public static class C4024a {

        /* renamed from: a */
        public int f13653a;

        /* renamed from: b */
        public BlendModeCompat f13654b;

        /* renamed from: c */
        public ColorFilter f13655c;

        /* renamed from: d */
        public C4025a f13656d;

        public C4024a() {
            m16831f();
        }

        /* renamed from: a */
        public boolean m16826a() {
            BlendModeCompat blendModeCompat = this.f13654b;
            return (blendModeCompat == null || blendModeCompat == BlendModeCompat.SRC_OVER) ? false : true;
        }

        /* renamed from: b */
        public boolean m16827b() {
            return this.f13655c != null;
        }

        /* renamed from: c */
        public boolean m16828c() {
            return this.f13656d != null;
        }

        /* renamed from: d */
        public boolean m16829d() {
            return (m16830e() || m16826a() || m16828c() || m16827b()) ? false : true;
        }

        /* renamed from: e */
        public boolean m16830e() {
            return this.f13653a < 255;
        }

        /* renamed from: f */
        public void m16831f() {
            this.f13653a = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f13654b = null;
            this.f13655c = null;
            this.f13656d = null;
        }
    }

    /* renamed from: a */
    public final Bitmap m16817a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap((int) Math.ceil(rectF.width() * 1.05d), (int) Math.ceil(rectF.height() * 1.05d), config);
    }

    /* renamed from: b */
    public final RectF m16818b(RectF rectF, C4025a c4025a) {
        if (this.f13631e == null) {
            this.f13631e = new RectF();
        }
        if (this.f13633g == null) {
            this.f13633g = new RectF();
        }
        this.f13631e.set(rectF);
        this.f13631e.offsetTo(rectF.left + c4025a.m16837f(), rectF.top + c4025a.m16838g());
        this.f13631e.inset(-c4025a.m16839h(), -c4025a.m16839h());
        this.f13633g.set(rectF);
        this.f13631e.union(this.f13633g);
        return this.f13631e;
    }

    /* renamed from: c */
    public final RenderStrategy m16819c(Canvas canvas, C4024a c4024a) {
        if (c4024a.m16829d()) {
            return RenderStrategy.DIRECT;
        }
        if (!c4024a.m16828c()) {
            return RenderStrategy.SAVE_LAYER;
        }
        int i11 = Build.VERSION.SDK_INT;
        return (i11 < 29 || !canvas.isHardwareAccelerated()) ? RenderStrategy.BITMAP : i11 <= 31 ? RenderStrategy.BITMAP : RenderStrategy.RENDER_NODE;
    }

    /* renamed from: d */
    public final void m16820d(Bitmap bitmap) {
        bitmap.recycle();
    }

    /* renamed from: e */
    public void m16821e() {
        if (this.f13627a == null || this.f13628b == null || this.f13643q == null || this.f13630d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int iOrdinal = this.f13629c.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            this.f13627a.restore();
        } else if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                if (this.f13651y == null) {
                    throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                }
                if (Build.VERSION.SDK_INT < 29) {
                    throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                }
                this.f13627a.save();
                Canvas canvas = this.f13627a;
                float[] fArr = this.f13643q;
                canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                this.f13651y.endRecording();
                if (this.f13628b.m16828c()) {
                    m16824h(this.f13627a, this.f13628b.f13656d);
                }
                this.f13627a.drawRenderNode(this.f13651y);
                this.f13627a.restore();
            }
        } else {
            if (this.f13638l == null) {
                throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
            }
            if (this.f13628b.m16828c()) {
                m16823g(this.f13627a, this.f13628b.f13656d);
            }
            if (this.f13640n == null) {
                this.f13640n = new Rect();
            }
            this.f13640n.set(0, 0, (int) (this.f13630d.width() * this.f13643q[0]), (int) (this.f13630d.height() * this.f13643q[4]));
            this.f13627a.drawBitmap(this.f13638l, this.f13640n, this.f13630d, this.f13637k);
        }
        this.f13627a = null;
    }

    /* renamed from: f */
    public final boolean m16822f(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    /* renamed from: g */
    public final void m16823g(Canvas canvas, C4025a c4025a) {
        C19577a c19577a;
        RectF rectF = this.f13630d;
        if (rectF == null || this.f13638l == null) {
            throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
        }
        RectF rectFM16818b = m16818b(rectF, c4025a);
        if (this.f13632f == null) {
            this.f13632f = new Rect();
        }
        this.f13632f.set((int) Math.floor(rectFM16818b.left), (int) Math.floor(rectFM16818b.top), (int) Math.ceil(rectFM16818b.right), (int) Math.ceil(rectFM16818b.bottom));
        float[] fArr = this.f13643q;
        float f11 = fArr != null ? fArr[0] : 1.0f;
        float f12 = fArr != null ? fArr[4] : 1.0f;
        if (this.f13634h == null) {
            this.f13634h = new RectF();
        }
        this.f13634h.set(rectFM16818b.left * f11, rectFM16818b.top * f12, rectFM16818b.right * f11, rectFM16818b.bottom * f12);
        if (this.f13635i == null) {
            this.f13635i = new Rect();
        }
        this.f13635i.set(0, 0, Math.round(this.f13634h.width()), Math.round(this.f13634h.height()));
        if (m16822f(this.f13644r, this.f13634h)) {
            Bitmap bitmap = this.f13644r;
            if (bitmap != null) {
                m16820d(bitmap);
            }
            Bitmap bitmap2 = this.f13645s;
            if (bitmap2 != null) {
                m16820d(bitmap2);
            }
            this.f13644r = m16817a(this.f13634h, Bitmap.Config.ARGB_8888);
            this.f13645s = m16817a(this.f13634h, Bitmap.Config.ALPHA_8);
            this.f13646t = new Canvas(this.f13644r);
            this.f13647u = new Canvas(this.f13645s);
        } else {
            Canvas canvas2 = this.f13646t;
            if (canvas2 == null || this.f13647u == null || (c19577a = this.f13641o) == null) {
                throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
            }
            canvas2.drawRect(this.f13635i, c19577a);
            this.f13647u.drawRect(this.f13635i, this.f13641o);
        }
        if (this.f13645s == null) {
            throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
        }
        if (this.f13648v == null) {
            this.f13648v = new C19577a(1);
        }
        RectF rectF2 = this.f13630d;
        this.f13647u.drawBitmap(this.f13638l, Math.round((rectF2.left - rectFM16818b.left) * f11), Math.round((rectF2.top - rectFM16818b.top) * f12), (Paint) null);
        if (this.f13649w == null || this.f13650x != c4025a.m16839h()) {
            float fM16839h = (c4025a.m16839h() * (f11 + f12)) / 2.0f;
            if (fM16839h > 0.0f) {
                this.f13649w = new BlurMaskFilter(fM16839h, BlurMaskFilter.Blur.NORMAL);
            } else {
                this.f13649w = null;
            }
            this.f13650x = c4025a.m16839h();
        }
        this.f13648v.setColor(c4025a.m16836e());
        if (c4025a.m16839h() > 0.0f) {
            this.f13648v.setMaskFilter(this.f13649w);
        } else {
            this.f13648v.setMaskFilter(null);
        }
        this.f13648v.setFilterBitmap(true);
        this.f13646t.drawBitmap(this.f13645s, Math.round(c4025a.m16837f() * f11), Math.round(c4025a.m16838g() * f12), this.f13648v);
        canvas.drawBitmap(this.f13644r, this.f13635i, this.f13632f, this.f13637k);
    }

    /* renamed from: h */
    public final void m16824h(Canvas canvas, C4025a c4025a) {
        if (this.f13651y == null || this.f13652z == null) {
            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
        }
        if (Build.VERSION.SDK_INT < 31) {
            throw new RuntimeException("RenderEffect is not supported on API level <31");
        }
        float[] fArr = this.f13643q;
        float f11 = fArr != null ? fArr[0] : 1.0f;
        float f12 = fArr != null ? fArr[4] : 1.0f;
        C4025a c4025a2 = this.f13626A;
        if (c4025a2 == null || !c4025a.m16841j(c4025a2)) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(c4025a.m16836e(), PorterDuff.Mode.SRC_IN));
            if (c4025a.m16839h() > 0.0f) {
                float fM16839h = (c4025a.m16839h() * (f11 + f12)) / 2.0f;
                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(fM16839h, fM16839h, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
            }
            this.f13652z.setRenderEffect(renderEffectCreateColorFilterEffect);
            this.f13626A = c4025a;
        }
        RectF rectFM16818b = m16818b(this.f13630d, c4025a);
        RectF rectF = new RectF(rectFM16818b.left * f11, rectFM16818b.top * f12, rectFM16818b.right * f11, rectFM16818b.bottom * f12);
        this.f13652z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
        RecordingCanvas recordingCanvasBeginRecording = this.f13652z.beginRecording((int) rectF.width(), (int) rectF.height());
        recordingCanvasBeginRecording.translate((-rectF.left) + (c4025a.m16837f() * f11), (-rectF.top) + (c4025a.m16838g() * f12));
        recordingCanvasBeginRecording.drawRenderNode(this.f13651y);
        this.f13652z.endRecording();
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.drawRenderNode(this.f13652z);
        canvas.restore();
    }

    /* renamed from: i */
    public Canvas m16825i(Canvas canvas, RectF rectF, C4024a c4024a) {
        if (this.f13627a != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f13643q == null) {
            this.f13643q = new float[9];
        }
        if (this.f13642p == null) {
            this.f13642p = new Matrix();
        }
        canvas.getMatrix(this.f13642p);
        this.f13642p.getValues(this.f13643q);
        float[] fArr = this.f13643q;
        float f11 = fArr[0];
        float f12 = fArr[4];
        if (this.f13636j == null) {
            this.f13636j = new RectF();
        }
        this.f13636j.set(rectF.left * f11, rectF.top * f12, rectF.right * f11, rectF.bottom * f12);
        this.f13627a = canvas;
        this.f13628b = c4024a;
        this.f13629c = m16819c(canvas, c4024a);
        if (this.f13630d == null) {
            this.f13630d = new RectF();
        }
        this.f13630d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f13637k == null) {
            this.f13637k = new C19577a();
        }
        this.f13637k.reset();
        int iOrdinal = this.f13629c.ordinal();
        if (iOrdinal == 0) {
            canvas.save();
            return canvas;
        }
        if (iOrdinal == 1) {
            this.f13637k.setAlpha(c4024a.f13653a);
            this.f13637k.setColorFilter(c4024a.f13655c);
            if (c4024a.m16826a()) {
                AbstractC21375d.m68596c(this.f13637k, c4024a.f13654b);
            }
            AbstractC22418k.m71533n(canvas, rectF, this.f13637k);
            return canvas;
        }
        if (iOrdinal == 2) {
            if (this.f13641o == null) {
                C19577a c19577a = new C19577a();
                this.f13641o = c19577a;
                c19577a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (m16822f(this.f13638l, this.f13636j)) {
                Bitmap bitmap = this.f13638l;
                if (bitmap != null) {
                    m16820d(bitmap);
                }
                this.f13638l = m16817a(this.f13636j, Bitmap.Config.ARGB_8888);
                this.f13639m = new Canvas(this.f13638l);
            } else {
                Canvas canvas2 = this.f13639m;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(f13625B);
                this.f13639m.drawRect(-1.0f, -1.0f, this.f13636j.width() + 1.0f, this.f13636j.height() + 1.0f, this.f13641o);
            }
            AbstractC21375d.m68596c(this.f13637k, c4024a.f13654b);
            this.f13637k.setColorFilter(c4024a.f13655c);
            this.f13637k.setAlpha(c4024a.f13653a);
            Canvas canvas3 = this.f13639m;
            canvas3.scale(f11, f12);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (iOrdinal != 3) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
        }
        if (this.f13651y == null) {
            this.f13651y = AbstractC22417j.m71519a("OffscreenLayer.main");
        }
        if (c4024a.m16828c() && this.f13652z == null) {
            this.f13652z = AbstractC22417j.m71519a("OffscreenLayer.shadow");
            this.f13626A = null;
        }
        if (c4024a.m16826a() || c4024a.m16827b()) {
            if (this.f13637k == null) {
                this.f13637k = new C19577a();
            }
            this.f13637k.reset();
            AbstractC21375d.m68596c(this.f13637k, c4024a.f13654b);
            this.f13637k.setColorFilter(c4024a.f13655c);
            this.f13651y.setUseCompositingLayer(true, this.f13637k);
            if (c4024a.m16828c()) {
                RenderNode renderNode = this.f13652z;
                if (renderNode == null) {
                    throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
                }
                renderNode.setUseCompositingLayer(true, this.f13637k);
            }
        }
        this.f13651y.setAlpha(c4024a.f13653a / 255.0f);
        if (c4024a.m16828c()) {
            RenderNode renderNode2 = this.f13652z;
            if (renderNode2 == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode2.setAlpha(c4024a.f13653a / 255.0f);
        }
        this.f13651y.setHasOverlappingRendering(true);
        RenderNode renderNode3 = this.f13651y;
        RectF rectF2 = this.f13636j;
        renderNode3.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f13651y.beginRecording((int) this.f13636j.width(), (int) this.f13636j.height());
        recordingCanvasBeginRecording.setMatrix(f13625B);
        recordingCanvasBeginRecording.scale(f11, f12);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
