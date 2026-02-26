package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* renamed from: androidx.core.view.q */
/* loaded from: classes.dex */
public class C1698q {

    /* renamed from: a */
    public ViewParent f6420a;

    /* renamed from: b */
    public ViewParent f6421b;

    /* renamed from: c */
    public final View f6422c;

    /* renamed from: d */
    public boolean f6423d;

    /* renamed from: e */
    public int[] f6424e;

    public C1698q(View view) {
        this.f6422c = view;
    }

    /* renamed from: a */
    public boolean m7678a(float f11, float f12, boolean z11) {
        ViewParent viewParentM7685h;
        if (!m7689l() || (viewParentM7685h = m7685h(0)) == null) {
            return false;
        }
        return AbstractC1679g0.m7596a(viewParentM7685h, this.f6422c, f11, f12, z11);
    }

    /* renamed from: b */
    public boolean m7679b(float f11, float f12) {
        ViewParent viewParentM7685h;
        if (!m7689l() || (viewParentM7685h = m7685h(0)) == null) {
            return false;
        }
        return AbstractC1679g0.m7597b(viewParentM7685h, this.f6422c, f11, f12);
    }

    /* renamed from: c */
    public boolean m7680c(int i11, int i12, int[] iArr, int[] iArr2) {
        return m7681d(i11, i12, iArr, iArr2, 0);
    }

    /* renamed from: d */
    public boolean m7681d(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        ViewParent viewParentM7685h;
        int i14;
        int i15;
        if (!m7689l() || (viewParentM7685h = m7685h(i13)) == null) {
            return false;
        }
        if (i11 == 0 && i12 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f6422c.getLocationInWindow(iArr2);
            i14 = iArr2[0];
            i15 = iArr2[1];
        } else {
            i14 = 0;
            i15 = 0;
        }
        if (iArr == null) {
            iArr = m7686i();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        AbstractC1679g0.m7598c(viewParentM7685h, this.f6422c, i11, i12, iArr3, i13);
        if (iArr2 != null) {
            this.f6422c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i14;
            iArr2[1] = iArr2[1] - i15;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* renamed from: e */
    public void m7682e(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        m7684g(i11, i12, i13, i14, iArr, i15, iArr2);
    }

    /* renamed from: f */
    public boolean m7683f(int i11, int i12, int i13, int i14, int[] iArr) {
        return m7684g(i11, i12, i13, i14, iArr, 0, null);
    }

    /* renamed from: g */
    public final boolean m7684g(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        ViewParent viewParentM7685h;
        int i16;
        int i17;
        int[] iArr3;
        if (!m7689l() || (viewParentM7685h = m7685h(i15)) == null) {
            return false;
        }
        if (i11 == 0 && i12 == 0 && i13 == 0 && i14 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f6422c.getLocationInWindow(iArr);
            i16 = iArr[0];
            i17 = iArr[1];
        } else {
            i16 = 0;
            i17 = 0;
        }
        if (iArr2 == null) {
            int[] iArrM7686i = m7686i();
            iArrM7686i[0] = 0;
            iArrM7686i[1] = 0;
            iArr3 = iArrM7686i;
        } else {
            iArr3 = iArr2;
        }
        AbstractC1679g0.m7599d(viewParentM7685h, this.f6422c, i11, i12, i13, i14, i15, iArr3);
        if (iArr != null) {
            this.f6422c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i16;
            iArr[1] = iArr[1] - i17;
        }
        return true;
    }

    /* renamed from: h */
    public final ViewParent m7685h(int i11) {
        if (i11 == 0) {
            return this.f6420a;
        }
        if (i11 != 1) {
            return null;
        }
        return this.f6421b;
    }

    /* renamed from: i */
    public final int[] m7686i() {
        if (this.f6424e == null) {
            this.f6424e = new int[2];
        }
        return this.f6424e;
    }

    /* renamed from: j */
    public boolean m7687j() {
        return m7688k(0);
    }

    /* renamed from: k */
    public boolean m7688k(int i11) {
        return m7685h(i11) != null;
    }

    /* renamed from: l */
    public boolean m7689l() {
        return this.f6423d;
    }

    /* renamed from: m */
    public void m7690m(boolean z11) {
        if (this.f6423d) {
            ViewCompat.m7261e1(this.f6422c);
        }
        this.f6423d = z11;
    }

    /* renamed from: n */
    public final void m7691n(int i11, ViewParent viewParent) {
        if (i11 == 0) {
            this.f6420a = viewParent;
        } else {
            if (i11 != 1) {
                return;
            }
            this.f6421b = viewParent;
        }
    }

    /* renamed from: o */
    public boolean m7692o(int i11) {
        return m7693p(i11, 0);
    }

    /* renamed from: p */
    public boolean m7693p(int i11, int i12) {
        if (m7688k(i12)) {
            return true;
        }
        if (!m7689l()) {
            return false;
        }
        View view = this.f6422c;
        for (ViewParent parent = this.f6422c.getParent(); parent != null; parent = parent.getParent()) {
            if (AbstractC1679g0.m7601f(parent, view, this.f6422c, i11, i12)) {
                m7691n(i12, parent);
                AbstractC1679g0.m7600e(parent, view, this.f6422c, i11, i12);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: q */
    public void m7694q() {
        m7695r(0);
    }

    /* renamed from: r */
    public void m7695r(int i11) {
        ViewParent viewParentM7685h = m7685h(i11);
        if (viewParentM7685h != null) {
            AbstractC1679g0.m7602g(viewParentM7685h, this.f6422c, i11);
            m7691n(i11, null);
        }
    }
}
