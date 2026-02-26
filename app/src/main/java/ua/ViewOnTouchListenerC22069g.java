package ua;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.alibaba.felin.optional.gestrueimageview.GestureImageView;

/* renamed from: ua.g */
/* loaded from: classes4.dex */
public class ViewOnTouchListenerC22069g implements View.OnTouchListener {

    /* renamed from: A */
    public float f65586A;

    /* renamed from: B */
    public boolean f65587B;

    /* renamed from: C */
    public boolean f65588C;

    /* renamed from: D */
    public boolean f65589D;

    /* renamed from: E */
    public int f65590E;

    /* renamed from: F */
    public int f65591F;

    /* renamed from: G */
    public int f65592G;

    /* renamed from: H */
    public int f65593H;

    /* renamed from: I */
    public C22067e f65594I;

    /* renamed from: J */
    public C22065c f65595J;

    /* renamed from: K */
    public C22074l f65596K;

    /* renamed from: L */
    public C22071i f65597L;

    /* renamed from: M */
    public GestureDetector f65598M;

    /* renamed from: N */
    public GestureDetector f65599N;

    /* renamed from: a */
    public GestureImageView f65600a;

    /* renamed from: b */
    public View.OnClickListener f65601b;

    /* renamed from: c */
    public final PointF f65602c = new PointF();

    /* renamed from: d */
    public final PointF f65603d = new PointF();

    /* renamed from: e */
    public final PointF f65604e;

    /* renamed from: f */
    public final PointF f65605f;

    /* renamed from: g */
    public final C22073k f65606g;

    /* renamed from: h */
    public final C22073k f65607h;

    /* renamed from: i */
    public boolean f65608i;

    /* renamed from: j */
    public boolean f65609j;

    /* renamed from: k */
    public boolean f65610k;

    /* renamed from: l */
    public float f65611l;

    /* renamed from: m */
    public float f65612m;

    /* renamed from: n */
    public float f65613n;

    /* renamed from: o */
    public float f65614o;

    /* renamed from: p */
    public float f65615p;

    /* renamed from: q */
    public float f65616q;

    /* renamed from: r */
    public float f65617r;

    /* renamed from: s */
    public float f65618s;

    /* renamed from: t */
    public float f65619t;

    /* renamed from: u */
    public float f65620u;

    /* renamed from: v */
    public float f65621v;

    /* renamed from: w */
    public int f65622w;

    /* renamed from: x */
    public int f65623x;

    /* renamed from: y */
    public float f65624y;

    /* renamed from: z */
    public float f65625z;

    /* renamed from: ua.g$b */
    public class b implements InterfaceC22075m {
        public b() {
        }

        @Override // ua.InterfaceC22075m
        /* renamed from: a */
        public void mo70382a(float f11, float f12, float f13) {
            if (f11 > ViewOnTouchListenerC22069g.this.f65618s || f11 < ViewOnTouchListenerC22069g.this.f65619t) {
                return;
            }
            ViewOnTouchListenerC22069g.this.m70370o(f11, f12, f13);
        }

        @Override // ua.InterfaceC22075m
        public void onComplete() {
            ViewOnTouchListenerC22069g.this.f65609j = false;
            ViewOnTouchListenerC22069g.this.m70371p();
            ViewOnTouchListenerC22069g.m70361f(ViewOnTouchListenerC22069g.this);
            ViewOnTouchListenerC22069g viewOnTouchListenerC22069g = ViewOnTouchListenerC22069g.this;
            viewOnTouchListenerC22069g.f65610k = ((double) viewOnTouchListenerC22069g.f65596K.m70397b()) > 1.0d;
        }
    }

    /* renamed from: ua.g$c */
    public class c implements InterfaceC22072j {

        /* renamed from: a */
        public final /* synthetic */ GestureImageView f65628a;

        public c(GestureImageView gestureImageView) {
            this.f65628a = gestureImageView;
        }

        @Override // ua.InterfaceC22072j
        /* renamed from: a */
        public void mo70383a(float f11, float f12) {
            this.f65628a.m18673E(f11, f12);
            this.f65628a.m18671C();
        }
    }

    /* renamed from: ua.g$d */
    public class d extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public final /* synthetic */ GestureImageView f65630a;

