package p176e3;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.C1392h0;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.ArrayList;
import java.util.List;
import p007a3.AbstractC0080a0;
import p007a3.C0105y;
import p007a3.C0106z;
import p176e3.AbstractC14123b;

/* renamed from: e3.a */
/* loaded from: classes3.dex */
public abstract class AbstractC14122a extends C1665a {

    /* renamed from: n */
    public static final Rect f41733n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o */
    public static final AbstractC14123b.a f41734o = new a();

    /* renamed from: p */
    public static final AbstractC14123b.b f41735p = new b();

    /* renamed from: h */
    public final AccessibilityManager f41740h;

    /* renamed from: i */
    public final View f41741i;

    /* renamed from: j */
    public c f41742j;

    /* renamed from: d */
    public final Rect f41736d = new Rect();

    /* renamed from: e */
    public final Rect f41737e = new Rect();

    /* renamed from: f */
    public final Rect f41738f = new Rect();

    /* renamed from: g */
    public final int[] f41739g = new int[2];

    /* renamed from: k */
    public int f41743k = Integer.MIN_VALUE;

    /* renamed from: l */
    public int f41744l = Integer.MIN_VALUE;

    /* renamed from: m */
    public int f41745m = Integer.MIN_VALUE;

    /* renamed from: e3.a$a */
    public class a implements AbstractC14123b.a {
        @Override // p176e3.AbstractC14123b.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo49932a(C0105y c0105y, Rect rect) {
            c0105y.m326m(rect);
        }
    }

    /* renamed from: e3.a$b */
    public class b implements AbstractC14123b.b {
        @Override // p176e3.AbstractC14123b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C0105y mo49934a(C1392h0 c1392h0, int i11) {
            return (C0105y) c1392h0.m5539q(i11);
        }

        @Override // p176e3.AbstractC14123b.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int mo49935b(C1392h0 c1392h0) {
            return c1392h0.m5538p();
        }
    }

    /* renamed from: e3.a$c */
    public class c extends C0106z {
        public c() {
        }

        @Override // p007a3.C0106z
        /* renamed from: b */
        public C0105y mo370b(int i11) {
            return C0105y.m254b0(AbstractC14122a.this.m49908J(i11));
        }

        @Override // p007a3.C0106z
        /* renamed from: d */
        public C0105y mo372d(int i11) {
            int i12 = i11 == 2 ? AbstractC14122a.this.f41743k : AbstractC14122a.this.f41744l;
            if (i12 == Integer.MIN_VALUE) {
                return null;
            }
            return mo370b(i12);
        }

        @Override // p007a3.C0106z
        /* renamed from: f */
        public boolean mo374f(int i11, int i12, Bundle bundle) {
            return AbstractC14122a.this.m49912R(i11, i12, bundle);
        }
    }

    public AbstractC14122a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f41741i = view;
        this.f41740h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (ViewCompat.m7205F(view) == 0) {
            ViewCompat.m7220M0(view, 1);
        }
    }

    /* renamed from: D */
    public static Rect m49901D(View view, int i11, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i11 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i11 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i11 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i11 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    /* renamed from: H */
    public static int m49902H(int i11) {
        if (i11 == 19) {
            return 33;
        }
        if (i11 != 21) {
            return i11 != 22 ? 130 : 66;
        }
        return 17;
    }

    /* renamed from: A */
    public final int m49903A() {
        return this.f41744l;
    }

    /* renamed from: B */
    public abstract int mo38500B(float f11, float f12);

    /* renamed from: C */
    public abstract void mo38501C(List list);

    /* renamed from: E */
    public final void m49904E(int i11) {
        m49905F(i11, 0);
    }

    /* renamed from: F */
    public final void m49905F(int i11, int i12) {
        ViewParent parent;
        if (i11 == Integer.MIN_VALUE || !this.f41740h.isEnabled() || (parent = this.f41741i.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventM49922q = m49922q(i11, 2048);
        AccessibilityEventCompat.m7547b(accessibilityEventM49922q, i12);
        parent.requestSendAccessibilityEvent(this.f41741i, accessibilityEventM49922q);
    }

    /* renamed from: G */
    public final boolean m49906G(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f41741i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f41741i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    /* renamed from: I */
    public final boolean m49907I(int i11, Rect rect) {
        C0105y c0105y;
        C1392h0 c1392h0M49930y = m49930y();
        int i12 = this.f41744l;
        C0105y c0105y2 = i12 == Integer.MIN_VALUE ? null : (C0105y) c1392h0M49930y.m5530e(i12);
        if (i11 == 1 || i11 == 2) {
            c0105y = (C0105y) AbstractC14123b.m49941d(c1392h0M49930y, f41735p, f41734o, c0105y2, i11, ViewCompat.m7209H(this.f41741i) == 1, false);
        } else {
            if (i11 != 17 && i11 != 33 && i11 != 66 && i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i13 = this.f41744l;
            if (i13 != Integer.MIN_VALUE) {
                m49931z(i13, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m49901D(this.f41741i, i11, rect2);
            }
            c0105y = (C0105y) AbstractC14123b.m49940c(c1392h0M49930y, f41735p, f41734o, c0105y2, rect2, i11);
        }
        return m49916V(c0105y != null ? c1392h0M49930y.m5534l(c1392h0M49930y.m5533j(c0105y)) : Integer.MIN_VALUE);
    }

    /* renamed from: J */
    public C0105y m49908J(int i11) {
        return i11 == -1 ? m49926u() : m49925t(i11);
    }

    /* renamed from: K */
    public final void m49909K(boolean z11, int i11, Rect rect) {
        int i12 = this.f41744l;
        if (i12 != Integer.MIN_VALUE) {
            m49920o(i12);
        }
        if (z11) {
            m49907I(i11, rect);
        }
    }

    /* renamed from: L */
    public abstract boolean mo38502L(int i11, int i12, Bundle bundle);

    /* renamed from: P */
    public abstract void mo38504P(int i11, C0105y c0105y);

    /* renamed from: R */
    public boolean m49912R(int i11, int i12, Bundle bundle) {
        return i11 != -1 ? m49913S(i11, i12, bundle) : m49914T(i12, bundle);
    }

    /* renamed from: S */
    public final boolean m49913S(int i11, int i12, Bundle bundle) {
        return i12 != 1 ? i12 != 2 ? i12 != 64 ? i12 != 128 ? mo38502L(i11, i12, bundle) : m49919n(i11) : m49915U(i11) : m49920o(i11) : m49916V(i11);
    }

    /* renamed from: T */
    public final boolean m49914T(int i11, Bundle bundle) {
        return ViewCompat.m7280n0(this.f41741i, i11, bundle);
    }

    /* renamed from: U */
    public final boolean m49915U(int i11) {
        int i12;
        if (!this.f41740h.isEnabled() || !this.f41740h.isTouchExplorationEnabled() || (i12 = this.f41743k) == i11) {
            return false;
        }
        if (i12 != Integer.MIN_VALUE) {
            m49919n(i12);
        }
        this.f41743k = i11;
        this.f41741i.invalidate();
        m49917W(i11, 32768);
        return true;
    }

    /* renamed from: V */
    public final boolean m49916V(int i11) {
        int i12;
        if ((!this.f41741i.isFocused() && !this.f41741i.requestFocus()) || (i12 = this.f41744l) == i11) {
            return false;
        }
        if (i12 != Integer.MIN_VALUE) {
            m49920o(i12);
        }
        if (i11 == Integer.MIN_VALUE) {
            return false;
        }
        this.f41744l = i11;
        mo38505Q(i11, true);
        m49917W(i11, 8);
        return true;
    }

    /* renamed from: W */
    public final boolean m49917W(int i11, int i12) {
        ViewParent parent;
        if (i11 == Integer.MIN_VALUE || !this.f41740h.isEnabled() || (parent = this.f41741i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f41741i, m49922q(i11, i12));
    }

    /* renamed from: X */
    public final void m49918X(int i11) {
        int i12 = this.f41745m;
        if (i12 == i11) {
            return;
        }
        this.f41745m = i11;
        m49917W(i11, 128);
        m49917W(i12, 256);
    }

    @Override // androidx.core.view.C1665a
    /* renamed from: b */
    public C0106z mo7527b(View view) {
        if (this.f41742j == null) {
            this.f41742j = new c();
        }
        return this.f41742j;
    }

    @Override // androidx.core.view.C1665a
    /* renamed from: f */
    public void mo7530f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo7530f(view, accessibilityEvent);
        m49910M(accessibilityEvent);
    }

    @Override // androidx.core.view.C1665a
    /* renamed from: g */
    public void mo7531g(View view, C0105y c0105y) {
        super.mo7531g(view, c0105y);
        mo38503O(c0105y);
    }

    /* renamed from: n */
    public final boolean m49919n(int i11) {
        if (this.f41743k != i11) {
            return false;
        }
        this.f41743k = Integer.MIN_VALUE;
        this.f41741i.invalidate();
        m49917W(i11, 65536);
        return true;
    }

    /* renamed from: o */
    public final boolean m49920o(int i11) {
        if (this.f41744l != i11) {
            return false;
        }
        this.f41744l = Integer.MIN_VALUE;
        mo38505Q(i11, false);
        m49917W(i11, 8);
        return true;
    }

    /* renamed from: p */
    public final boolean m49921p() {
        int i11 = this.f41744l;
        return i11 != Integer.MIN_VALUE && mo38502L(i11, 16, null);
    }

    /* renamed from: q */
    public final AccessibilityEvent m49922q(int i11, int i12) {
        return i11 != -1 ? m49923r(i11, i12) : m49924s(i12);
    }

    /* renamed from: r */
    public final AccessibilityEvent m49923r(int i11, int i12) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i12);
        C0105y c0105yM49908J = m49908J(i11);
        accessibilityEventObtain.getText().add(c0105yM49908J.m262C());
        accessibilityEventObtain.setContentDescription(c0105yM49908J.m339t());
        accessibilityEventObtain.setScrollable(c0105yM49908J.m300V());
        accessibilityEventObtain.setPassword(c0105yM49908J.m298U());
        accessibilityEventObtain.setEnabled(c0105yM49908J.m286O());
        accessibilityEventObtain.setChecked(c0105yM49908J.m280L());
        m49911N(i11, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(c0105yM49908J.m334q());
        AbstractC0080a0.m221c(accessibilityEventObtain, this.f41741i, i11);
        accessibilityEventObtain.setPackageName(this.f41741i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    /* renamed from: s */
    public final AccessibilityEvent m49924s(int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        this.f41741i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    /* renamed from: t */
    public final C0105y m49925t(int i11) {
        C0105y c0105yM253a0 = C0105y.m253a0();
        c0105yM253a0.m342u0(true);
        c0105yM253a0.m346w0(true);
        c0105yM253a0.m331o0("android.view.View");
        Rect rect = f41733n;
        c0105yM253a0.m321j0(rect);
        c0105yM253a0.m323k0(rect);
        c0105yM253a0.m271G0(this.f41741i);
        mo38504P(i11, c0105yM253a0);
        if (c0105yM253a0.m262C() == null && c0105yM253a0.m339t() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        c0105yM253a0.m326m(this.f41737e);
        if (this.f41737e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iM322k = c0105yM253a0.m322k();
        if ((iM322k & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iM322k & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        c0105yM253a0.m267E0(this.f41741i.getContext().getPackageName());
        c0105yM253a0.m289P0(this.f41741i, i11);
        if (this.f41743k == i11) {
            c0105yM253a0.m318h0(true);
            c0105yM253a0.m306a(128);
        } else {
            c0105yM253a0.m318h0(false);
            c0105yM253a0.m306a(64);
        }
        boolean z11 = this.f41744l == i11;
        if (z11) {
            c0105yM253a0.m306a(2);
        } else if (c0105yM253a0.m288P()) {
            c0105yM253a0.m306a(1);
        }
        c0105yM253a0.m348x0(z11);
        this.f41741i.getLocationOnScreen(this.f41739g);
        c0105yM253a0.m328n(this.f41736d);
        if (this.f41736d.equals(rect)) {
            c0105yM253a0.m326m(this.f41736d);
            if (c0105yM253a0.f151b != -1) {
                C0105y c0105yM253a02 = C0105y.m253a0();
                for (int i12 = c0105yM253a0.f151b; i12 != -1; i12 = c0105yM253a02.f151b) {
                    c0105yM253a02.m273H0(this.f41741i, -1);
                    c0105yM253a02.m321j0(f41733n);
                    mo38504P(i12, c0105yM253a02);
                    c0105yM253a02.m326m(this.f41737e);
                    Rect rect2 = this.f41736d;
                    Rect rect3 = this.f41737e;
                    rect2.offset(rect3.left, rect3.top);
                }
                c0105yM253a02.m312e0();
            }
            this.f41736d.offset(this.f41739g[0] - this.f41741i.getScrollX(), this.f41739g[1] - this.f41741i.getScrollY());
        }
        if (this.f41741i.getLocalVisibleRect(this.f41738f)) {
            this.f41738f.offset(this.f41739g[0] - this.f41741i.getScrollX(), this.f41739g[1] - this.f41741i.getScrollY());
            if (this.f41736d.intersect(this.f41738f)) {
                c0105yM253a0.m323k0(this.f41736d);
                if (m49906G(this.f41736d)) {
                    c0105yM253a0.m299U0(true);
                }
            }
        }
        return c0105yM253a0;
    }

    /* renamed from: u */
    public final C0105y m49926u() {
        C0105y c0105yM255c0 = C0105y.m255c0(this.f41741i);
        ViewCompat.m7276l0(this.f41741i, c0105yM255c0);
        ArrayList arrayList = new ArrayList();
        mo38501C(arrayList);
        if (c0105yM255c0.m332p() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            c0105yM255c0.m309d(this.f41741i, ((Integer) arrayList.get(i11)).intValue());
        }
        return c0105yM255c0;
    }

    /* renamed from: v */
    public final boolean m49927v(MotionEvent motionEvent) {
        if (this.f41740h.isEnabled() && this.f41740h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f41745m == Integer.MIN_VALUE) {
                    return false;
                }
                m49918X(Integer.MIN_VALUE);
                return true;
            }
            int iMo38500B = mo38500B(motionEvent.getX(), motionEvent.getY());
            m49918X(iMo38500B);
            if (iMo38500B != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m49928w(android.view.KeyEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L5d
            int r0 = r7.getKeyCode()
            r3 = 61
            r4 = 0
            if (r0 == r3) goto L46
            r3 = 66
            if (r0 == r3) goto L36
            switch(r0) {
                case 19: goto L19;
                case 20: goto L19;
                case 21: goto L19;
                case 22: goto L19;
                case 23: goto L36;
                default: goto L18;
            }
        L18:
            goto L5d
        L19:
            boolean r3 = r7.hasNoModifiers()
            if (r3 == 0) goto L5d
            int r0 = m49902H(r0)
            int r7 = r7.getRepeatCount()
            int r7 = r7 + r2
            r3 = 0
        L29:
            if (r1 >= r7) goto L35
            boolean r5 = r6.m49907I(r0, r4)
            if (r5 == 0) goto L35
            int r1 = r1 + 1
            r3 = 1
            goto L29
        L35:
            return r3
        L36:
            boolean r0 = r7.hasNoModifiers()
            if (r0 == 0) goto L5d
            int r7 = r7.getRepeatCount()
            if (r7 != 0) goto L5d
            r6.m49921p()
            return r2
        L46:
            boolean r0 = r7.hasNoModifiers()
            if (r0 == 0) goto L52
            r7 = 2
            boolean r7 = r6.m49907I(r7, r4)
            return r7
        L52:
            boolean r7 = r7.hasModifiers(r2)
            if (r7 == 0) goto L5d
            boolean r7 = r6.m49907I(r2, r4)
            return r7
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p176e3.AbstractC14122a.m49928w(android.view.KeyEvent):boolean");
    }

    /* renamed from: x */
    public final int m49929x() {
        return this.f41743k;
    }

    /* renamed from: y */
    public final C1392h0 m49930y() {
        ArrayList arrayList = new ArrayList();
        mo38501C(arrayList);
        C1392h0 c1392h0 = new C1392h0();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            c1392h0.m5535m(((Integer) arrayList.get(i11)).intValue(), m49925t(((Integer) arrayList.get(i11)).intValue()));
        }
        return c1392h0;
    }

    /* renamed from: z */
    public final void m49931z(int i11, Rect rect) {
        m49908J(i11).m326m(rect);
    }

    /* renamed from: M */
    public void m49910M(AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: O */
    public void mo38503O(C0105y c0105y) {
    }

    /* renamed from: N */
    public void m49911N(int i11, AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: Q */
    public void mo38505Q(int i11, boolean z11) {
    }
}
