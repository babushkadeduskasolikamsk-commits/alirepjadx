package m10;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;

/* renamed from: m10.c */
/* loaded from: classes5.dex */
public abstract class AbstractC19018c extends AbstractC19020e {

    /* renamed from: d */
    public Runnable f55397d;

    /* renamed from: e */
    public OverScroller f55398e;

    /* renamed from: f */
    public boolean f55399f;

    /* renamed from: g */
    public int f55400g;

    /* renamed from: h */
    public int f55401h;

    /* renamed from: i */
    public int f55402i;

    /* renamed from: j */
    public VelocityTracker f55403j;

    /* renamed from: m10.c$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final CoordinatorLayout f55404a;

        /* renamed from: b */
        public final View f55405b;

        public a(CoordinatorLayout coordinatorLayout, View view) {
            this.f55404a = coordinatorLayout;
            this.f55405b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f55405b == null || (overScroller = AbstractC19018c.this.f55398e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC19018c.this.mo37780R(this.f55404a, this.f55405b);
                return;
            }
            AbstractC19018c abstractC19018c = AbstractC19018c.this;
            abstractC19018c.m60987T(this.f55404a, this.f55405b, abstractC19018c.f55398e.getCurrY());
            ViewCompat.m7286q0(this.f55405b, this);
        }
    }

    public AbstractC19018c() {
        this.f55400g = -1;
        this.f55402i = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo6532H(androidx.coordinatorlayout.widget.CoordinatorLayout r10, android.view.View r11, android.view.MotionEvent r12) {
        /*
            r9 = this;
            int r1 = r12.getActionMasked()
            r6 = -1
            r7 = 0
            r8 = 1
            if (r1 == r8) goto L4d
            r3 = 2
            if (r1 == r3) goto L2d
            r2 = 3
            if (r1 == r2) goto L71
            r2 = 6
            if (r1 == r2) goto L13
            goto L4b
        L13:
            int r1 = r12.getActionIndex()
            if (r1 != 0) goto L1b
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            int r2 = r12.getPointerId(r1)
            r9.f55400g = r2
            float r1 = r12.getY(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r2
            int r1 = (int) r1
            r9.f55401h = r1
            goto L4b
        L2d:
            int r1 = r9.f55400g
            int r1 = r12.findPointerIndex(r1)
            if (r1 != r6) goto L36
            return r7
        L36:
            float r1 = r12.getY(r1)
            int r1 = (int) r1
            int r3 = r9.f55401h
            int r3 = r3 - r1
            r9.f55401h = r1
            int r4 = r9.mo37777O(r11)
            r5 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r0.m60986S(r1, r2, r3, r4, r5)
        L4b:
            r1 = 0
            goto L80
        L4d:
            android.view.VelocityTracker r1 = r9.f55403j
            if (r1 == 0) goto L71
            r1.addMovement(r12)
            android.view.VelocityTracker r1 = r9.f55403j
            r3 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r3)
            android.view.VelocityTracker r1 = r9.f55403j
            int r3 = r9.f55400g
            float r5 = r1.getYVelocity(r3)
            int r1 = r9.mo37778P(r11)
            int r3 = -r1
            r4 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r0.m60985N(r1, r2, r3, r4, r5)
            r1 = 1
            goto L72
        L71:
            r1 = 0
        L72:
            r9.f55399f = r7
            r9.f55400g = r6
            android.view.VelocityTracker r2 = r9.f55403j
            if (r2 == 0) goto L80
            r2.recycle()
            r2 = 0
            r9.f55403j = r2
        L80:
            android.view.VelocityTracker r2 = r9.f55403j
            if (r2 == 0) goto L87
            r2.addMovement(r12)
        L87:
            boolean r2 = r9.f55399f
            if (r2 != 0) goto L8f
            if (r1 == 0) goto L8e
            goto L8f
        L8e:
            return r7
        L8f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: m10.AbstractC19018c.mo6532H(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: L */
    public abstract boolean mo37776L(View view);

    /* renamed from: M */
    public final void m60984M() {
        if (this.f55403j == null) {
            this.f55403j = VelocityTracker.obtain();
        }
    }

    /* renamed from: N */
    public final boolean m60985N(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, float f11) {
        Runnable runnable = this.f55397d;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f55397d = null;
        }
        if (this.f55398e == null) {
            this.f55398e = new OverScroller(view.getContext());
        }
        this.f55398e.fling(0, mo37812I(), 0, Math.round(f11), 0, 0, i11, i12);
        if (!this.f55398e.computeScrollOffset()) {
            mo37780R(coordinatorLayout, view);
            return false;
        }
        a aVar = new a(coordinatorLayout, view);
        this.f55397d = aVar;
        ViewCompat.m7286q0(view, aVar);
        return true;
    }

    /* renamed from: O */
    public abstract int mo37777O(View view);

    /* renamed from: P */
    public abstract int mo37778P(View view);

    /* renamed from: Q */
    public abstract int mo37779Q();

    /* renamed from: R */
    public abstract void mo37780R(CoordinatorLayout coordinatorLayout, View view);

    /* renamed from: S */
    public final int m60986S(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13) {
        return mo37781U(coordinatorLayout, view, mo37779Q() - i11, i12, i13);
    }

    /* renamed from: T */
    public int m60987T(CoordinatorLayout coordinatorLayout, View view, int i11) {
        return mo37781U(coordinatorLayout, view, i11, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: U */
    public abstract int mo37781U(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: o */
    public boolean mo6543o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f55402i < 0) {
            this.f55402i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f55399f) {
            int i11 = this.f55400g;
            if (i11 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i11)) == -1) {
                return false;
            }
            int y11 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y11 - this.f55401h) > this.f55402i) {
                this.f55401h = y11;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f55400g = -1;
            int x11 = (int) motionEvent.getX();
            int y12 = (int) motionEvent.getY();
            boolean z11 = mo37776L(view) && coordinatorLayout.m6486B(view, x11, y12);
            this.f55399f = z11;
            if (z11) {
                this.f55401h = y12;
                this.f55400g = motionEvent.getPointerId(0);
                m60984M();
                OverScroller overScroller = this.f55398e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f55398e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f55403j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public AbstractC19018c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55400g = -1;
        this.f55402i = -1;
    }
}
