package com.aliexpress.aer.module.reviews.gallery.p080ui.zoom;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import ml.AbstractC19193e;
import p670v7.C22424e;

/* loaded from: classes4.dex */
public class ZoomImageView extends RemoteImageView {

    /* renamed from: A0 */
    public int f22347A0;

    /* renamed from: B0 */
    public int f22348B0;

    /* renamed from: C0 */
    public int f22349C0;

    /* renamed from: D0 */
    public int f22350D0;

    /* renamed from: E0 */
    public float f22351E0;

    /* renamed from: F0 */
    public float f22352F0;

    /* renamed from: G0 */
    public float f22353G0;

    /* renamed from: H0 */
    public float f22354H0;

    /* renamed from: I0 */
    public ScaleGestureDetector f22355I0;

    /* renamed from: J0 */
    public GestureDetector f22356J0;

    /* renamed from: K0 */
    public GestureDetector.OnDoubleTapListener f22357K0;

    /* renamed from: L */
    public float f22358L;

    /* renamed from: L0 */
    public View.OnTouchListener f22359L0;

    /* renamed from: M */
    public Matrix f22360M;

    /* renamed from: N */
    public Matrix f22361N;

    /* renamed from: O */
    public boolean f22362O;

    /* renamed from: P */
    public FixedPixel f22363P;

    /* renamed from: Q */
    public FixedPixel f22364Q;

    /* renamed from: R */
    public boolean f22365R;

    /* renamed from: S */
    public State f22366S;

    /* renamed from: V */
    public float f22367V;

    /* renamed from: W */
    public float f22368W;

    /* renamed from: c0 */
    public boolean f22369c0;

    /* renamed from: k0 */
    public float f22370k0;

    /* renamed from: p0 */
    public float f22371p0;

    /* renamed from: q0 */
    public float f22372q0;

    /* renamed from: r0 */
    public float f22373r0;

    /* renamed from: s0 */
    public float[] f22374s0;

    /* renamed from: t0 */
    public Context f22375t0;

    /* renamed from: u0 */
    public RunnableC7109d f22376u0;

    /* renamed from: v0 */
    public int f22377v0;

    /* renamed from: w0 */
    public ImageView.ScaleType f22378w0;

    /* renamed from: x0 */
    public boolean f22379x0;

    /* renamed from: y0 */
    public boolean f22380y0;

    /* renamed from: z0 */
    public C7114i f22381z0;

    public enum FixedPixel {
        CENTER,
        TOP_LEFT,
        BOTTOM_RIGHT
    }

    public enum State {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$a */
    public static /* synthetic */ class C7106a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f22382a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f22382a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22382a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22382a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22382a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22382a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22382a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22382a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$b */
    public class C7107b {

        /* renamed from: a */
        public OverScroller f22383a;

        public C7107b(Context context) {
            this.f22383a = new OverScroller(context);
        }

        /* renamed from: a */
        public boolean m27139a() {
            this.f22383a.computeScrollOffset();
            return this.f22383a.computeScrollOffset();
        }

        /* renamed from: b */
        public void m27140b(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f22383a.fling(i11, i12, i13, i14, i15, i16, i17, i18);
        }

        /* renamed from: c */
        public void m27141c(boolean z11) {
            this.f22383a.forceFinished(z11);
        }

        /* renamed from: d */
        public int m27142d() {
            return this.f22383a.getCurrX();
        }

        /* renamed from: e */
        public int m27143e() {
            return this.f22383a.getCurrY();
        }

