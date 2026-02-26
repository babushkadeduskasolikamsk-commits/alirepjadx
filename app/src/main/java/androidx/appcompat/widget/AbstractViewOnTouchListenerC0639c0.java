package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import p539r0.InterfaceC20578f;

/* renamed from: androidx.appcompat.widget.c0 */
/* loaded from: classes3.dex */
public abstract class AbstractViewOnTouchListenerC0639c0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final float f2310a;

    /* renamed from: b */
    public final int f2311b;

    /* renamed from: c */
    public final int f2312c;

    /* renamed from: d */
    public final View f2313d;

    /* renamed from: e */
    public Runnable f2314e;

    /* renamed from: f */
    public Runnable f2315f;

    /* renamed from: g */
    public boolean f2316g;

    /* renamed from: h */
    public int f2317h;

    /* renamed from: i */
    public final int[] f2318i = new int[2];

    /* renamed from: androidx.appcompat.widget.c0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AbstractViewOnTouchListenerC0639c0.this.f2313d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.c0$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC0639c0.this.m2177e();
        }
    }

    public AbstractViewOnTouchListenerC0639c0(View view) {
        this.f2313d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f2310a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f2311b = tapTimeout;
        this.f2312c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* renamed from: h */
    public static boolean m2175h(View view, float f11, float f12, float f13) {
        float f14 = -f13;
        return f11 >= f14 && f12 >= f14 && f11 < ((float) (view.getRight() - view.getLeft())) + f13 && f12 < ((float) (view.getBottom() - view.getTop())) + f13;
    }

    /* renamed from: a */
    public final void m2176a() {
        Runnable runnable = this.f2315f;
        if (runnable != null) {
            this.f2313d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f2314e;
        if (runnable2 != null) {
            this.f2313d.removeCallbacks(runnable2);
        }
    }

    /* renamed from: b */
    public abstract InterfaceC20578f mo1637b();

    /* renamed from: c */
    public abstract boolean mo1638c();

    /* renamed from: d */
    public boolean mo1867d() {
        InterfaceC20578f interfaceC20578fMo1637b = mo1637b();
        if (interfaceC20578fMo1637b == null || !interfaceC20578fMo1637b.mo1648b()) {
            return true;
        }
        interfaceC20578fMo1637b.dismiss();
        return true;
    }

    /* renamed from: e */
    public void m2177e() {
        m2176a();
        View view = this.f2313d;
        if (view.isEnabled() && !view.isLongClickable() && mo1638c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f2316g = true;
        }
    }

    /* renamed from: f */
    public final boolean m2178f(MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException {
        C0635a0 c0635a0;
        View view = this.f2313d;
        InterfaceC20578f interfaceC20578fMo1637b = mo1637b();
        if (interfaceC20578fMo1637b != null && interfaceC20578fMo1637b.mo1648b() && (c0635a0 = (C0635a0) interfaceC20578fMo1637b.mo1658p()) != null && c0635a0.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            m2180i(view, motionEventObtainNoHistory);
            m2181j(c0635a0, motionEventObtainNoHistory);
            boolean zMo2153e = c0635a0.mo2153e(motionEventObtainNoHistory, this.f2317h);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z11 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zMo2153e && z11) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2179g(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.f2313d
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L41
            r3 = 1
            if (r1 == r3) goto L3d
            r4 = 2
            if (r1 == r4) goto L1a
            r6 = 3
            if (r1 == r6) goto L3d
            goto L6d
        L1a:
            int r1 = r5.f2317h
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L6d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f2310a
            boolean r6 = m2175h(r0, r4, r6, r1)
            if (r6 != 0) goto L6d
            r5.m2176a()
            android.view.ViewParent r6 = r0.getParent()
            r6.requestDisallowInterceptTouchEvent(r3)
            return r3
        L3d:
            r5.m2176a()
            goto L6d
        L41:
            int r6 = r6.getPointerId(r2)
            r5.f2317h = r6
            java.lang.Runnable r6 = r5.f2314e
            if (r6 != 0) goto L52
            androidx.appcompat.widget.c0$a r6 = new androidx.appcompat.widget.c0$a
            r6.<init>()
            r5.f2314e = r6
        L52:
            java.lang.Runnable r6 = r5.f2314e
            int r1 = r5.f2311b
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f2315f
            if (r6 != 0) goto L65
            androidx.appcompat.widget.c0$b r6 = new androidx.appcompat.widget.c0$b
            r6.<init>()
            r5.f2315f = r6
        L65:
            java.lang.Runnable r6 = r5.f2315f
            int r1 = r5.f2312c
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0.m2179g(android.view.MotionEvent):boolean");
    }

    /* renamed from: i */
    public final boolean m2180i(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f2318i);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    /* renamed from: j */
    public final boolean m2181j(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f2318i);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z11;
        boolean z12 = this.f2316g;
        if (z12) {
            z11 = m2178f(motionEvent) || !mo1867d();
        } else {
            z11 = m2179g(motionEvent) && mo1638c();
            if (z11) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f2313d.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f2316g = z11;
        return z11 || z12;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f2316g = false;
        this.f2317h = -1;
        Runnable runnable = this.f2314e;
        if (runnable != null) {
            this.f2313d.removeCallbacks(runnable);
        }
    }
}
