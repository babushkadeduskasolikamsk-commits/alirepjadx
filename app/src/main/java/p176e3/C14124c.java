package p176e3;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* renamed from: e3.c */
/* loaded from: classes.dex */
public class C14124c {

    /* renamed from: x */
    public static final Interpolator f41751x = new a();

    /* renamed from: a */
    public int f41752a;

    /* renamed from: b */
    public int f41753b;

    /* renamed from: d */
    public float[] f41755d;

    /* renamed from: e */
    public float[] f41756e;

    /* renamed from: f */
    public float[] f41757f;

    /* renamed from: g */
    public float[] f41758g;

    /* renamed from: h */
    public int[] f41759h;

    /* renamed from: i */
    public int[] f41760i;

    /* renamed from: j */
    public int[] f41761j;

    /* renamed from: k */
    public int f41762k;

    /* renamed from: l */
    public VelocityTracker f41763l;

    /* renamed from: m */
    public float f41764m;

    /* renamed from: n */
    public float f41765n;

    /* renamed from: o */
    public int f41766o;

    /* renamed from: p */
    public final int f41767p;

    /* renamed from: q */
    public int f41768q;

    /* renamed from: r */
    public OverScroller f41769r;

    /* renamed from: s */
    public final c f41770s;

    /* renamed from: t */
    public View f41771t;

    /* renamed from: u */
    public boolean f41772u;

    /* renamed from: v */
    public final ViewGroup f41773v;

    /* renamed from: c */
    public int f41754c = -1;

    /* renamed from: w */
    public final Runnable f41774w = new b();