        /* renamed from: f */
        public boolean m27144f() {
            return this.f22383a.isFinished();
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$c */
    public class RunnableC7108c implements Runnable {

        /* renamed from: a */
        public long f22385a;

        /* renamed from: b */
        public float f22386b;

        /* renamed from: c */
        public float f22387c;

        /* renamed from: d */
        public float f22388d;

        /* renamed from: e */
        public float f22389e;

        /* renamed from: f */
        public boolean f22390f;

        /* renamed from: g */
        public AccelerateDecelerateInterpolator f22391g = new AccelerateDecelerateInterpolator();

        /* renamed from: h */
        public PointF f22392h;

        /* renamed from: i */
        public PointF f22393i;

        public RunnableC7108c(float f11, float f12, float f13, boolean z11) {
            ZoomImageView.this.setState(State.ANIMATE_ZOOM);
            this.f22385a = System.currentTimeMillis();
            this.f22386b = ZoomImageView.this.f22358L;
            this.f22387c = f11;
            this.f22390f = z11;
            PointF pointFM27138k0 = ZoomImageView.this.m27138k0(f12, f13, false);
            float f14 = pointFM27138k0.x;
            this.f22388d = f14;
            float f15 = pointFM27138k0.y;
            this.f22389e = f15;
            this.f22392h = ZoomImageView.this.m27137j0(f14, f15);
            this.f22393i = new PointF(ZoomImageView.this.f22347A0 / 2, ZoomImageView.this.f22348B0 / 2);
        }

        /* renamed from: a */
        public final double m27145a(float f11) {
            float f12 = this.f22386b;
            return (f12 + (f11 * (this.f22387c - f12))) / ZoomImageView.this.f22358L;
        }

        /* renamed from: b */
        public final float m27146b() {
            return this.f22391g.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.f22385a) / 500.0f));
        }

        /* renamed from: c */
        public final void m27147c(float f11) {
            PointF pointF = this.f22392h;
            float f12 = pointF.x;
            PointF pointF2 = this.f22393i;
            float f13 = f12 + ((pointF2.x - f12) * f11);
            float f14 = pointF.y;
            float f15 = f14 + (f11 * (pointF2.y - f14));
            PointF pointFM27137j0 = ZoomImageView.this.m27137j0(this.f22388d, this.f22389e);
            ZoomImageView.this.f22360M.postTranslate(f13 - pointFM27137j0.x, f15 - pointFM27137j0.y);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ZoomImageView.this.getDrawable() == null) {
                ZoomImageView.this.setState(State.NONE);
                return;
            }
            float fM27146b = m27146b();
            ZoomImageView.this.m27133f0(m27145a(fM27146b), this.f22388d, this.f22389e, this.f22390f);
            m27147c(fM27146b);
            ZoomImageView.this.m27123V();
            ZoomImageView zoomImageView = ZoomImageView.this;
            zoomImageView.setImageMatrix(zoomImageView.f22360M);
            ZoomImageView.m27097D(ZoomImageView.this);
            if (fM27146b < 1.0f) {
                ZoomImageView.this.m27120S(this);
            } else {
                ZoomImageView.this.setState(State.NONE);
            }
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$d */
    public class RunnableC7109d implements Runnable {

        /* renamed from: a */
        public C7107b f22395a;

        /* renamed from: b */
        public int f22396b;

        /* renamed from: c */
        public int f22397c;

        public RunnableC7109d(int i11, int i12) {
            int imageWidth;
            int i13;
            int imageHeight;
            int i14;
            ZoomImageView.this.setState(State.FLING);
            this.f22395a = ZoomImageView.this.new C7107b(ZoomImageView.this.f22375t0);
            ZoomImageView.this.f22360M.getValues(ZoomImageView.this.f22374s0);
            int i15 = (int) ZoomImageView.this.f22374s0[2];
            int i16 = (int) ZoomImageView.this.f22374s0[5];
            if (ZoomImageView.this.getImageWidth() > ZoomImageView.this.f22347A0) {
                imageWidth = ZoomImageView.this.f22347A0 - ((int) ZoomImageView.this.getImageWidth());
                i13 = 0;
            } else {
                imageWidth = i15;
                i13 = imageWidth;
            }
            if (ZoomImageView.this.getImageHeight() > ZoomImageView.this.f22348B0) {
                imageHeight = ZoomImageView.this.f22348B0 - ((int) ZoomImageView.this.getImageHeight());
                i14 = 0;
            } else {
                imageHeight = i16;
                i14 = imageHeight;
            }
            this.f22395a.m27140b(i15, i16, i11, i12, imageWidth, i13, imageHeight, i14);
            this.f22396b = i15;
            this.f22397c = i16;
        }

