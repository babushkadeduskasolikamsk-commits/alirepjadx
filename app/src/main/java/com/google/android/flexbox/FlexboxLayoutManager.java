package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC2612s;
import androidx.recyclerview.widget.C2606m;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.C8893c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements InterfaceC8891a, RecyclerView.AbstractC2580v.b {

    /* renamed from: z */
    public static final Rect f27758z = new Rect();

    /* renamed from: a */
    public int f27759a;

    /* renamed from: b */
    public int f27760b;

    /* renamed from: c */
    public int f27761c;

    /* renamed from: d */
    public int f27762d;

    /* renamed from: e */
    public boolean f27763e;

    /* renamed from: f */
    public boolean f27764f;

    /* renamed from: i */
    public RecyclerView.C2577s f27767i;

    /* renamed from: j */
    public RecyclerView.C2581w f27768j;

    /* renamed from: k */
    public C8890c f27769k;

    /* renamed from: m */
    public AbstractC2612s f27771m;

    /* renamed from: n */
    public AbstractC2612s f27772n;

    /* renamed from: o */
    public SavedState f27773o;

    /* renamed from: t */
    public boolean f27778t;

    /* renamed from: v */
    public final Context f27780v;

    /* renamed from: w */
    public View f27781w;

    /* renamed from: g */
    public List f27765g = new ArrayList();

    /* renamed from: h */
    public final C8893c f27766h = new C8893c(this);

    /* renamed from: l */
    public C8889b f27770l = new C8889b();

    /* renamed from: p */
    public int f27774p = -1;

    /* renamed from: q */
    public int f27775q = Integer.MIN_VALUE;

    /* renamed from: r */
    public int f27776r = Integer.MIN_VALUE;

    /* renamed from: s */
    public int f27777s = Integer.MIN_VALUE;

    /* renamed from: u */
    public SparseArray f27779u = new SparseArray();

    /* renamed from: x */
    public int f27782x = -1;

    /* renamed from: y */
    public C8893c.b f27783y = new C8893c.b();

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$b */
    public class C8889b {

        /* renamed from: a */
        public int f27795a;

        /* renamed from: b */
        public int f27796b;

        /* renamed from: c */
        public int f27797c;

        /* renamed from: d */
        public int f27798d;

        /* renamed from: e */
        public boolean f27799e;

        /* renamed from: f */
        public boolean f27800f;

        /* renamed from: g */
        public boolean f27801g;

        public C8889b() {
            this.f27798d = 0;
        }

        /* renamed from: q */
        public final void m33749q() {
            if (FlexboxLayoutManager.this.mo33656n() || !FlexboxLayoutManager.this.f27763e) {
                this.f27797c = this.f27799e ? FlexboxLayoutManager.this.f27771m.mo12459i() : FlexboxLayoutManager.this.f27771m.mo12463m();
            } else {
                this.f27797c = this.f27799e ? FlexboxLayoutManager.this.f27771m.mo12459i() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f27771m.mo12463m();
            }
        }

        /* renamed from: r */
        public final void m33750r(View view) {
            if (FlexboxLayoutManager.this.mo33656n() || !FlexboxLayoutManager.this.f27763e) {
                if (this.f27799e) {
                    this.f27797c = FlexboxLayoutManager.this.f27771m.mo12454d(view) + FlexboxLayoutManager.this.f27771m.m12465o();
                } else {
                    this.f27797c = FlexboxLayoutManager.this.f27771m.mo12457g(view);
                }
            } else if (this.f27799e) {
                this.f27797c = FlexboxLayoutManager.this.f27771m.mo12457g(view) + FlexboxLayoutManager.this.f27771m.m12465o();
            } else {
                this.f27797c = FlexboxLayoutManager.this.f27771m.mo12454d(view);
            }
            this.f27795a = FlexboxLayoutManager.this.getPosition(view);
            this.f27801g = false;
            int i11 = FlexboxLayoutManager.this.f27766h.f27831c[this.f27795a];
            this.f27796b = i11 != -1 ? i11 : 0;
            if (FlexboxLayoutManager.this.f27765g.size() > this.f27796b) {
                this.f27795a = ((C8892b) FlexboxLayoutManager.this.f27765g.get(this.f27796b)).f27827o;
            }
        }

        /* renamed from: s */
        public final void m33751s() {
            this.f27795a = -1;
            this.f27796b = -1;
            this.f27797c = Integer.MIN_VALUE;
            this.f27800f = false;
            this.f27801g = false;
            if (FlexboxLayoutManager.this.mo33656n()) {
                if (FlexboxLayoutManager.this.f27760b == 0) {
                    this.f27799e = FlexboxLayoutManager.this.f27759a == 1;
                    return;
                } else {
                    this.f27799e = FlexboxLayoutManager.this.f27760b == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f27760b == 0) {
                this.f27799e = FlexboxLayoutManager.this.f27759a == 3;
            } else {
                this.f27799e = FlexboxLayoutManager.this.f27760b == 2;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f27795a + ", mFlexLinePosition=" + this.f27796b + ", mCoordinate=" + this.f27797c + ", mPerpendicularCoordinate=" + this.f27798d + ", mLayoutFromEnd=" + this.f27799e + ", mValid=" + this.f27800f + ", mAssignedFromSavedState=" + this.f27801g + '}';
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$c */
    public static class C8890c {

        /* renamed from: a */
        public int f27803a;

        /* renamed from: b */
        public boolean f27804b;

        /* renamed from: c */
        public int f27805c;

        /* renamed from: d */
        public int f27806d;

        /* renamed from: e */
        public int f27807e;

        /* renamed from: f */
        public int f27808f;

        /* renamed from: g */
        public int f27809g;

        /* renamed from: h */
        public int f27810h;

        /* renamed from: i */
        public int f27811i;

        /* renamed from: j */
        public boolean f27812j;

        public C8890c() {
            this.f27810h = 1;
            this.f27811i = 1;
        }

        /* renamed from: i */
        public static /* synthetic */ int m33760i(C8890c c8890c) {
            int i11 = c8890c.f27805c;
            c8890c.f27805c = i11 + 1;
            return i11;
        }

        /* renamed from: j */
        public static /* synthetic */ int m33761j(C8890c c8890c) {
            int i11 = c8890c.f27805c;
            c8890c.f27805c = i11 - 1;
            return i11;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f27803a + ", mFlexLinePosition=" + this.f27805c + ", mPosition=" + this.f27806d + ", mOffset=" + this.f27807e + ", mScrollingOffset=" + this.f27808f + ", mLastScrollDelta=" + this.f27809g + ", mItemDirection=" + this.f27810h + ", mLayoutDirection=" + this.f27811i + '}';
        }

        /* renamed from: w */
        public final boolean m33774w(RecyclerView.C2581w c2581w, List list) {
            int i11;
            int i12 = this.f27806d;
            return i12 >= 0 && i12 < c2581w.m12074c() && (i11 = this.f27805c) >= 0 && i11 < list.size();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i11, i12);
        int i13 = properties.f9155a;
        if (i13 != 0) {
            if (i13 == 1) {
                if (properties.f9157c) {
                    m33711h0(3);
                } else {
                    m33711h0(2);
                }
            }
        } else if (properties.f9157c) {
            m33711h0(1);
        } else {
            m33711h0(0);
        }
        m33712i0(1);
        m33710g0(4);
        setAutoMeasureEnabled(true);
        this.f27780v = context;
    }

    /* renamed from: D */
    private int m33671D(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iM12074c = c2581w.m12074c();
        m33687G();
        View viewM33689I = m33689I(iM12074c);
        View viewM33691K = m33691K(iM12074c);
        if (c2581w.m12074c() == 0 || viewM33689I == null || viewM33691K == null) {
            return 0;
        }
        return Math.min(this.f27771m.mo12464n(), this.f27771m.mo12454d(viewM33691K) - this.f27771m.mo12457g(viewM33689I));
    }

    /* renamed from: E */
    private int m33672E(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iM12074c = c2581w.m12074c();
        View viewM33689I = m33689I(iM12074c);
        View viewM33691K = m33691K(iM12074c);
        if (c2581w.m12074c() != 0 && viewM33689I != null && viewM33691K != null) {
            int position = getPosition(viewM33689I);
            int position2 = getPosition(viewM33691K);
            int iAbs = Math.abs(this.f27771m.mo12454d(viewM33691K) - this.f27771m.mo12457g(viewM33689I));
            int i11 = this.f27766h.f27831c[position];
            if (i11 != 0 && i11 != -1) {
                return Math.round((i11 * (iAbs / ((r4[position2] - i11) + 1))) + (this.f27771m.mo12463m() - this.f27771m.mo12457g(viewM33689I)));
            }
        }
        return 0;
    }

    /* renamed from: F */
    private int m33673F(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iM12074c = c2581w.m12074c();
        View viewM33689I = m33689I(iM12074c);
        View viewM33691K = m33691K(iM12074c);
        if (c2581w.m12074c() == 0 || viewM33689I == null || viewM33691K == null) {
            return 0;
        }
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.f27771m.mo12454d(viewM33691K) - this.f27771m.mo12457g(viewM33689I)) / ((findLastVisibleItemPosition() - iFindFirstVisibleItemPosition) + 1)) * c2581w.m12074c());
    }

    /* renamed from: O */
    private int m33674O(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, boolean z11) {
        int iM33699V;
        int iMo12459i;
        if (mo33656n() || !this.f27763e) {
            int iMo12459i2 = this.f27771m.mo12459i() - i11;
            if (iMo12459i2 <= 0) {
                return 0;
            }
            iM33699V = -m33699V(-iMo12459i2, c2577s, c2581w);
        } else {
            int iMo12463m = i11 - this.f27771m.mo12463m();
            if (iMo12463m <= 0) {
                return 0;
            }
            iM33699V = m33699V(iMo12463m, c2577s, c2581w);
        }
        int i12 = i11 + iM33699V;
        if (!z11 || (iMo12459i = this.f27771m.mo12459i() - i12) <= 0) {
            return iM33699V;
        }
        this.f27771m.mo12468r(iMo12459i);
        return iMo12459i + iM33699V;
    }

    /* renamed from: P */
    private int m33675P(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, boolean z11) {
        int iM33699V;
        int iMo12463m;
        if (mo33656n() || !this.f27763e) {
            int iMo12463m2 = i11 - this.f27771m.mo12463m();
            if (iMo12463m2 <= 0) {
                return 0;
            }
            iM33699V = -m33699V(iMo12463m2, c2577s, c2581w);
        } else {
            int iMo12459i = this.f27771m.mo12459i() - i11;
            if (iMo12459i <= 0) {
                return 0;
            }
            iM33699V = m33699V(-iMo12459i, c2577s, c2581w);
        }
        int i12 = i11 + iM33699V;
        if (!z11 || (iMo12463m = i12 - this.f27771m.mo12463m()) <= 0) {
            return iM33699V;
        }
        this.f27771m.mo12468r(-iMo12463m);
        return iM33699V - iMo12463m;
    }

    /* renamed from: R */
    private View m33676R() {
        return getChildAt(0);
    }

    private void ensureLayoutState() {
        if (this.f27769k == null) {
            this.f27769k = new C8890c();
        }
    }

    private void recycleChildren(RecyclerView.C2577s c2577s, int i11, int i12) {
        while (i12 >= i11) {
            removeAndRecycleViewAt(i12, c2577s);
            i12--;
        }
    }

    /* renamed from: s */
    public static boolean m33677s(int i11, int i12, int i13) {
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        if (i13 > 0 && i11 != i13) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i11;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i11;
        }
        return true;
    }

    private boolean shouldMeasureChild(View view, int i11, int i12, RecyclerView.C2571m c2571m) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && m33677s(view.getWidth(), i11, ((ViewGroup.MarginLayoutParams) c2571m).width) && m33677s(view.getHeight(), i12, ((ViewGroup.MarginLayoutParams) c2571m).height)) ? false : true;
    }

    /* renamed from: A */
    public final boolean m33684A(View view, int i11) {
        return (mo33656n() || !this.f27763e) ? this.f27771m.mo12457g(view) >= this.f27771m.mo12458h() - i11 : this.f27771m.mo12454d(view) <= i11;
    }

    /* renamed from: B */
    public final boolean m33685B(View view, int i11) {
        return (mo33656n() || !this.f27763e) ? this.f27771m.mo12454d(view) <= i11 : this.f27771m.mo12458h() - this.f27771m.mo12457g(view) <= i11;
    }

    /* renamed from: C */
    public final void m33686C() {
        this.f27765g.clear();
        this.f27770l.m33751s();
        this.f27770l.f27798d = 0;
    }

    /* renamed from: G */
    public final void m33687G() {
        if (this.f27771m != null) {
            return;
        }
        if (mo33656n()) {
            if (this.f27760b == 0) {
                this.f27771m = AbstractC2612s.m12451a(this);
                this.f27772n = AbstractC2612s.m12453c(this);
                return;
            } else {
                this.f27771m = AbstractC2612s.m12453c(this);
                this.f27772n = AbstractC2612s.m12451a(this);
                return;
            }
        }
        if (this.f27760b == 0) {
            this.f27771m = AbstractC2612s.m12453c(this);
            this.f27772n = AbstractC2612s.m12451a(this);
        } else {
            this.f27771m = AbstractC2612s.m12451a(this);
            this.f27772n = AbstractC2612s.m12453c(this);
        }
    }

    /* renamed from: H */
    public final int m33688H(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, C8890c c8890c) {
        if (c8890c.f27808f != Integer.MIN_VALUE) {
            if (c8890c.f27803a < 0) {
                c8890c.f27808f += c8890c.f27803a;
            }
            m33705b0(c2577s, c8890c);
        }
        int i11 = c8890c.f27803a;
        int iM33775a = c8890c.f27803a;
        boolean zMo33656n = mo33656n();
        int iM33702Y = 0;
        while (true) {
            if ((iM33775a <= 0 && !this.f27769k.f27804b) || !c8890c.m33774w(c2581w, this.f27765g)) {
                break;
            }
            C8892b c8892b = (C8892b) this.f27765g.get(c8890c.f27805c);
            c8890c.f27806d = c8892b.f27827o;
            iM33702Y += m33702Y(c8892b, c8890c);
            if (zMo33656n || !this.f27763e) {
                c8890c.f27807e += c8892b.m33775a() * c8890c.f27811i;
            } else {
                c8890c.f27807e -= c8892b.m33775a() * c8890c.f27811i;
            }
            iM33775a -= c8892b.m33775a();
        }
        c8890c.f27803a -= iM33702Y;
        if (c8890c.f27808f != Integer.MIN_VALUE) {
            c8890c.f27808f += iM33702Y;
            if (c8890c.f27803a < 0) {
                c8890c.f27808f += c8890c.f27803a;
            }
            m33705b0(c2577s, c8890c);
        }
        return i11 - c8890c.f27803a;
    }

    /* renamed from: I */
    public final View m33689I(int i11) {
        View viewM33694N = m33694N(0, getChildCount(), i11);
        if (viewM33694N == null) {
            return null;
        }
        int i12 = this.f27766h.f27831c[getPosition(viewM33694N)];
        if (i12 == -1) {
            return null;
        }
        return m33690J(viewM33694N, (C8892b) this.f27765g.get(i12));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m33690J(android.view.View r6, com.google.android.flexbox.C8892b r7) {
        /*
            r5 = this;
            boolean r0 = r5.mo33656n()
            int r7 = r7.f27820h
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.getChildAt(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.f27763e
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.recyclerview.widget.s r3 = r5.f27771m
            int r3 = r3.mo12454d(r6)
            androidx.recyclerview.widget.s r4 = r5.f27771m
            int r4 = r4.mo12454d(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.recyclerview.widget.s r3 = r5.f27771m
            int r3 = r3.mo12457g(r6)
            androidx.recyclerview.widget.s r4 = r5.f27771m
            int r4 = r4.mo12457g(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m33690J(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    /* renamed from: K */
    public final View m33691K(int i11) {
        View viewM33694N = m33694N(getChildCount() - 1, -1, i11);
        if (viewM33694N == null) {
            return null;
        }
        return m33692L(viewM33694N, (C8892b) this.f27765g.get(this.f27766h.f27831c[getPosition(viewM33694N)]));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m33692L(android.view.View r6, com.google.android.flexbox.C8892b r7) {
        /*
            r5 = this;
            boolean r0 = r5.mo33656n()
            int r1 = r5.getChildCount()
            int r1 = r1 + (-2)
            int r2 = r5.getChildCount()
            int r7 = r7.f27820h
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.getChildAt(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.f27763e
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.recyclerview.widget.s r3 = r5.f27771m
            int r3 = r3.mo12457g(r6)
            androidx.recyclerview.widget.s r4 = r5.f27771m
            int r4 = r4.mo12457g(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.recyclerview.widget.s r3 = r5.f27771m
            int r3 = r3.mo12454d(r6)
            androidx.recyclerview.widget.s r4 = r5.f27771m
            int r4 = r4.mo12454d(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m33692L(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    /* renamed from: M */
    public final View m33693M(int i11, int i12, boolean z11) {
        int i13 = i12 > i11 ? 1 : -1;
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (m33701X(childAt, z11)) {
                return childAt;
            }
            i11 += i13;
        }
        return null;
    }

    /* renamed from: N */
    public final View m33694N(int i11, int i12, int i13) {
        m33687G();
        ensureLayoutState();
        int iMo12463m = this.f27771m.mo12463m();
        int iMo12459i = this.f27771m.mo12459i();
        int i14 = i12 > i11 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            int position = getPosition(childAt);
            if (position >= 0 && position < i13) {
                if (((RecyclerView.C2571m) childAt.getLayoutParams()).m11987d()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f27771m.mo12457g(childAt) >= iMo12463m && this.f27771m.mo12454d(childAt) <= iMo12459i) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i11 += i14;
        }
        return view != null ? view : view2;
    }

    /* renamed from: Q */
    public final int m33695Q(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: S */
    public final int m33696S(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).leftMargin;
    }

    /* renamed from: T */
    public final int m33697T(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).rightMargin;
    }

    /* renamed from: U */
    public final int m33698U(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).topMargin;
    }

    /* renamed from: V */
    public final int m33699V(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0 || i11 == 0) {
            return 0;
        }
        m33687G();
        int i12 = 1;
        this.f27769k.f27812j = true;
        boolean z11 = !mo33656n() && this.f27763e;
        if (!z11 ? i11 <= 0 : i11 >= 0) {
            i12 = -1;
        }
        int iAbs = Math.abs(i11);
        m33718o0(i12, iAbs);
        int iM33688H = this.f27769k.f27808f + m33688H(c2577s, c2581w, this.f27769k);
        if (iM33688H < 0) {
            return 0;
        }
        if (z11) {
            if (iAbs > iM33688H) {
                i11 = (-i12) * iM33688H;
            }
        } else if (iAbs > iM33688H) {
            i11 = i12 * iM33688H;
        }
        this.f27771m.mo12468r(-i11);
        this.f27769k.f27809g = i11;
        return i11;
    }

    /* renamed from: W */
    public final int m33700W(int i11) {
        if (getChildCount() == 0 || i11 == 0) {
            return 0;
        }
        m33687G();
        boolean zMo33656n = mo33656n();
        View view = this.f27781w;
        int width = zMo33656n ? view.getWidth() : view.getHeight();
        int width2 = zMo33656n ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i11);
            if (i11 < 0) {
                return -Math.min((width2 + this.f27770l.f27798d) - width, iAbs);
            }
            if (this.f27770l.f27798d + i11 > 0) {
                return -this.f27770l.f27798d;
            }
        } else {
            if (i11 > 0) {
                return Math.min((width2 - this.f27770l.f27798d) - width, i11);
            }
            if (this.f27770l.f27798d + i11 < 0) {
                return -this.f27770l.f27798d;
            }
        }
        return i11;
    }

    /* renamed from: X */
    public final boolean m33701X(View view, boolean z11) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iM33696S = m33696S(view);
        int iM33698U = m33698U(view);
        int iM33697T = m33697T(view);
        int iM33695Q = m33695Q(view);
        return z11 ? (paddingLeft <= iM33696S && width >= iM33697T) && (paddingTop <= iM33698U && height >= iM33695Q) : (iM33696S >= width || iM33697T >= paddingLeft) && (iM33698U >= height || iM33695Q >= paddingTop);
    }

    /* renamed from: Y */
    public final int m33702Y(C8892b c8892b, C8890c c8890c) {
        return mo33656n() ? m33703Z(c8892b, c8890c) : m33704a0(c8892b, c8890c);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m33703Z(com.google.android.flexbox.C8892b r18, com.google.android.flexbox.FlexboxLayoutManager.C8890c r19) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m33703Z(com.google.android.flexbox.b, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m33704a0(com.google.android.flexbox.C8892b r21, com.google.android.flexbox.FlexboxLayoutManager.C8890c r22) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m33704a0(com.google.android.flexbox.b, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    /* renamed from: b0 */
    public final void m33705b0(RecyclerView.C2577s c2577s, C8890c c8890c) {
        if (c8890c.f27812j) {
            if (c8890c.f27811i == -1) {
                m33706c0(c2577s, c8890c);
            } else {
                m33707d0(c2577s, c8890c);
            }
        }
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: c */
    public void mo33645c(View view, int i11, int i12, C8892b c8892b) {
        calculateItemDecorationsForChild(view, f27758z);
        if (mo33656n()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            c8892b.f27817e += leftDecorationWidth;
            c8892b.f27818f += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            c8892b.f27817e += topDecorationHeight;
            c8892b.f27818f += topDecorationHeight;
        }
    }

    /* renamed from: c0 */
    public final void m33706c0(RecyclerView.C2577s c2577s, C8890c c8890c) {
        if (c8890c.f27808f < 0) {
            return;
        }
        this.f27771m.mo12458h();
        int unused = c8890c.f27808f;
        int childCount = getChildCount();
        if (childCount == 0) {
            return;
        }
        int i11 = childCount - 1;
        int i12 = this.f27766h.f27831c[getPosition(getChildAt(i11))];
        if (i12 == -1) {
            return;
        }
        C8892b c8892b = (C8892b) this.f27765g.get(i12);
        int i13 = i11;
        while (true) {
            if (i13 < 0) {
                break;
            }
            View childAt = getChildAt(i13);
            if (!m33684A(childAt, c8890c.f27808f)) {
                break;
            }
            if (c8892b.f27827o == getPosition(childAt)) {
                if (i12 <= 0) {
                    childCount = i13;
                    break;
                } else {
                    i12 += c8890c.f27811i;
                    c8892b = (C8892b) this.f27765g.get(i12);
                    childCount = i13;
                }
            }
            i13--;
        }
        recycleChildren(c2577s, childCount, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return !mo33656n() || getWidth() > this.f27781w.getWidth();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return mo33656n() || getHeight() > this.f27781w.getHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.C2571m c2571m) {
        return c2571m instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.C2581w c2581w) {
        return m33671D(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.C2581w c2581w) {
        m33672E(c2581w);
        return m33672E(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.C2581w c2581w) {
        return m33673F(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2580v.b
    public PointF computeScrollVectorForPosition(int i11) {
        if (getChildCount() == 0) {
            return null;
        }
        int i12 = i11 < getPosition(getChildAt(0)) ? -1 : 1;
        return mo33656n() ? new PointF(0.0f, i12) : new PointF(i12, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.C2581w c2581w) {
        return m33671D(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.C2581w c2581w) {
        return m33672E(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.C2581w c2581w) {
        return m33673F(c2581w);
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: d */
    public int mo33646d(int i11, int i12, int i13) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i12, i13, canScrollHorizontally());
    }

    /* renamed from: d0 */
    public final void m33707d0(RecyclerView.C2577s c2577s, C8890c c8890c) {
        int childCount;
        if (c8890c.f27808f >= 0 && (childCount = getChildCount()) != 0) {
            int i11 = this.f27766h.f27831c[getPosition(getChildAt(0))];
            int i12 = -1;
            if (i11 == -1) {
                return;
            }
            C8892b c8892b = (C8892b) this.f27765g.get(i11);
            int i13 = 0;
            while (true) {
                if (i13 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i13);
                if (!m33685B(childAt, c8890c.f27808f)) {
                    break;
                }
                if (c8892b.f27828p == getPosition(childAt)) {
                    if (i11 >= this.f27765g.size() - 1) {
                        i12 = i13;
                        break;
                    } else {
                        i11 += c8890c.f27811i;
                        c8892b = (C8892b) this.f27765g.get(i11);
                        i12 = i13;
                    }
                }
                i13++;
            }
            recycleChildren(c2577s, 0, i12);
        }
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: e */
    public View mo33647e(int i11) {
        View view = (View) this.f27779u.get(i11);
        return view != null ? view : this.f27767i.m12036o(i11);
    }

    /* renamed from: e0 */
    public final void m33708e0() {
        int heightMode = mo33656n() ? getHeightMode() : getWidthMode();
        this.f27769k.f27804b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    /* renamed from: f0 */
    public final void m33709f0() {
        int layoutDirection = getLayoutDirection();
        int i11 = this.f27759a;
        if (i11 == 0) {
            this.f27763e = layoutDirection == 1;
            this.f27764f = this.f27760b == 2;
            return;
        }
        if (i11 == 1) {
            this.f27763e = layoutDirection != 1;
            this.f27764f = this.f27760b == 2;
            return;
        }
        if (i11 == 2) {
            boolean z11 = layoutDirection == 1;
            this.f27763e = z11;
            if (this.f27760b == 2) {
                this.f27763e = !z11;
            }
            this.f27764f = false;
            return;
        }
        if (i11 != 3) {
            this.f27763e = false;
            this.f27764f = false;
            return;
        }
        boolean z12 = layoutDirection == 1;
        this.f27763e = z12;
        if (this.f27760b == 2) {
            this.f27763e = !z12;
        }
        this.f27764f = true;
    }

    public int findFirstVisibleItemPosition() {
        View viewM33693M = m33693M(0, getChildCount(), false);
        if (viewM33693M == null) {
            return -1;
        }
        return getPosition(viewM33693M);
    }

    public int findLastVisibleItemPosition() {
        View viewM33693M = m33693M(getChildCount() - 1, -1, false);
        if (viewM33693M == null) {
            return -1;
        }
        return getPosition(viewM33693M);
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: g */
    public int mo33649g(int i11, int i12, int i13) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i12, i13, canScrollVertically());
    }

    /* renamed from: g0 */
    public void m33710g0(int i11) {
        int i12 = this.f27762d;
        if (i12 != i11) {
            if (i12 == 4 || i11 == 4) {
                removeAllViews();
                m33686C();
            }
            this.f27762d = i11;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getAlignItems() {
        return this.f27762d;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getFlexDirection() {
        return this.f27759a;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getFlexItemCount() {
        return this.f27768j.m12074c();
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public List getFlexLinesInternal() {
        return this.f27765g;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getFlexWrap() {
        return this.f27760b;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getLargestMainSize() {
        if (this.f27765g.size() == 0) {
            return 0;
        }
        int size = this.f27765g.size();
        int iMax = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            iMax = Math.max(iMax, ((C8892b) this.f27765g.get(i11)).f27817e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getSumOfCrossSize() {
        int size = this.f27765g.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += ((C8892b) this.f27765g.get(i12)).f27819g;
        }
        return i11;
    }

    /* renamed from: h0 */
    public void m33711h0(int i11) {
        if (this.f27759a != i11) {
            removeAllViews();
            this.f27759a = i11;
            this.f27771m = null;
            this.f27772n = null;
            m33686C();
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: i */
    public int mo33651i(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (mo33656n()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    /* renamed from: i0 */
    public void m33712i0(int i11) {
        if (i11 == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i12 = this.f27760b;
        if (i12 != i11) {
            if (i12 == 0 || i11 == 0) {
                removeAllViews();
                m33686C();
            }
            this.f27760b = i11;
            this.f27771m = null;
            this.f27772n = null;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: j */
    public void mo33652j(C8892b c8892b) {
    }

    /* renamed from: j0 */
    public final boolean m33713j0(RecyclerView.C2581w c2581w, C8889b c8889b) {
        if (getChildCount() == 0) {
            return false;
        }
        View viewM33691K = c8889b.f27799e ? m33691K(c2581w.m12074c()) : m33689I(c2581w.m12074c());
        if (viewM33691K == null) {
            return false;
        }
        c8889b.m33750r(viewM33691K);
        if (c2581w.m12077f() || !supportsPredictiveItemAnimations()) {
            return true;
        }
        if (this.f27771m.mo12457g(viewM33691K) < this.f27771m.mo12459i() && this.f27771m.mo12454d(viewM33691K) >= this.f27771m.mo12463m()) {
            return true;
        }
        c8889b.f27797c = c8889b.f27799e ? this.f27771m.mo12459i() : this.f27771m.mo12463m();
        return true;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: k */
    public View mo33653k(int i11) {
        return mo33647e(i11);
    }

    /* renamed from: k0 */
    public final boolean m33714k0(RecyclerView.C2581w c2581w, C8889b c8889b, SavedState savedState) {
        int i11;
        if (!c2581w.m12077f() && (i11 = this.f27774p) != -1) {
            if (i11 >= 0 && i11 < c2581w.m12074c()) {
                c8889b.f27795a = this.f27774p;
                c8889b.f27796b = this.f27766h.f27831c[c8889b.f27795a];
                SavedState savedState2 = this.f27773o;
                if (savedState2 != null && savedState2.m33729g(c2581w.m12074c())) {
                    c8889b.f27797c = this.f27771m.mo12463m() + savedState.f27794b;
                    c8889b.f27801g = true;
                    c8889b.f27796b = -1;
                    return true;
                }
                if (this.f27775q != Integer.MIN_VALUE) {
                    if (mo33656n() || !this.f27763e) {
                        c8889b.f27797c = this.f27771m.mo12463m() + this.f27775q;
                    } else {
                        c8889b.f27797c = this.f27775q - this.f27771m.mo12460j();
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.f27774p);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0) {
                        c8889b.f27799e = this.f27774p < getPosition(getChildAt(0));
                    }
                    c8889b.m33749q();
                } else {
                    if (this.f27771m.mo12455e(viewFindViewByPosition) > this.f27771m.mo12464n()) {
                        c8889b.m33749q();
                        return true;
                    }
                    if (this.f27771m.mo12457g(viewFindViewByPosition) - this.f27771m.mo12463m() < 0) {
                        c8889b.f27797c = this.f27771m.mo12463m();
                        c8889b.f27799e = false;
                        return true;
                    }
                    if (this.f27771m.mo12459i() - this.f27771m.mo12454d(viewFindViewByPosition) < 0) {
                        c8889b.f27797c = this.f27771m.mo12459i();
                        c8889b.f27799e = true;
                        return true;
                    }
                    c8889b.f27797c = c8889b.f27799e ? this.f27771m.mo12454d(viewFindViewByPosition) + this.f27771m.m12465o() : this.f27771m.mo12457g(viewFindViewByPosition);
                }
                return true;
            }
            this.f27774p = -1;
            this.f27775q = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: l */
    public void mo33654l(int i11, View view) {
        this.f27779u.put(i11, view);
    }

    /* renamed from: l0 */
    public final void m33715l0(RecyclerView.C2581w c2581w, C8889b c8889b) {
        if (m33714k0(c2581w, c8889b, this.f27773o) || m33713j0(c2581w, c8889b)) {
            return;
        }
        c8889b.m33749q();
        c8889b.f27795a = 0;
        c8889b.f27796b = 0;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: m */
    public int mo33655m(View view, int i11, int i12) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (mo33656n()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    /* renamed from: m0 */
    public final void m33716m0(int i11) {
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
        if (i11 >= iFindLastVisibleItemPosition) {
            return;
        }
        int childCount = getChildCount();
        this.f27766h.m33823t(childCount);
        this.f27766h.m33824u(childCount);
        this.f27766h.m33822s(childCount);
        if (i11 >= this.f27766h.f27831c.length) {
            return;
        }
        this.f27782x = i11;
        View viewM33676R = m33676R();
        if (viewM33676R == null) {
            return;
        }
        if (iFindFirstVisibleItemPosition > i11 || i11 > iFindLastVisibleItemPosition) {
            this.f27774p = getPosition(viewM33676R);
            if (mo33656n() || !this.f27763e) {
                this.f27775q = this.f27771m.mo12457g(viewM33676R) - this.f27771m.mo12463m();
            } else {
                this.f27775q = this.f27771m.mo12454d(viewM33676R) + this.f27771m.mo12460j();
            }
        }
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: n */
    public boolean mo33656n() {
        int i11 = this.f27759a;
        return i11 == 0 || i11 == 1;
    }

    /* renamed from: n0 */
    public final void m33717n0(int i11) {
        int i12;
        int i13;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z11 = false;
        if (mo33656n()) {
            int i14 = this.f27776r;
            if (i14 != Integer.MIN_VALUE && i14 != width) {
                z11 = true;
            }
            i12 = this.f27769k.f27804b ? this.f27780v.getResources().getDisplayMetrics().heightPixels : this.f27769k.f27803a;
        } else {
            int i15 = this.f27777s;
            if (i15 != Integer.MIN_VALUE && i15 != height) {
                z11 = true;
            }
            i12 = this.f27769k.f27804b ? this.f27780v.getResources().getDisplayMetrics().widthPixels : this.f27769k.f27803a;
        }
        int i16 = i12;
        this.f27776r = width;
        this.f27777s = height;
        int i17 = this.f27782x;
        if (i17 == -1 && (this.f27774p != -1 || z11)) {
            if (this.f27770l.f27799e) {
                return;
            }
            this.f27765g.clear();
            this.f27783y.m33830a();
            if (mo33656n()) {
                this.f27766h.m33808e(this.f27783y, iMakeMeasureSpec, iMakeMeasureSpec2, i16, this.f27770l.f27795a, this.f27765g);
            } else {
                this.f27766h.m33811h(this.f27783y, iMakeMeasureSpec, iMakeMeasureSpec2, i16, this.f27770l.f27795a, this.f27765g);
            }
            this.f27765g = this.f27783y.f27834a;
            this.f27766h.m33819p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f27766h.m33801W();
            C8889b c8889b = this.f27770l;
            c8889b.f27796b = this.f27766h.f27831c[c8889b.f27795a];
            this.f27769k.f27805c = this.f27770l.f27796b;
            return;
        }
        int iMin = i17 != -1 ? Math.min(i17, this.f27770l.f27795a) : this.f27770l.f27795a;
        this.f27783y.m33830a();
        if (!mo33656n()) {
            i13 = iMin;
            if (this.f27765g.size() > 0) {
                this.f27766h.m33813j(this.f27765g, i13);
                iMin = i13;
                this.f27766h.m33805b(this.f27783y, iMakeMeasureSpec2, iMakeMeasureSpec, i16, iMin, this.f27770l.f27795a, this.f27765g);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                i13 = iMin;
            } else {
                this.f27766h.m33822s(i11);
                this.f27766h.m33810g(this.f27783y, iMakeMeasureSpec, iMakeMeasureSpec2, i16, 0, this.f27765g);
            }
        } else if (this.f27765g.size() > 0) {
            this.f27766h.m33813j(this.f27765g, iMin);
            this.f27766h.m33805b(this.f27783y, iMakeMeasureSpec, iMakeMeasureSpec2, i16, iMin, this.f27770l.f27795a, this.f27765g);
            i13 = iMin;
        } else {
            i13 = iMin;
            this.f27766h.m33822s(i11);
            this.f27766h.m33807d(this.f27783y, iMakeMeasureSpec, iMakeMeasureSpec2, i16, 0, this.f27765g);
        }
        this.f27765g = this.f27783y.f27834a;
        this.f27766h.m33820q(iMakeMeasureSpec, iMakeMeasureSpec2, i13);
        this.f27766h.m33802X(i13);
    }

    /* renamed from: o0 */
    public final void m33718o0(int i11, int i12) {
        this.f27769k.f27811i = i11;
        boolean zMo33656n = mo33656n();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z11 = !zMo33656n && this.f27763e;
        if (i11 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            this.f27769k.f27807e = this.f27771m.mo12454d(childAt);
            int position = getPosition(childAt);
            View viewM33692L = m33692L(childAt, (C8892b) this.f27765g.get(this.f27766h.f27831c[position]));
            this.f27769k.f27810h = 1;
            C8890c c8890c = this.f27769k;
            c8890c.f27806d = position + c8890c.f27810h;
            if (this.f27766h.f27831c.length <= this.f27769k.f27806d) {
                this.f27769k.f27805c = -1;
            } else {
                C8890c c8890c2 = this.f27769k;
                c8890c2.f27805c = this.f27766h.f27831c[c8890c2.f27806d];
            }
            if (z11) {
                this.f27769k.f27807e = this.f27771m.mo12457g(viewM33692L);
                this.f27769k.f27808f = (-this.f27771m.mo12457g(viewM33692L)) + this.f27771m.mo12463m();
                C8890c c8890c3 = this.f27769k;
                c8890c3.f27808f = c8890c3.f27808f >= 0 ? this.f27769k.f27808f : 0;
            } else {
                this.f27769k.f27807e = this.f27771m.mo12454d(viewM33692L);
                this.f27769k.f27808f = this.f27771m.mo12454d(viewM33692L) - this.f27771m.mo12459i();
            }
            if ((this.f27769k.f27805c == -1 || this.f27769k.f27805c > this.f27765g.size() - 1) && this.f27769k.f27806d <= getFlexItemCount()) {
                int i13 = i12 - this.f27769k.f27808f;
                this.f27783y.m33830a();
                if (i13 > 0) {
                    if (zMo33656n) {
                        this.f27766h.m33807d(this.f27783y, iMakeMeasureSpec, iMakeMeasureSpec2, i13, this.f27769k.f27806d, this.f27765g);
                    } else {
                        this.f27766h.m33810g(this.f27783y, iMakeMeasureSpec, iMakeMeasureSpec2, i13, this.f27769k.f27806d, this.f27765g);
                    }
                    this.f27766h.m33820q(iMakeMeasureSpec, iMakeMeasureSpec2, this.f27769k.f27806d);
                    this.f27766h.m33802X(this.f27769k.f27806d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            this.f27769k.f27807e = this.f27771m.mo12457g(childAt2);
            int position2 = getPosition(childAt2);
            View viewM33690J = m33690J(childAt2, (C8892b) this.f27765g.get(this.f27766h.f27831c[position2]));
            this.f27769k.f27810h = 1;
            int i14 = this.f27766h.f27831c[position2];
            if (i14 == -1) {
                i14 = 0;
            }
            if (i14 > 0) {
                this.f27769k.f27806d = position2 - ((C8892b) this.f27765g.get(i14 - 1)).m33776b();
            } else {
                this.f27769k.f27806d = -1;
            }
            this.f27769k.f27805c = i14 > 0 ? i14 - 1 : 0;
            if (z11) {
                this.f27769k.f27807e = this.f27771m.mo12454d(viewM33690J);
                this.f27769k.f27808f = this.f27771m.mo12454d(viewM33690J) - this.f27771m.mo12459i();
                C8890c c8890c4 = this.f27769k;
                c8890c4.f27808f = c8890c4.f27808f >= 0 ? this.f27769k.f27808f : 0;
            } else {
                this.f27769k.f27807e = this.f27771m.mo12457g(viewM33690J);
                this.f27769k.f27808f = (-this.f27771m.mo12457g(viewM33690J)) + this.f27771m.mo12463m();
            }
        }
        C8890c c8890c5 = this.f27769k;
        c8890c5.f27803a = i12 - c8890c5.f27808f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f27781w = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C2577s c2577s) {
        super.onDetachedFromWindow(recyclerView, c2577s);
        if (this.f27778t) {
            removeAndRecycleAllViews(c2577s);
            c2577s.m12024c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i11, int i12) {
        super.onItemsAdded(recyclerView, i11, i12);
        m33716m0(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i11, int i12, int i13) {
        super.onItemsMoved(recyclerView, i11, i12, i13);
        m33716m0(Math.min(i11, i12));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i11, int i12) {
        super.onItemsRemoved(recyclerView, i11, i12);
        m33716m0(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i11, int i12, Object obj) {
        super.onItemsUpdated(recyclerView, i11, i12, obj);
        m33716m0(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        int i11;
        int i12;
        this.f27767i = c2577s;
        this.f27768j = c2581w;
        int iM12074c = c2581w.m12074c();
        if (iM12074c == 0 && c2581w.m12077f()) {
            return;
        }
        m33709f0();
        m33687G();
        ensureLayoutState();
        this.f27766h.m33823t(iM12074c);
        this.f27766h.m33824u(iM12074c);
        this.f27766h.m33822s(iM12074c);
        this.f27769k.f27812j = false;
        SavedState savedState = this.f27773o;
        if (savedState != null && savedState.m33729g(iM12074c)) {
            this.f27774p = this.f27773o.f27793a;
        }
        if (!this.f27770l.f27800f || this.f27774p != -1 || this.f27773o != null) {
            this.f27770l.m33751s();
            m33715l0(c2581w, this.f27770l);
            this.f27770l.f27800f = true;
        }
        detachAndScrapAttachedViews(c2577s);
        if (this.f27770l.f27799e) {
            m33720q0(this.f27770l, false, true);
        } else {
            m33719p0(this.f27770l, false, true);
        }
        m33717n0(iM12074c);
        if (this.f27770l.f27799e) {
            m33688H(c2577s, c2581w, this.f27769k);
            i12 = this.f27769k.f27807e;
            m33719p0(this.f27770l, true, false);
            m33688H(c2577s, c2581w, this.f27769k);
            i11 = this.f27769k.f27807e;
        } else {
            m33688H(c2577s, c2581w, this.f27769k);
            i11 = this.f27769k.f27807e;
            m33720q0(this.f27770l, true, false);
            m33688H(c2577s, c2581w, this.f27769k);
            i12 = this.f27769k.f27807e;
        }
        if (getChildCount() > 0) {
            if (this.f27770l.f27799e) {
                m33675P(i12 + m33674O(i11, c2577s, c2581w, true), c2577s, c2581w, false);
            } else {
                m33674O(i11 + m33675P(i12, c2577s, c2581w, true), c2577s, c2581w, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.C2581w c2581w) {
        super.onLayoutCompleted(c2581w);
        this.f27773o = null;
        this.f27774p = -1;
        this.f27775q = Integer.MIN_VALUE;
        this.f27782x = -1;
        this.f27770l.m33751s();
        this.f27779u.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f27773o = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.f27773o != null) {
            return new SavedState(this.f27773o);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.m33730h();
            return savedState;
        }
        View viewM33676R = m33676R();
        savedState.f27793a = getPosition(viewM33676R);
        savedState.f27794b = this.f27771m.mo12457g(viewM33676R) - this.f27771m.mo12463m();
        return savedState;
    }

    /* renamed from: p0 */
    public final void m33719p0(C8889b c8889b, boolean z11, boolean z12) {
        if (z12) {
            m33708e0();
        } else {
            this.f27769k.f27804b = false;
        }
        if (mo33656n() || !this.f27763e) {
            this.f27769k.f27803a = this.f27771m.mo12459i() - c8889b.f27797c;
        } else {
            this.f27769k.f27803a = c8889b.f27797c - getPaddingRight();
        }
        this.f27769k.f27806d = c8889b.f27795a;
        this.f27769k.f27810h = 1;
        this.f27769k.f27811i = 1;
        this.f27769k.f27807e = c8889b.f27797c;
        this.f27769k.f27808f = Integer.MIN_VALUE;
        this.f27769k.f27805c = c8889b.f27796b;
        if (!z11 || this.f27765g.size() <= 1 || c8889b.f27796b < 0 || c8889b.f27796b >= this.f27765g.size() - 1) {
            return;
        }
        C8892b c8892b = (C8892b) this.f27765g.get(c8889b.f27796b);
        C8890c.m33760i(this.f27769k);
        this.f27769k.f27806d += c8892b.m33776b();
    }

    /* renamed from: q0 */
    public final void m33720q0(C8889b c8889b, boolean z11, boolean z12) {
        if (z12) {
            m33708e0();
        } else {
            this.f27769k.f27804b = false;
        }
        if (mo33656n() || !this.f27763e) {
            this.f27769k.f27803a = c8889b.f27797c - this.f27771m.mo12463m();
        } else {
            this.f27769k.f27803a = (this.f27781w.getWidth() - c8889b.f27797c) - this.f27771m.mo12463m();
        }
        this.f27769k.f27806d = c8889b.f27795a;
        this.f27769k.f27810h = 1;
        this.f27769k.f27811i = -1;
        this.f27769k.f27807e = c8889b.f27797c;
        this.f27769k.f27808f = Integer.MIN_VALUE;
        this.f27769k.f27805c = c8889b.f27796b;
        if (!z11 || c8889b.f27796b <= 0 || this.f27765g.size() <= c8889b.f27796b) {
            return;
        }
        C8892b c8892b = (C8892b) this.f27765g.get(c8889b.f27796b);
        C8890c.m33761j(this.f27769k);
        this.f27769k.f27806d -= c8892b.m33776b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (!mo33656n()) {
            int iM33699V = m33699V(i11, c2577s, c2581w);
            this.f27779u.clear();
            return iM33699V;
        }
        int iM33700W = m33700W(i11);
        this.f27770l.f27798d += iM33700W;
        this.f27772n.mo12468r(-iM33700W);
        return iM33700W;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i11) {
        this.f27774p = i11;
        this.f27775q = Integer.MIN_VALUE;
        SavedState savedState = this.f27773o;
        if (savedState != null) {
            savedState.m33730h();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (mo33656n()) {
            int iM33699V = m33699V(i11, c2577s, c2581w);
            this.f27779u.clear();
            return iM33699V;
        }
        int iM33700W = m33700W(i11);
        this.f27770l.f27798d += iM33700W;
        this.f27772n.mo12468r(-iM33700W);
        return iM33700W;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public void setFlexLines(List list) {
        this.f27765g = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C2581w c2581w, int i11) {
        C2606m c2606m = new C2606m(recyclerView.getContext());
        c2606m.m12064p(i11);
        startSmoothScroll(c2606m);
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C8887a();

        /* renamed from: a */
        public int f27793a;

        /* renamed from: b */
        public int f27794b;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$SavedState$a */
        public static class C8887a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: g */
        public final boolean m33729g(int i11) {
            int i12 = this.f27793a;
            return i12 >= 0 && i12 < i11;
        }

        /* renamed from: h */
        public final void m33730h() {
            this.f27793a = -1;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f27793a + ", mAnchorOffset=" + this.f27794b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f27793a);
            parcel.writeInt(this.f27794b);
        }

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.f27793a = parcel.readInt();
            this.f27794b = parcel.readInt();
        }

        public SavedState(SavedState savedState) {
            this.f27793a = savedState.f27793a;
            this.f27794b = savedState.f27794b;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i11, int i12) {
        super.onItemsUpdated(recyclerView, i11, i12);
        m33716m0(i11);
    }

    public static class LayoutParams extends RecyclerView.C2571m implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new C8886a();

        /* renamed from: e */
        public float f27784e;

        /* renamed from: f */
        public float f27785f;

        /* renamed from: g */
        public int f27786g;

        /* renamed from: h */
        public float f27787h;

        /* renamed from: i */
        public int f27788i;

        /* renamed from: j */
        public int f27789j;

        /* renamed from: k */
        public int f27790k;

        /* renamed from: l */
        public int f27791l;

        /* renamed from: m */
        public boolean f27792m;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$LayoutParams$a */
        public static class C8886a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i11) {
                return new LayoutParams[i11];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f27784e = 0.0f;
            this.f27785f = 1.0f;
            this.f27786g = -1;
            this.f27787h = -1.0f;
            this.f27790k = 16777215;
            this.f27791l = 16777215;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: D0 */
        public boolean mo33627D0() {
            return this.f27792m;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: I */
        public int mo33628I() {
            return this.f27786g;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: K */
        public float mo33629K() {
            return this.f27785f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: L0 */
        public int mo33630L0() {
            return this.f27790k;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: L1 */
        public int mo33631L1() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: N */
        public int mo33632N() {
            return this.f27788i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: O1 */
        public int mo33633O1() {
            return this.f27789j;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: V1 */
        public int mo33634V1() {
            return this.f27791l;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: i0 */
        public int mo33635i0() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: k1 */
        public int mo33636k1() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: n1 */
        public int mo33637n1() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: q */
        public int mo33638q() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: r */
        public int mo33639r() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: r0 */
        public float mo33640r0() {
            return this.f27784e;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: w0 */
        public float mo33641w0() {
            return this.f27787h;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeFloat(this.f27784e);
            parcel.writeFloat(this.f27785f);
            parcel.writeInt(this.f27786g);
            parcel.writeFloat(this.f27787h);
            parcel.writeInt(this.f27788i);
            parcel.writeInt(this.f27789j);
            parcel.writeInt(this.f27790k);
            parcel.writeInt(this.f27791l);
            parcel.writeByte(this.f27792m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int i11, int i12) {
            super(i11, i12);
            this.f27784e = 0.0f;
            this.f27785f = 1.0f;
            this.f27786g = -1;
            this.f27787h = -1.0f;
            this.f27790k = 16777215;
            this.f27791l = 16777215;
        }

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f27784e = 0.0f;
            this.f27785f = 1.0f;
            this.f27786g = -1;
            this.f27787h = -1.0f;
            this.f27790k = 16777215;
            this.f27791l = 16777215;
            this.f27784e = parcel.readFloat();
            this.f27785f = parcel.readFloat();
            this.f27786g = parcel.readInt();
            this.f27787h = parcel.readFloat();
            this.f27788i = parcel.readInt();
            this.f27789j = parcel.readInt();
            this.f27790k = parcel.readInt();
            this.f27791l = parcel.readInt();
            this.f27792m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }
}