    /* renamed from: e3.c$a */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12 = f11 - 1.0f;
            return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    }

    /* renamed from: e3.c$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C14124c.this.m49966L(0);
        }
    }

    public C14124c(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f41773v = viewGroup;
        this.f41770s = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i11 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f41767p = i11;
        this.f41766o = i11;
        this.f41753b = viewConfiguration.getScaledTouchSlop();
        this.f41764m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f41765n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f41769r = new OverScroller(context, f41751x);
    }

    /* renamed from: o */
    public static C14124c m49953o(ViewGroup viewGroup, float f11, c cVar) {
        C14124c c14124cM49954p = m49954p(viewGroup, cVar);
        c14124cM49954p.f41753b = (int) (c14124cM49954p.f41753b * (1.0f / f11));
        return c14124cM49954p;
    }

    /* renamed from: p */
    public static C14124c m49954p(ViewGroup viewGroup, c cVar) {
        return new C14124c(viewGroup.getContext(), viewGroup, cVar);
    }

    /* renamed from: A */
    public int m49955A() {
        return this.f41753b;
    }

    /* renamed from: B */
    public int m49956B() {
        return this.f41752a;
    }

    /* renamed from: C */
    public boolean m49957C(int i11, int i12) {
        return m49960F(this.f41771t, i11, i12);
    }

    /* renamed from: D */
    public boolean m49958D(int i11) {
        return ((1 << i11) & this.f41762k) != 0;
    }

    /* renamed from: E */
    public final boolean m49959E(int i11) {
        if (m49958D(i11)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i11 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* renamed from: F */
    public boolean m49960F(View view, int i11, int i12) {
        return view != null && i11 >= view.getLeft() && i11 < view.getRight() && i12 >= view.getTop() && i12 < view.getBottom();
    }

    /* renamed from: G */
    public void m49961G(MotionEvent motionEvent) {
        int i11;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m49975b();
        }
        if (this.f41763l == null) {
            this.f41763l = VelocityTracker.obtain();
        }
        this.f41763l.addMovement(motionEvent);
        int i12 = 0;
        if (actionMasked == 0) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM49992u = m49992u((int) x11, (int) y11);
            m49964J(x11, y11, pointerId);
            m49973S(viewM49992u, pointerId);
            int i13 = this.f41759h[pointerId];
            int i14 = this.f41768q;
            if ((i13 & i14) != 0) {
                this.f41770s.mo9160h(i13 & i14, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f41752a == 1) {
                m49962H();
            }
            m49975b();
            return;
        }
        if (actionMasked == 2) {
            if (this.f41752a == 1) {
                if (m49959E(this.f41754c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f41754c);
                    float x12 = motionEvent.getX(iFindPointerIndex);
                    float y12 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f41757f;
                    int i15 = this.f41754c;
                    int i16 = (int) (x12 - fArr[i15]);
                    int i17 = (int) (y12 - this.f41758g[i15]);
                    m49990s(this.f41771t.getLeft() + i16, this.f41771t.getTop() + i17, i16, i17);
                    m49965K(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i12 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i12);
                if (m49959E(pointerId2)) {
                    float x13 = motionEvent.getX(i12);
                    float y13 = motionEvent.getY(i12);
                    float f11 = x13 - this.f41755d[pointerId2];
                    float f12 = y13 - this.f41756e[pointerId2];
                    m49963I(f11, f12, pointerId2);
                    if (this.f41752a != 1) {
                        View viewM49992u2 = m49992u((int) x13, (int) y13);
                        if (m49980g(viewM49992u2, f11, f12) && m49973S(viewM49992u2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i12++;
            }
            m49965K(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f41752a == 1) {
                m49988q(0.0f, 0.0f);
            }
            m49975b();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x14 = motionEvent.getX(actionIndex);
            float y14 = motionEvent.getY(actionIndex);
            m49964J(x14, y14, pointerId3);
            if (this.f41752a != 0) {
                if (m49957C((int) x14, (int) y14)) {
                    m49973S(this.f41771t, pointerId3);
                    return;
                }
                return;
            } else {
                m49973S(m49992u((int) x14, (int) y14), pointerId3);
                int i18 = this.f41759h[pointerId3];
                int i19 = this.f41768q;
                if ((i18 & i19) != 0) {
                    this.f41770s.mo9160h(i18 & i19, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f41752a == 1 && pointerId4 == this.f41754c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i12 >= pointerCount2) {
                    i11 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i12);
                if (pointerId5 != this.f41754c) {
                    View viewM49992u3 = m49992u((int) motionEvent.getX(i12), (int) motionEvent.getY(i12));
                    View view = this.f41771t;
                    if (viewM49992u3 == view && m49973S(view, pointerId5)) {
                        i11 = this.f41754c;
                        break;
                    }
                }
                i12++;
            }
            if (i11 == -1) {
                m49962H();
            }
        }
        m49984k(pointerId4);
    }

    /* renamed from: H */
    public final void m49962H() {
        this.f41763l.computeCurrentVelocity(1000, this.f41764m);
        m49988q(m49981h(this.f41763l.getXVelocity(this.f41754c), this.f41765n, this.f41764m), m49981h(this.f41763l.getYVelocity(this.f41754c), this.f41765n, this.f41764m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [e3.c$c] */
    /* renamed from: I */
    public final void m49963I(float f11, float f12, int i11) {
        boolean zM49977d = m49977d(f11, f12, i11, 1);
        boolean z11 = zM49977d;
        if (m49977d(f12, f11, i11, 4)) {
            z11 = (zM49977d ? 1 : 0) | 4;
        }
        boolean z12 = z11;
        if (m49977d(f11, f12, i11, 2)) {
            z12 = (z11 ? 1 : 0) | 2;
        }
        ?? r02 = z12;
        if (m49977d(f12, f11, i11, 8)) {
            r02 = (z12 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f41760i;
            iArr[i11] = iArr[i11] | r02;
            this.f41770s.mo9158f(r02, i11);
        }
    }

    /* renamed from: J */
    public final void m49964J(float f11, float f12, int i11) {
        m49991t(i11);
        float[] fArr = this.f41755d;
        this.f41757f[i11] = f11;
        fArr[i11] = f11;
        float[] fArr2 = this.f41756e;
        this.f41758g[i11] = f12;
        fArr2[i11] = f12;
        this.f41759h[i11] = m49997z((int) f11, (int) f12);
        this.f41762k |= 1 << i11;
    }

    /* renamed from: K */
    public final void m49965K(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            int pointerId = motionEvent.getPointerId(i11);
            if (m49959E(pointerId)) {
                float x11 = motionEvent.getX(i11);
                float y11 = motionEvent.getY(i11);
                this.f41757f[pointerId] = x11;
                this.f41758g[pointerId] = y11;
            }
        }
    }

    /* renamed from: L */
    public void m49966L(int i11) {
        this.f41773v.removeCallbacks(this.f41774w);
        if (this.f41752a != i11) {
            this.f41752a = i11;
            this.f41770s.mo9162j(i11);
            if (this.f41752a == 0) {
                this.f41771t = null;
            }
        }
    }

    /* renamed from: M */
    public void m49967M(int i11) {
        this.f41766o = i11;
    }

    /* renamed from: N */
    public void m49968N(int i11) {
        this.f41768q = i11;
    }

    /* renamed from: O */
    public void m49969O(float f11) {
        this.f41765n = f11;
    }

    /* renamed from: P */
    public boolean m49970P(int i11, int i12) {
        if (this.f41772u) {
            return m49993v(i11, i12, (int) this.f41763l.getXVelocity(this.f41754c), (int) this.f41763l.getYVelocity(this.f41754c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m49971Q(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p176e3.C14124c.m49971Q(android.view.MotionEvent):boolean");
    }

    /* renamed from: R */
    public boolean m49972R(View view, int i11, int i12) {
        this.f41771t = view;
        this.f41754c = -1;
        boolean zM49993v = m49993v(i11, i12, 0, 0);
        if (!zM49993v && this.f41752a == 0 && this.f41771t != null) {
            this.f41771t = null;
        }
        return zM49993v;
    }

    /* renamed from: S */
    public boolean m49973S(View view, int i11) {
        if (view == this.f41771t && this.f41754c == i11) {
            return true;
        }
        if (view == null || !this.f41770s.mo9165m(view, i11)) {
            return false;
        }
        this.f41754c = i11;
        m49976c(view, i11);
        return true;
    }

    /* renamed from: a */
    public void m49974a() {
        m49975b();
        if (this.f41752a == 2) {
            int currX = this.f41769r.getCurrX();
            int currY = this.f41769r.getCurrY();
            this.f41769r.abortAnimation();
            int currX2 = this.f41769r.getCurrX();
            int currY2 = this.f41769r.getCurrY();
            this.f41770s.mo9163k(this.f41771t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m49966L(0);
    }

    /* renamed from: b */
    public void m49975b() {
        this.f41754c = -1;
        m49983j();
        VelocityTracker velocityTracker = this.f41763l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f41763l = null;
        }
    }

    /* renamed from: c */
    public void m49976c(View view, int i11) {
        if (view.getParent() == this.f41773v) {
            this.f41771t = view;
            this.f41754c = i11;
            this.f41770s.mo9161i(view, i11);
            m49966L(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f41773v + ")");
    }

    /* renamed from: d */
    public final boolean m49977d(float f11, float f12, int i11, int i12) {
        float fAbs = Math.abs(f11);
        float fAbs2 = Math.abs(f12);
        if ((this.f41759h[i11] & i12) == i12 && (this.f41768q & i12) != 0 && (this.f41761j[i11] & i12) != i12 && (this.f41760i[i11] & i12) != i12) {
            int i13 = this.f41753b;
            if (fAbs > i13 || fAbs2 > i13) {
                if (fAbs < fAbs2 * 0.5f && this.f41770s.mo9159g(i12)) {
                    int[] iArr = this.f41761j;
                    iArr[i11] = iArr[i11] | i12;
                    return false;
                }
                if ((this.f41760i[i11] & i12) == 0 && fAbs > this.f41753b) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    public boolean m49978e(int i11) {
        int length = this.f41755d.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (m49979f(i11, i12)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m49979f(int i11, int i12) {
        if (!m49958D(i12)) {
            return false;
        }
        boolean z11 = (i11 & 1) == 1;
        boolean z12 = (i11 & 2) == 2;
        float f11 = this.f41757f[i12] - this.f41755d[i12];
        float f12 = this.f41758g[i12] - this.f41756e[i12];
        if (!z11 || !z12) {
            return z11 ? Math.abs(f11) > ((float) this.f41753b) : z12 && Math.abs(f12) > ((float) this.f41753b);
        }
        float f13 = (f11 * f11) + (f12 * f12);
        int i13 = this.f41753b;
        return f13 > ((float) (i13 * i13));
    }

    /* renamed from: g */
    public final boolean m49980g(View view, float f11, float f12) {
        if (view == null) {
            return false;
        }
        boolean z11 = this.f41770s.mo9157d(view) > 0;
        boolean z12 = this.f41770s.mo18080e(view) > 0;
        if (!z11 || !z12) {
            return z11 ? Math.abs(f11) > ((float) this.f41753b) : z12 && Math.abs(f12) > ((float) this.f41753b);
        }
        float f13 = (f11 * f11) + (f12 * f12);
        int i11 = this.f41753b;
        return f13 > ((float) (i11 * i11));
    }

    /* renamed from: h */
    public final float m49981h(float f11, float f12, float f13) {
        float fAbs = Math.abs(f11);
        if (fAbs < f12) {
            return 0.0f;
        }
        return fAbs > f13 ? f11 > 0.0f ? f13 : -f13 : f11;
    }

    /* renamed from: i */
    public final int m49982i(int i11, int i12, int i13) {
        int iAbs = Math.abs(i11);
        if (iAbs < i12) {
            return 0;
        }
        return iAbs > i13 ? i11 > 0 ? i13 : -i13 : i11;
    }

    /* renamed from: j */
    public final void m49983j() {
        float[] fArr = this.f41755d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f41756e, 0.0f);
        Arrays.fill(this.f41757f, 0.0f);
        Arrays.fill(this.f41758g, 0.0f);
        Arrays.fill(this.f41759h, 0);
        Arrays.fill(this.f41760i, 0);
        Arrays.fill(this.f41761j, 0);
        this.f41762k = 0;
    }

    /* renamed from: k */
    public final void m49984k(int i11) {
        if (this.f41755d == null || !m49958D(i11)) {
            return;
        }
        this.f41755d[i11] = 0.0f;
        this.f41756e[i11] = 0.0f;
        this.f41757f[i11] = 0.0f;
        this.f41758g[i11] = 0.0f;
        this.f41759h[i11] = 0;
        this.f41760i[i11] = 0;
        this.f41761j[i11] = 0;
        this.f41762k = (~(1 << i11)) & this.f41762k;
    }

    /* renamed from: l */
    public final int m49985l(int i11, int i12, int i13) {
        if (i11 == 0) {
            return 0;
        }
        int width = this.f41773v.getWidth();
        float f11 = width / 2;
        float fM49989r = f11 + (m49989r(Math.min(1.0f, Math.abs(i11) / width)) * f11);
        int iAbs = Math.abs(i12);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM49989r / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i11) / i13) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: m */
    public final int m49986m(View view, int i11, int i12, int i13, int i14) {
        float f11;
        float f12;
        float f13;
        float f14;
        int iM49982i = m49982i(i13, (int) this.f41765n, (int) this.f41764m);
        int iM49982i2 = m49982i(i14, (int) this.f41765n, (int) this.f41764m);
        int iAbs = Math.abs(i11);
        int iAbs2 = Math.abs(i12);
        int iAbs3 = Math.abs(iM49982i);
        int iAbs4 = Math.abs(iM49982i2);
        int i15 = iAbs3 + iAbs4;
        int i16 = iAbs + iAbs2;
        if (iM49982i != 0) {
            f11 = iAbs3;
            f12 = i15;
        } else {
            f11 = iAbs;
            f12 = i16;
        }
        float f15 = f11 / f12;
        if (iM49982i2 != 0) {
            f13 = iAbs4;
            f14 = i15;
        } else {
            f13 = iAbs2;
            f14 = i16;
        }
        return (int) ((m49985l(i11, iM49982i, this.f41770s.mo9157d(view)) * f15) + (m49985l(i12, iM49982i2, this.f41770s.mo18080e(view)) * (f13 / f14)));
    }

    /* renamed from: n */
    public boolean m49987n(boolean z11) {
        if (this.f41752a == 2) {
            boolean zComputeScrollOffset = this.f41769r.computeScrollOffset();
            int currX = this.f41769r.getCurrX();
            int currY = this.f41769r.getCurrY();
            int left = currX - this.f41771t.getLeft();
            int top = currY - this.f41771t.getTop();
            if (left != 0) {
                ViewCompat.m7270i0(this.f41771t, left);
            }
            if (top != 0) {
                ViewCompat.m7272j0(this.f41771t, top);
            }
            if (left != 0 || top != 0) {
                this.f41770s.mo9163k(this.f41771t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f41769r.getFinalX() && currY == this.f41769r.getFinalY()) {
                this.f41769r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z11) {
                    this.f41773v.post(this.f41774w);
                } else {
                    m49966L(0);
                }
            }
        }
        return this.f41752a == 2;
    }

    /* renamed from: q */
    public final void m49988q(float f11, float f12) {
        this.f41772u = true;
        this.f41770s.mo9164l(this.f41771t, f11, f12);
        this.f41772u = false;
        if (this.f41752a == 1) {
            m49966L(0);
        }
    }

    /* renamed from: r */
    public final float m49989r(float f11) {
        return (float) Math.sin((f11 - 0.5f) * 0.47123894f);
    }

    /* renamed from: s */
    public final void m49990s(int i11, int i12, int i13, int i14) {
        int left = this.f41771t.getLeft();
        int top = this.f41771t.getTop();
        if (i13 != 0) {
            i11 = this.f41770s.mo9155a(this.f41771t, i11, i13);
            ViewCompat.m7270i0(this.f41771t, i11 - left);
        }
        int i15 = i11;
        if (i14 != 0) {
            i12 = this.f41770s.mo9156b(this.f41771t, i12, i14);
            ViewCompat.m7272j0(this.f41771t, i12 - top);
        }
        int i16 = i12;
        if (i13 == 0 && i14 == 0) {
            return;
        }
        this.f41770s.mo9163k(this.f41771t, i15, i16, i15 - left, i16 - top);
    }

    /* renamed from: t */
    public final void m49991t(int i11) {
        float[] fArr = this.f41755d;
        if (fArr == null || fArr.length <= i11) {
            int i12 = i11 + 1;
            float[] fArr2 = new float[i12];
            float[] fArr3 = new float[i12];
            float[] fArr4 = new float[i12];
            float[] fArr5 = new float[i12];
            int[] iArr = new int[i12];
            int[] iArr2 = new int[i12];
            int[] iArr3 = new int[i12];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f41756e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f41757f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f41758g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f41759h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f41760i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f41761j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f41755d = fArr2;
            this.f41756e = fArr3;
            this.f41757f = fArr4;
            this.f41758g = fArr5;
            this.f41759h = iArr;
            this.f41760i = iArr2;
            this.f41761j = iArr3;
        }
    }

    /* renamed from: u */
    public View m49992u(int i11, int i12) {
        for (int childCount = this.f41773v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f41773v.getChildAt(this.f41770s.m49998c(childCount));
            if (i11 >= childAt.getLeft() && i11 < childAt.getRight() && i12 >= childAt.getTop() && i12 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: v */
    public final boolean m49993v(int i11, int i12, int i13, int i14) {
        int left = this.f41771t.getLeft();
        int top = this.f41771t.getTop();
        int i15 = i11 - left;
        int i16 = i12 - top;
        if (i15 == 0 && i16 == 0) {
            this.f41769r.abortAnimation();
            m49966L(0);
            return false;
        }
        this.f41769r.startScroll(left, top, i15, i16, m49986m(this.f41771t, i15, i16, i13, i14));
        m49966L(2);
        return true;
    }

    /* renamed from: w */
    public View m49994w() {
        return this.f41771t;
    }

    /* renamed from: x */
    public int m49995x() {
        return this.f41767p;
    }

    /* renamed from: y */
    public int m49996y() {
        return this.f41766o;
    }

    /* renamed from: z */
    public final int m49997z(int i11, int i12) {
        int i13 = i11 < this.f41773v.getLeft() + this.f41766o ? 1 : 0;
        if (i12 < this.f41773v.getTop() + this.f41766o) {
            i13 |= 4;
        }
        if (i11 > this.f41773v.getRight() - this.f41766o) {
            i13 |= 2;
        }
        return i12 > this.f41773v.getBottom() - this.f41766o ? i13 | 8 : i13;
    }

    /* renamed from: e3.c$c */
    public static abstract class c {
        /* renamed from: a */
        public abstract int mo9155a(View view, int i11, int i12);

        /* renamed from: b */
        public abstract int mo9156b(View view, int i11, int i12);

        /* renamed from: d */
        public int mo9157d(View view) {
            return 0;
        }

        /* renamed from: e */
        public int mo18080e(View view) {
            return 0;
        }

        /* renamed from: g */
        public boolean mo9159g(int i11) {
            return false;
        }

        /* renamed from: j */
        public abstract void mo9162j(int i11);

        /* renamed from: k */
        public abstract void mo9163k(View view, int i11, int i12, int i13, int i14);

        /* renamed from: l */
        public abstract void mo9164l(View view, float f11, float f12);

        /* renamed from: m */
        public abstract boolean mo9165m(View view, int i11);

        /* renamed from: c */
        public int m49998c(int i11) {
            return i11;
        }

        /* renamed from: f */
        public void mo9158f(int i11, int i12) {
        }

        /* renamed from: h */
        public void mo9160h(int i11, int i12) {
        }

        /* renamed from: i */
        public void mo9161i(View view, int i11) {
        }
    }
}