        /* renamed from: a */
        public void m27148a() {
            if (this.f22395a != null) {
                ZoomImageView.this.setState(State.NONE);
                this.f22395a.m27141c(true);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ZoomImageView.m27097D(ZoomImageView.this);
            if (this.f22395a.m27144f()) {
                this.f22395a = null;
                return;
            }
            if (this.f22395a.m27139a()) {
                int iM27142d = this.f22395a.m27142d();
                int iM27143e = this.f22395a.m27143e();
                int i11 = iM27142d - this.f22396b;
                int i12 = iM27143e - this.f22397c;
                this.f22396b = iM27142d;
                this.f22397c = iM27143e;
                ZoomImageView.this.f22360M.postTranslate(i11, i12);
                ZoomImageView.this.m27124W();
                ZoomImageView zoomImageView = ZoomImageView.this;
                zoomImageView.setImageMatrix(zoomImageView.f22360M);
                ZoomImageView.this.m27120S(this);
            }
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$e */
    public class C7110e extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (ZoomImageView.this.m27127Z()) {
                zOnDoubleTap = ZoomImageView.this.f22357K0 != null ? ZoomImageView.this.f22357K0.onDoubleTap(motionEvent) : false;
                if (ZoomImageView.this.f22366S == State.NONE) {
                    ZoomImageView.this.m27120S(ZoomImageView.this.new RunnableC7108c(ZoomImageView.this.f22358L == ZoomImageView.this.f22368W ? ZoomImageView.this.f22371p0 : ZoomImageView.this.f22368W, motionEvent.getX(), motionEvent.getY(), false));
                    return true;
                }
            }
            return zOnDoubleTap;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (ZoomImageView.this.f22357K0 != null) {
                return ZoomImageView.this.f22357K0.onDoubleTapEvent(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (ZoomImageView.this.f22376u0 != null) {
                ZoomImageView.this.f22376u0.m27148a();
            }
            ZoomImageView zoomImageView = ZoomImageView.this;
            zoomImageView.f22376u0 = zoomImageView.new RunnableC7109d((int) f11, (int) f12);
            ZoomImageView zoomImageView2 = ZoomImageView.this;
            zoomImageView2.m27120S(zoomImageView2.f22376u0);
            return super.onFling(motionEvent, motionEvent2, f11, f12);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            ZoomImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return ZoomImageView.this.f22357K0 != null ? ZoomImageView.this.f22357K0.onSingleTapConfirmed(motionEvent) : ZoomImageView.this.performClick();
        }

        public C7110e() {
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$f */
    public interface InterfaceC7111f {
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$g */
    public class ViewOnTouchListenerC7112g implements View.OnTouchListener {

        /* renamed from: a */
        public PointF f22400a;

        /* JADX WARN: Removed duplicated region for block: B:23:0x00ae  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
            /*
                r7 = this;
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                android.graphics.drawable.Drawable r0 = r0.getDrawable()
                if (r0 != 0) goto L11
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r8 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$State r9 = com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView.State.NONE
                com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27109P(r8, r9)
                r8 = 0
                return r8
            L11:
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                android.view.ScaleGestureDetector r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27117x(r0)
                r0.onTouchEvent(r9)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                android.view.GestureDetector r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27116w(r0)
                r0.onTouchEvent(r9)
                android.graphics.PointF r0 = new android.graphics.PointF
                float r1 = r9.getX()
                float r2 = r9.getY()
                r0.<init>(r1, r2)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$State r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27096C(r1)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$State r2 = com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView.State.NONE
                r3 = 1
                if (r1 == r2) goto L4f
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$State r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27096C(r1)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$State r4 = com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView.State.DRAG
                if (r1 == r4) goto L4f
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$State r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27096C(r1)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$State r4 = com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView.State.FLING
                if (r1 != r4) goto Ld1
            L4f:
                int r1 = r9.getAction()
                if (r1 == 0) goto Lb4
                if (r1 == r3) goto Lae
                r4 = 2
                if (r1 == r4) goto L5e
                r0 = 6
                if (r1 == r0) goto Lae
                goto Ld1
            L5e:
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$State r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27096C(r1)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$State r2 = com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView.State.DRAG
                if (r1 != r2) goto Ld1
                float r1 = r0.x
                android.graphics.PointF r2 = r7.f22400a
                float r4 = r2.x
                float r1 = r1 - r4
                float r4 = r0.y
                float r2 = r2.y
                float r4 = r4 - r2
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r2 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                int r5 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27100G(r2)
                float r5 = (float) r5
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r6 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                float r6 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27107N(r6)
                float r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27105L(r2, r1, r5, r6)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r2 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                int r5 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27099F(r2)
                float r5 = (float) r5
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r6 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                float r6 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27106M(r6)
                float r2 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27105L(r2, r4, r5, r6)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r4 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                android.graphics.Matrix r4 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27118y(r4)
                r4.postTranslate(r1, r2)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27104K(r1)
                android.graphics.PointF r1 = r7.f22400a
                float r2 = r0.x
                float r0 = r0.y
                r1.set(r2, r0)
                goto Ld1
            Lae:
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27109P(r0, r2)
                goto Ld1
            Lb4:
                android.graphics.PointF r1 = r7.f22400a
                r1.set(r0)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$d r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27114u(r0)
                if (r0 == 0) goto Lca
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$d r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27114u(r0)
                r0.m27148a()
            Lca:
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$State r1 = com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView.State.DRAG
                com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27109P(r0, r1)
            Ld1:
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                android.graphics.Matrix r1 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27118y(r0)
                r0.setImageMatrix(r1)
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                android.view.View$OnTouchListener r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27098E(r0)
                if (r0 == 0) goto Leb
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                android.view.View$OnTouchListener r0 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27098E(r0)
                r0.onTouch(r8, r9)
            Leb:
                com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView r8 = com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.this
                com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.m27097D(r8)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView.ViewOnTouchListenerC7112g.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }

        public ViewOnTouchListenerC7112g() {
            this.f22400a = new PointF();
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$h */
    public class C7113h extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            ZoomImageView.this.m27133f0(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), true);
            ZoomImageView.m27097D(ZoomImageView.this);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            ZoomImageView.this.setState(State.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(scaleGestureDetector);
            ZoomImageView.this.setState(State.NONE);
            float f11 = ZoomImageView.this.f22358L;
            boolean z11 = true;
            if (ZoomImageView.this.f22358L > ZoomImageView.this.f22371p0) {
                f11 = ZoomImageView.this.f22371p0;
            } else if (ZoomImageView.this.f22358L < ZoomImageView.this.f22368W) {
                f11 = ZoomImageView.this.f22368W;
            } else {
                z11 = false;
            }
            float f12 = f11;
            if (z11) {
                ZoomImageView.this.m27120S(ZoomImageView.this.new RunnableC7108c(f12, r4.f22347A0 / 2, ZoomImageView.this.f22348B0 / 2, true));
            }
        }

        public C7113h() {
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView$i */
    public class C7114i {

        /* renamed from: a */
        public float f22403a;

        /* renamed from: b */
        public float f22404b;

        /* renamed from: c */
        public float f22405c;

        /* renamed from: d */
        public ImageView.ScaleType f22406d;

        public C7114i(float f11, float f12, float f13, ImageView.ScaleType scaleType) {
            this.f22403a = f11;
            this.f22404b = f12;
            this.f22405c = f13;
            this.f22406d = scaleType;
        }
    }

    public ZoomImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: D */
    public static /* bridge */ /* synthetic */ InterfaceC7111f m27097D(ZoomImageView zoomImageView) {
        zoomImageView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        return this.f22352F0 * this.f22358L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        return this.f22351E0 * this.f22358L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.f22366S = state;
    }

    /* renamed from: S */
    public final void m27120S(Runnable runnable) {
        postOnAnimation(runnable);
    }

    /* renamed from: T */
    public final void m27121T(Context context, AttributeSet attributeSet, int i11) {
        this.f22375t0 = context;
        super.setClickable(true);
        this.f22377v0 = getResources().getConfiguration().orientation;
        this.f22355I0 = new ScaleGestureDetector(context, new C7113h());
        this.f22356J0 = new GestureDetector(context, new C7110e());
        this.f22360M = new Matrix();
        this.f22361N = new Matrix();
        this.f22374s0 = new float[9];
        this.f22358L = 1.0f;
        if (this.f22378w0 == null) {
            this.f22378w0 = ImageView.ScaleType.FIT_CENTER;
        }
        this.f22368W = 1.0f;
        this.f22371p0 = 3.0f;
        this.f22372q0 = 1.0f * 0.75f;
        this.f22373r0 = 3.0f * 1.25f;
        setImageMatrix(this.f22360M);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.f22380y0 = false;
        super.setOnTouchListener(new ViewOnTouchListenerC7112g());
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC19193e.f55974a, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            try {
                if (!isInEditMode()) {
                    setZoomEnabled(typedArrayObtainStyledAttributes.getBoolean(AbstractC19193e.f55975b, true));
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        if (typedArrayObtainStyledAttributes != null) {
        }
    }

    /* renamed from: U */
    public final void m27122U() {
        ZoomImageView zoomImageView;
        FixedPixel fixedPixel = this.f22365R ? this.f22363P : this.f22364Q;
        this.f22365R = false;
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0 || this.f22360M == null || this.f22361N == null) {
            return;
        }
        if (this.f22367V == -1.0f) {
            setMinZoom(-1.0f);
            float f11 = this.f22358L;
            float f12 = this.f22368W;
            if (f11 < f12) {
                this.f22358L = f12;
            }
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float f13 = intrinsicWidth;
        float fMax = this.f22347A0 / f13;
        float f14 = intrinsicHeight;
        float f15 = this.f22348B0 / f14;
        int[] iArr = C7106a.f22382a;
        switch (iArr[this.f22378w0.ordinal()]) {
            case 1:
                fMax = 1.0f;
                f15 = 1.0f;
                break;
            case 2:
                fMax = Math.max(fMax, f15);
                f15 = fMax;
                break;
            case 3:
                fMax = Math.min(1.0f, Math.min(fMax, f15));
                f15 = fMax;
            case 4:
            case 5:
            case 6:
                fMax = Math.min(fMax, f15);
                f15 = fMax;
                break;
        }
        int i11 = this.f22347A0;
        float f16 = i11 - (fMax * f13);
        int i12 = this.f22348B0;
        float f17 = i12 - (f15 * f14);
        this.f22351E0 = i11 - f16;
        this.f22352F0 = i12 - f17;
        if (m27128a0() || this.f22379x0) {
            if (this.f22353G0 == 0.0f || this.f22354H0 == 0.0f) {
                m27132e0();
            }
            this.f22361N.getValues(this.f22374s0);
            float[] fArr = this.f22374s0;
            float f18 = this.f22351E0 / f13;
            float f19 = this.f22358L;
            fArr[0] = f18 * f19;
            fArr[4] = (this.f22352F0 / f14) * f19;
            float f21 = fArr[2];
            float f22 = fArr[5];
            zoomImageView = this;
            this.f22374s0[2] = zoomImageView.m27130c0(f21, f19 * this.f22353G0, getImageWidth(), this.f22349C0, this.f22347A0, intrinsicWidth, fixedPixel);
            zoomImageView.f22374s0[5] = zoomImageView.m27130c0(f22, zoomImageView.f22354H0 * zoomImageView.f22358L, getImageHeight(), zoomImageView.f22350D0, zoomImageView.f22348B0, intrinsicHeight, fixedPixel);
            zoomImageView.f22360M.setValues(zoomImageView.f22374s0);
        } else {
            this.f22360M.setScale(fMax, f15);
            int i13 = iArr[this.f22378w0.ordinal()];
            if (i13 == 5) {
                this.f22360M.postTranslate(0.0f, 0.0f);
            } else if (i13 != 6) {
                this.f22360M.postTranslate(f16 / 2.0f, f17 / 2.0f);
            } else {
                this.f22360M.postTranslate(f16, f17);
            }
            this.f22358L = 1.0f;
            zoomImageView = this;
        }
        m27124W();
        setImageMatrix(zoomImageView.f22360M);
    }

    /* renamed from: V */
    public final void m27123V() {
        m27124W();
        this.f22360M.getValues(this.f22374s0);
        float imageWidth = getImageWidth();
        int i11 = this.f22347A0;
        if (imageWidth < i11) {
            this.f22374s0[2] = (i11 - getImageWidth()) / 2.0f;
        }
        float imageHeight = getImageHeight();
        int i12 = this.f22348B0;
        if (imageHeight < i12) {
            this.f22374s0[5] = (i12 - getImageHeight()) / 2.0f;
        }
        this.f22360M.setValues(this.f22374s0);
    }

    /* renamed from: W */
    public final void m27124W() {
        this.f22360M.getValues(this.f22374s0);
        float[] fArr = this.f22374s0;
        float f11 = fArr[2];
        float f12 = fArr[5];
        float fM27126Y = m27126Y(f11, this.f22347A0, getImageWidth());
        float fM27126Y2 = m27126Y(f12, this.f22348B0, getImageHeight());
        if (fM27126Y == 0.0f && fM27126Y2 == 0.0f) {
            return;
        }
        this.f22360M.postTranslate(fM27126Y, fM27126Y2);
    }

    /* renamed from: X */
    public final float m27125X(float f11, float f12, float f13) {
        if (f13 <= f12) {
            return 0.0f;
        }
        return f11;
    }

    /* renamed from: Y */
    public final float m27126Y(float f11, float f12, float f13) {
        float f14;
        float f15;
        if (f13 <= f12) {
            f15 = f12 - f13;
            f14 = 0.0f;
        } else {
            f14 = f12 - f13;
            f15 = 0.0f;
        }
        if (f11 < f14) {
            return (-f11) + f14;
        }
        if (f11 > f15) {
            return (-f11) + f15;
        }
        return 0.0f;
    }

    /* renamed from: Z */
    public boolean m27127Z() {
        return this.f22362O;
    }

    /* renamed from: a0 */
    public boolean m27128a0() {
        return this.f22358L != 1.0f;
    }

    /* renamed from: b0 */
    public void m27129b0(String str, String str2) {
        C22424e.m71564s().m71566B(this, mo17329d(str2).m17238Y(str));
    }

    /* renamed from: c0 */
    public final float m27130c0(float f11, float f12, float f13, int i11, int i12, int i13, FixedPixel fixedPixel) {
        float f14 = i12;
        float f15 = 0.5f;
        if (f13 < f14) {
            return (f14 - (i13 * this.f22374s0[0])) * 0.5f;
        }
        if (f11 > 0.0f) {
            return -((f13 - f14) * 0.5f);
        }
        if (fixedPixel == FixedPixel.BOTTOM_RIGHT) {
            f15 = 1.0f;
        } else if (fixedPixel == FixedPixel.TOP_LEFT) {
            f15 = 0.0f;
        }
        return -(((((-f11) + (i11 * f15)) / f12) * f13) - (f14 * f15));
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i11) {
        this.f22360M.getValues(this.f22374s0);
        float f11 = this.f22374s0[2];
        if (getImageWidth() < this.f22347A0) {
            return false;
        }
        if (f11 < -1.0f || i11 >= 0) {
            return (Math.abs(f11) + ((float) this.f22347A0)) + 1.0f < getImageWidth() || i11 <= 0;
        }
        return false;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i11) {
        this.f22360M.getValues(this.f22374s0);
        float f11 = this.f22374s0[5];
        if (getImageHeight() < this.f22348B0) {
            return false;
        }
        if (f11 < -1.0f || i11 >= 0) {
            return (Math.abs(f11) + ((float) this.f22348B0)) + 1.0f < getImageHeight() || i11 <= 0;
        }
        return false;
    }

    /* renamed from: d0 */
    public void m27131d0() {
        this.f22358L = 1.0f;
        m27122U();
    }

    /* renamed from: e0 */
    public void m27132e0() {
        Matrix matrix = this.f22360M;
        if (matrix == null || this.f22348B0 == 0 || this.f22347A0 == 0) {
            return;
        }
        matrix.getValues(this.f22374s0);
        this.f22361N.setValues(this.f22374s0);
        this.f22354H0 = this.f22352F0;
        this.f22353G0 = this.f22351E0;
        this.f22350D0 = this.f22348B0;
        this.f22349C0 = this.f22347A0;
    }

    /* renamed from: f0 */
    public final void m27133f0(double d11, float f11, float f12, boolean z11) {
        float f13;
        float f14;
        if (z11) {
            f13 = this.f22372q0;
            f14 = this.f22373r0;
        } else {
            f13 = this.f22368W;
            f14 = this.f22371p0;
        }
        float f15 = this.f22358L;
        float f16 = (float) (f15 * d11);
        this.f22358L = f16;
        if (f16 > f14) {
            this.f22358L = f14;
            d11 = f14 / f15;
        } else if (f16 < f13) {
            this.f22358L = f13;
            d11 = f13 / f15;
        }
        float f17 = (float) d11;
        this.f22360M.postScale(f17, f17, f11, f12);
        m27123V();
    }

    /* renamed from: g0 */
    public final int m27134g0(int i11, int i12, int i13) {
        return i11 != Integer.MIN_VALUE ? i11 != 0 ? i12 : i13 : Math.min(i13, i12);
    }

    public float getCurrentZoom() {
        return this.f22358L;
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView
    public int getDefaultDrawableId() {
        return super.getDefaultDrawableId();
    }

    public Drawable getDefaultImageDrawable() {
        Drawable drawable = this.f14059s;
        return drawable == null ? getContext().getDrawable(RemoteImageView.f14034F) : drawable;
    }

    public float getMaxZoom() {
        return this.f22371p0;
    }

    public float getMinZoom() {
        return this.f22368W;
    }

    public FixedPixel getOrientationChangeFixedPixel() {
        return this.f22363P;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f22378w0;
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF pointFM27138k0 = m27138k0(this.f22347A0 / 2, this.f22348B0 / 2, true);
        pointFM27138k0.x /= intrinsicWidth;
        pointFM27138k0.y /= intrinsicHeight;
        return pointFM27138k0;
    }

    public FixedPixel getViewSizeChangeFixedPixel() {
        return this.f22364Q;
    }

    public RectF getZoomedRect() {
        if (this.f22378w0 == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFM27138k0 = m27138k0(0.0f, 0.0f, true);
        PointF pointFM27138k02 = m27138k0(this.f22347A0, this.f22348B0, true);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        return new RectF(pointFM27138k0.x / intrinsicWidth, pointFM27138k0.y / intrinsicHeight, pointFM27138k02.x / intrinsicWidth, pointFM27138k02.y / intrinsicHeight);
    }

    /* renamed from: h0 */
    public void m27135h0(float f11, float f12, float f13) {
        m27136i0(f11, f12, f13, this.f22378w0);
    }

    /* renamed from: i0 */
    public void m27136i0(float f11, float f12, float f13, ImageView.ScaleType scaleType) {
        if (!this.f22380y0) {
            this.f22381z0 = new C7114i(f11, f12, f13, scaleType);
            return;
        }
        if (this.f22367V == -1.0f) {
            setMinZoom(-1.0f);
            float f14 = this.f22358L;
            float f15 = this.f22368W;
            if (f14 < f15) {
                this.f22358L = f15;
            }
        }
        if (scaleType != this.f22378w0) {
            setScaleType(scaleType);
        }
        m27131d0();
        m27133f0(f11, this.f22347A0 / 2, this.f22348B0 / 2, true);
        this.f22360M.getValues(this.f22374s0);
        this.f22374s0[2] = -((f12 * getImageWidth()) - (this.f22347A0 * 0.5f));
        this.f22374s0[5] = -((getImageHeight() * f13) - (this.f22348B0 * 0.5f));
        this.f22360M.setValues(this.f22374s0);
        m27124W();
        setImageMatrix(this.f22360M);
    }

    /* renamed from: j0 */
    public final PointF m27137j0(float f11, float f12) {
        this.f22360M.getValues(this.f22374s0);
        return new PointF(this.f22374s0[2] + (getImageWidth() * (f11 / getDrawable().getIntrinsicWidth())), this.f22374s0[5] + (getImageHeight() * (f12 / getDrawable().getIntrinsicHeight())));
    }

    /* renamed from: k0 */
    public final PointF m27138k0(float f11, float f12, boolean z11) {
        this.f22360M.getValues(this.f22374s0);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f22374s0;
        float f13 = fArr[2];
        float f14 = fArr[5];
        float imageWidth = ((f11 - f13) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((f12 - f14) * intrinsicHeight) / getImageHeight();
        if (z11) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i11 = getResources().getConfiguration().orientation;
        if (i11 != this.f22377v0) {
            this.f22365R = true;
            this.f22377v0 = i11;
        }
        m27132e0();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f22380y0 = true;
        this.f22379x0 = true;
        C7114i c7114i = this.f22381z0;
        if (c7114i != null) {
            m27136i0(c7114i.f22403a, c7114i.f22404b, c7114i.f22405c, c7114i.f22406d);
            this.f22381z0 = null;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        Drawable drawable = getDrawable();
        int intrinsicWidth = drawable == null ? 0 : drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i12);
        int iM27134g0 = m27134g0(mode, size, intrinsicWidth);
        int iM27134g02 = m27134g0(mode2, size2, intrinsicHeight);
        if (!this.f22365R) {
            m27132e0();
        }
        setMeasuredDimension((iM27134g0 - getPaddingLeft()) - getPaddingRight(), (iM27134g02 - getPaddingTop()) - getPaddingBottom());
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f22358L = bundle.getFloat("saveScale");
        float[] floatArray = bundle.getFloatArray("matrix");
        this.f22374s0 = floatArray;
        this.f22361N.setValues(floatArray);
        this.f22354H0 = bundle.getFloat("matchViewHeight");
        this.f22353G0 = bundle.getFloat("matchViewWidth");
        this.f22350D0 = bundle.getInt("viewHeight");
        this.f22349C0 = bundle.getInt("viewWidth");
        this.f22379x0 = bundle.getBoolean("imageRendered");
        this.f22364Q = (FixedPixel) bundle.getSerializable("viewSizeChangeFixedPixel");
        this.f22363P = (FixedPixel) bundle.getSerializable("orientationChangeFixedPixel");
        if (this.f22377v0 != bundle.getInt("orientation")) {
            this.f22365R = true;
        }
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("orientation", this.f22377v0);
        bundle.putFloat("saveScale", this.f22358L);
        bundle.putFloat("matchViewHeight", this.f22352F0);
        bundle.putFloat("matchViewWidth", this.f22351E0);
        bundle.putInt("viewWidth", this.f22347A0);
        bundle.putInt("viewHeight", this.f22348B0);
        this.f22360M.getValues(this.f22374s0);
        bundle.putFloatArray("matrix", this.f22374s0);
        bundle.putBoolean("imageRendered", this.f22379x0);
        bundle.putSerializable("viewSizeChangeFixedPixel", this.f22364Q);
        bundle.putSerializable("orientationChangeFixedPixel", this.f22363P);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f22347A0 = i11;
        this.f22348B0 = i12;
        m27122U();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f22379x0 = false;
        super.setImageBitmap(bitmap);
        m27132e0();
        m27122U();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f22379x0 = false;
        super.setImageDrawable(drawable);
        m27132e0();
        m27122U();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i11) {
        this.f22379x0 = false;
        super.setImageResource(i11);
        m27132e0();
        m27122U();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        this.f22379x0 = false;
        super.setImageURI(uri);
        m27132e0();
        m27122U();
    }

    public void setMaxZoom(float f11) {
        this.f22371p0 = f11;
        this.f22373r0 = f11 * 1.25f;
        this.f22369c0 = false;
    }

    public void setMaxZoomRatio(float f11) {
        this.f22370k0 = f11;
        float f12 = this.f22368W * f11;
        this.f22371p0 = f12;
        this.f22373r0 = f12 * 1.25f;
        this.f22369c0 = true;
    }

    public void setMinZoom(float f11) {
        this.f22367V = f11;
        if (f11 == -1.0f) {
            ImageView.ScaleType scaleType = this.f22378w0;
            ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
            if (scaleType == scaleType2 || scaleType == ImageView.ScaleType.CENTER_CROP) {
                Drawable drawable = getDrawable();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                    float f12 = this.f22347A0 / intrinsicWidth;
                    float f13 = this.f22348B0 / intrinsicHeight;
                    if (this.f22378w0 == scaleType2) {
                        this.f22368W = Math.min(f12, f13);
                    } else {
                        this.f22368W = Math.min(f12, f13) / Math.max(f12, f13);
                    }
                }
            } else {
                this.f22368W = 1.0f;
            }
        } else {
            this.f22368W = f11;
        }
        if (this.f22369c0) {
            setMaxZoomRatio(this.f22370k0);
        }
        this.f22372q0 = this.f22368W * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f22357K0 = onDoubleTapListener;
    }

    public void setOnTouchImageViewListener(InterfaceC7111f interfaceC7111f) {
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f22359L0 = onTouchListener;
    }

    public void setOrientationChangeFixedPixel(FixedPixel fixedPixel) {
        this.f22363P = fixedPixel;
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType == scaleType2) {
            super.setScaleType(scaleType2);
            return;
        }
        this.f22378w0 = scaleType;
        if (this.f22380y0) {
            setZoom(this);
        }
    }

    public void setViewSizeChangeFixedPixel(FixedPixel fixedPixel) {
        this.f22364Q = fixedPixel;
    }

    public void setZoom(float f11) {
        m27135h0(f11, 0.5f, 0.5f);
    }

    public void setZoomEnabled(boolean z11) {
        this.f22362O = z11;
    }

    public ZoomImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet);
        FixedPixel fixedPixel = FixedPixel.CENTER;
        this.f22363P = fixedPixel;
        this.f22364Q = fixedPixel;
        this.f22365R = false;
        this.f22369c0 = false;
        this.f22357K0 = null;
        this.f22359L0 = null;
        m27121T(context, attributeSet, i11);
    }

    public void setZoom(ZoomImageView zoomImageView) {
        PointF scrollPosition = zoomImageView.getScrollPosition();
        m27136i0(zoomImageView.getCurrentZoom(), scrollPosition.x, scrollPosition.y, zoomImageView.getScaleType());
    }
}