        public d(GestureImageView gestureImageView) {
            this.f65630a = gestureImageView;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            ViewOnTouchListenerC22069g.this.m70380y(motionEvent);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (ViewOnTouchListenerC22069g.this.f65609j || ViewOnTouchListenerC22069g.this.f65601b == null) {
                return false;
            }
            ViewOnTouchListenerC22069g.this.f65601b.onClick(this.f65630a);
            return true;
        }
    }

    public ViewOnTouchListenerC22069g(GestureImageView gestureImageView, int i11, int i12) {
        PointF pointF = new PointF();
        this.f65604e = pointF;
        this.f65605f = new PointF();
        this.f65606g = new C22073k();
        this.f65607h = new C22073k();
        this.f65608i = false;
        this.f65609j = false;
        this.f65610k = false;
        this.f65612m = 1.0f;
        this.f65613n = 1.0f;
        this.f65614o = 0.0f;
        this.f65615p = 0.0f;
        this.f65616q = 0.0f;
        this.f65617r = 0.0f;
        this.f65618s = 5.0f;
        this.f65619t = 0.25f;
        this.f65620u = 1.0f;
        this.f65621v = 1.0f;
        this.f65622w = 0;
        this.f65623x = 0;
        this.f65586A = 0.0f;
        this.f65587B = false;
        this.f65588C = false;
        this.f65589D = false;
        this.f65600a = gestureImageView;
        this.f65590E = i11;
        this.f65591F = i12;
        float f11 = i11;
        this.f65624y = f11 / 2.0f;
        float f12 = i12;
        this.f65625z = f12 / 2.0f;
        this.f65592G = gestureImageView.getImageWidth();
        this.f65593H = gestureImageView.getImageHeight();
        float scale = gestureImageView.getScale();
        this.f65586A = scale;
        this.f65613n = scale;
        this.f65612m = scale;
        this.f65616q = f11;
        this.f65617r = f12;
        this.f65614o = 0.0f;
        this.f65615p = 0.0f;
        pointF.x = gestureImageView.getImageX();
        pointF.y = gestureImageView.getImageY();
        this.f65594I = new C22067e();
        this.f65595J = new C22065c();
        this.f65596K = new C22074l();
        this.f65597L = new C22071i();
        this.f65595J.m70350b(new a());
        this.f65596K.m70401f(2.0f);
        this.f65596K.m70402g(new b());
        this.f65597L.m70390b(new c(gestureImageView));
        this.f65598M = new GestureDetector(gestureImageView.getContext(), new d(gestureImageView));
        this.f65599N = new GestureDetector(gestureImageView.getContext(), this.f65594I);
        m70367l();
    }

    /* renamed from: f */
    public static /* synthetic */ InterfaceC22068f m70361f(ViewOnTouchListenerC22069g viewOnTouchListenerC22069g) {
        viewOnTouchListenerC22069g.m70368m();
        return null;
    }

    /* renamed from: k */
    public void m70366k() {
        PointF pointF = this.f65604e;
        float f11 = pointF.x;
        float f12 = this.f65614o;
        if (f11 < f12) {
            pointF.x = f12;
        } else {
            float f13 = this.f65616q;
            if (f11 > f13) {
                pointF.x = f13;
            }
        }
        float f14 = pointF.y;
        float f15 = this.f65615p;
        if (f14 < f15) {
            pointF.y = f15;
            return;
        }
        float f16 = this.f65617r;
        if (f14 > f16) {
            pointF.y = f16;
        }
    }

    /* renamed from: l */
    public void m70367l() {
        int iRound = Math.round(this.f65592G * this.f65613n);
        int iRound2 = Math.round(this.f65593H * this.f65613n);
        boolean z11 = iRound > this.f65590E;
        this.f65587B = z11;
        boolean z12 = iRound2 > this.f65591F;
        this.f65588C = z12;
        if (z11) {
            float f11 = (iRound - r2) / 2.0f;
            float f12 = this.f65624y;
            this.f65614o = f12 - f11;
            this.f65616q = f12 + f11;
        }
        if (z12) {
            float f13 = (iRound2 - r6) / 2.0f;
            float f14 = this.f65625z;
            this.f65615p = f14 - f13;
            this.f65617r = f14 + f13;
        }
    }

    /* renamed from: m */
    public final InterfaceC22068f m70368m() {
        this.f65600a.getGestureImageViewListener();
        return null;
    }

    /* renamed from: n */
    public boolean m70369n(float f11, float f12) {
        PointF pointF = this.f65602c;
        pointF.x = f11;
        pointF.y = f12;
        PointF pointF2 = this.f65603d;
        float f13 = f11 - pointF2.x;
        float f14 = f12 - pointF2.y;
        if (f13 == 0.0f && f14 == 0.0f) {
            return false;
        }
        if (this.f65587B) {
            this.f65604e.x += f13;
        }
        if (this.f65588C) {
            this.f65604e.y += f14;
        }
        m70366k();
        PointF pointF3 = this.f65603d;
        PointF pointF4 = this.f65602c;
        pointF3.x = pointF4.x;
        pointF3.y = pointF4.y;
        if (!this.f65587B && !this.f65588C) {
            return false;
        }
        GestureImageView gestureImageView = this.f65600a;
        PointF pointF5 = this.f65604e;
        gestureImageView.m18673E(pointF5.x, pointF5.y);
        m70368m();
        return true;
    }

    /* renamed from: o */
    public void m70370o(float f11, float f12, float f13) {
        this.f65613n = f11;
        float f14 = this.f65618s;
        if (f11 > f14) {
            this.f65613n = f14;
        } else {
            float f15 = this.f65619t;
            if (f11 < f15) {
                this.f65613n = f15;
            } else {
                PointF pointF = this.f65604e;
                pointF.x = f12;
                pointF.y = f13;
            }
        }
        m70367l();
        this.f65600a.setScale(this.f65613n);
        GestureImageView gestureImageView = this.f65600a;
        PointF pointF2 = this.f65604e;
        gestureImageView.m18673E(pointF2.x, pointF2.y);
        m70368m();
        this.f65600a.m18671C();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f65609j && !this.f65598M.onTouchEvent(motionEvent)) {
            if (motionEvent.getPointerCount() == 1 && this.f65599N.onTouchEvent(motionEvent)) {
                m70379x();
            }
            if (motionEvent.getAction() == 1) {
                m70371p();
                this.f65610k = this.f65612m != this.f65586A;
            } else if (motionEvent.getAction() == 0) {
                m70381z();
                this.f65603d.x = motionEvent.getX();
                this.f65603d.y = motionEvent.getY();
                m70368m();
                this.f65608i = true;
            } else if (motionEvent.getAction() == 2) {
                if (motionEvent.getPointerCount() > 1) {
                    this.f65589D = true;
                    if (this.f65611l > 0.0f) {
                        this.f65607h.m70394d(motionEvent);
                        this.f65607h.m70393c();
                        float f11 = this.f65607h.f65641b;
                        float f12 = this.f65611l;
                        if (f12 != f11) {
                            float f13 = (f11 / f12) * this.f65612m;
                            if (f13 <= this.f65618s) {
                                C22073k c22073k = this.f65606g;
                                c22073k.f65641b *= f13;
                                c22073k.m70392b();
                                C22073k c22073k2 = this.f65606g;
                                c22073k2.f65641b /= f13;
                                PointF pointF = c22073k2.f65643d;
                                m70370o(f13, pointF.x, pointF.y);
                            }
                        }
                    } else {
                        this.f65611l = AbstractC22070h.m70387d(motionEvent);
                        AbstractC22070h.m70389f(motionEvent, this.f65605f);
                        this.f65606g.m70396f(this.f65605f);
                        this.f65606g.m70395e(this.f65604e);
                        this.f65606g.m70393c();
                        this.f65606g.m70391a();
                        this.f65606g.f65641b /= this.f65612m;
                    }
                } else if (!this.f65608i) {
                    this.f65608i = true;
                    this.f65603d.x = motionEvent.getX();
                    this.f65603d.y = motionEvent.getY();
                    this.f65604e.x = this.f65600a.getImageX();
                    this.f65604e.y = this.f65600a.getImageY();
                } else if (!this.f65589D && m70369n(motionEvent.getX(), motionEvent.getY())) {
                    this.f65600a.m18671C();
                }
            }
        }
        return true;
    }

    /* renamed from: p */
    public void m70371p() {
        this.f65589D = false;
        this.f65611l = 0.0f;
        this.f65612m = this.f65613n;
        if (!this.f65587B) {
            this.f65604e.x = this.f65624y;
        }
        if (!this.f65588C) {
            this.f65604e.y = this.f65625z;
        }
        m70366k();
        if (!this.f65587B && !this.f65588C) {
            this.f65613n = Math.min(this.f65620u, this.f65621v);
            this.f65612m = Math.min(this.f65620u, this.f65621v);
        }
        this.f65600a.setScale(this.f65613n);
        GestureImageView gestureImageView = this.f65600a;
        PointF pointF = this.f65604e;
        gestureImageView.m18673E(pointF.x, pointF.y);
        m70368m();
        this.f65600a.m18671C();
    }

    /* renamed from: q */
    public void m70372q(int i11) {
        this.f65623x = i11;
    }

    /* renamed from: r */
    public void m70373r(int i11) {
        this.f65622w = i11;
    }

    /* renamed from: s */
    public void m70374s(float f11) {
        this.f65620u = f11;
    }

    /* renamed from: t */
    public void m70375t(float f11) {
        this.f65621v = f11;
    }

    /* renamed from: u */
    public void m70376u(float f11) {
        this.f65618s = f11;
    }

    /* renamed from: v */
    public void m70377v(float f11) {
        this.f65619t = f11;
    }

    /* renamed from: w */
    public void m70378w(View.OnClickListener onClickListener) {
        this.f65601b = onClickListener;
    }

    /* renamed from: x */
    public final void m70379x() {
        this.f65595J.m70351c(this.f65594I.m70354a());
        this.f65595J.m70352d(this.f65594I.m70355b());
        this.f65600a.m18676u(this.f65595J);
    }

    /* renamed from: y */
    public final void m70380y(MotionEvent motionEvent) {
        float f11;
        float fMin;
        this.f65609j = true;
        this.f65596K.m70398c();
        if (this.f65600a.m18681z()) {
            if (this.f65600a.getDeviceOrientation() != 1) {
                int scaledWidth = this.f65600a.getScaledWidth();
                int i11 = this.f65622w;
                if (scaledWidth == i11) {
                    f11 = this.f65613n * 2.0f;
                    this.f65596K.m70399d(motionEvent.getX());
                    this.f65596K.m70400e(motionEvent.getY());
                } else if (scaledWidth < i11) {
                    f11 = this.f65620u / this.f65613n;
                    this.f65596K.m70399d(this.f65600a.getCenterX());
                    this.f65596K.m70400e(motionEvent.getY());
                } else {
                    fMin = this.f65620u / this.f65613n;
                    this.f65596K.m70399d(this.f65600a.getCenterX());
                    this.f65596K.m70400e(this.f65600a.getCenterY());
                    f11 = fMin;
                }
            } else if (this.f65600a.getScaledHeight() < this.f65623x) {
                f11 = this.f65621v / this.f65613n;
                this.f65596K.m70399d(motionEvent.getX());
                this.f65596K.m70400e(this.f65600a.getCenterY());
            } else {
                f11 = this.f65620u / this.f65613n;
                this.f65596K.m70399d(this.f65600a.getCenterX());
                this.f65596K.m70400e(this.f65600a.getCenterY());
            }
        } else if (this.f65600a.getDeviceOrientation() == 1) {
            if (this.f65600a.getScaledHeight() <= this.f65623x) {
                f11 = this.f65613n * 2.0f;
                this.f65596K.m70399d(motionEvent.getX());
                this.f65596K.m70400e(motionEvent.getY());
            } else {
                fMin = Math.min(this.f65621v, this.f65620u) / this.f65613n;
                this.f65596K.m70399d(this.f65600a.getCenterX());
                this.f65596K.m70400e(this.f65600a.getCenterY());
                f11 = fMin;
            }
        } else if (this.f65600a.getScaledWidth() < this.f65622w) {
            f11 = this.f65620u / this.f65613n;
            this.f65596K.m70399d(this.f65600a.getCenterX());
            this.f65596K.m70400e(motionEvent.getY());
        } else {
            f11 = this.f65621v / this.f65613n;
            this.f65596K.m70399d(this.f65600a.getCenterX());
            this.f65596K.m70400e(this.f65600a.getCenterY());
        }
        this.f65596K.m70401f(f11);
        this.f65600a.m18676u(this.f65596K);
    }

    /* renamed from: z */
    public final void m70381z() {
        this.f65600a.m18677v();
    }

    /* renamed from: ua.g$a */
    public class a implements InterfaceC22066d {
        public a() {
        }

        @Override // ua.InterfaceC22066d
        /* renamed from: a */
        public void mo70353a(float f11, float f12) {
            ViewOnTouchListenerC22069g viewOnTouchListenerC22069g = ViewOnTouchListenerC22069g.this;
            viewOnTouchListenerC22069g.m70369n(viewOnTouchListenerC22069g.f65602c.x + f11, ViewOnTouchListenerC22069g.this.f65602c.y + f12);
        }

        @Override // ua.InterfaceC22066d
        public void onComplete() {
        }
    }
}
