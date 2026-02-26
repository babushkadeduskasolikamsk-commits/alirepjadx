package tw;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.AbstractC8777i;
import com.fusion.engine.atom.lazylist.sticky.LazyColumnStickyLayoutManager;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: tw.e */
/* loaded from: classes4.dex */
public final class C21951e {

    /* renamed from: a */
    public final LazyColumnStickyLayoutManager f65347a;

    /* renamed from: b */
    public final C21948b f65348b;

    /* renamed from: c */
    public final C21947a f65349c;

    /* renamed from: d */
    public final SparseArray f65350d;

    public C21951e(LazyColumnStickyLayoutManager layoutManager, C21948b headerHeightHelper, C21947a firstVisibleNonStickyPosition) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(headerHeightHelper, "headerHeightHelper");
        Intrinsics.checkNotNullParameter(firstVisibleNonStickyPosition, "firstVisibleNonStickyPosition");
        this.f65347a = layoutManager;
        this.f65348b = headerHeightHelper;
        this.f65349c = firstVisibleNonStickyPosition;
        this.f65350d = new SparseArray();
    }

    /* renamed from: a */
    public final int m70107a(int i11, int i12) {
        View viewM32686V;
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65347a;
        int iM32687W = lazyColumnStickyLayoutManager.m32687W();
        if (lazyColumnStickyLayoutManager.getChildCount() == 0 || iM32687W == -1) {
            return 0;
        }
        int iM32690Z = lazyColumnStickyLayoutManager.m32690Z();
        if (i11 > 0 && iM32690Z != i12 - 1 && (viewM32686V = lazyColumnStickyLayoutManager.m32686V(iM32690Z)) != null) {
            return Math.max(0, Math.min(lazyColumnStickyLayoutManager.m32685U(viewM32686V) - m70117k(), i11));
        }
        View childAt = lazyColumnStickyLayoutManager.getChildAt(0);
        if (childAt == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Intrinsics.checkNotNullExpressionValue(childAt, "requireNotNull(...)");
        return lazyColumnStickyLayoutManager.m32693c0(childAt) ? m70109c(i11, iM32687W, i12) : m70108b(i11, i12);
    }

    /* renamed from: b */
    public final int m70108b(int i11, int i12) {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65347a;
        View childAt = lazyColumnStickyLayoutManager.getChildAt(0);
        if (childAt == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Intrinsics.checkNotNullExpressionValue(childAt, "requireNotNull(...)");
        View childAt2 = lazyColumnStickyLayoutManager.getChildAt(lazyColumnStickyLayoutManager.getChildCount() - 1);
        if (childAt2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Intrinsics.checkNotNullExpressionValue(childAt2, "requireNotNull(...)");
        if (i11 < 0) {
            if (lazyColumnStickyLayoutManager.getPosition(childAt) <= 0) {
                return Math.max(lazyColumnStickyLayoutManager.m32691a0(childAt), i11);
            }
        } else if (lazyColumnStickyLayoutManager.getPosition(childAt2) == i12 - 1) {
            return Math.min(lazyColumnStickyLayoutManager.m32685U(childAt2) - lazyColumnStickyLayoutManager.getHeight(), i11);
        }
        return i11;
    }

    /* renamed from: c */
    public final int m70109c(int i11, int i12, int i13) {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65347a;
        if (i11 < 0) {
            View viewM32686V = lazyColumnStickyLayoutManager.m32686V(i12);
            return viewM32686V != null ? Math.max(lazyColumnStickyLayoutManager.m32691a0(viewM32686V) - this.f65348b.m70084b(), i11) : i11;
        }
        View viewM32686V2 = lazyColumnStickyLayoutManager.m32686V(i13 - 1);
        return viewM32686V2 != null ? Math.min(lazyColumnStickyLayoutManager.m32685U(viewM32686V2) - lazyColumnStickyLayoutManager.getHeight(), i11) : i11;
    }

    /* renamed from: d */
    public final int m70110d(int i11) {
        Unit unit;
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65347a;
        int iM32687W = lazyColumnStickyLayoutManager.m32687W();
        if (lazyColumnStickyLayoutManager.getChildCount() == 0 || iM32687W == -1) {
            return 0;
        }
        if (i11 > 0) {
            View childAt = lazyColumnStickyLayoutManager.getChildAt(lazyColumnStickyLayoutManager.getChildCount() - 1);
            if (childAt == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.checkNotNullExpressionValue(childAt, "requireNotNull(...)");
            return Math.min(i11, lazyColumnStickyLayoutManager.m32685U(childAt) - lazyColumnStickyLayoutManager.getHeight());
        }
        View viewM32686V = lazyColumnStickyLayoutManager.m32686V(iM32687W);
        if (viewM32686V == null) {
            return i11;
        }
        int iM32689Y = 0;
        for (int i12 = 0; i12 < iM32687W; i12++) {
            View childAt2 = lazyColumnStickyLayoutManager.getChildAt(i12);
            if (childAt2 != null) {
                iM32689Y += lazyColumnStickyLayoutManager.m32689Y(childAt2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                return i11;
            }
        }
        return Math.max(i11, lazyColumnStickyLayoutManager.m32691a0(viewM32686V) - iM32689Y);
    }

    /* renamed from: e */
    public final void m70111e(RecyclerView.C2577s c2577s) {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65347a;
        this.f65350d.clear();
        int childCount = lazyColumnStickyLayoutManager.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = lazyColumnStickyLayoutManager.getChildAt(i11);
            if (childAt == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.checkNotNullExpressionValue(childAt, "requireNotNull(...)");
            int position = lazyColumnStickyLayoutManager.getPosition(childAt);
            if ((!lazyColumnStickyLayoutManager.m32693c0(childAt) || m70117k() < lazyColumnStickyLayoutManager.m32685U(childAt)) && (lazyColumnStickyLayoutManager.m32685U(childAt) <= 0 || lazyColumnStickyLayoutManager.m32691a0(childAt) >= Math.max(lazyColumnStickyLayoutManager.getHeight(), m70117k()))) {
                this.f65350d.put(position, childAt);
            }
        }
        int size = this.f65350d.size();
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) this.f65350d.valueAt(i12);
            lazyColumnStickyLayoutManager.detachView(view);
            c2577s.m12010B(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m70112f(androidx.recyclerview.widget.RecyclerView.C2577s r7, int r8, int r9, int r10, int r11) {
        /*
            r6 = this;
            com.fusion.engine.atom.lazylist.sticky.LazyColumnStickyLayoutManager r0 = r6.f65347a
            r3 = r8
        L3:
            if (r9 >= r11) goto L6f
            android.util.SparseArray r8 = r6.f65350d
            java.lang.Object r8 = r8.get(r9)
            android.view.View r8 = (android.view.View) r8
            if (r8 != 0) goto L37
            android.view.View r1 = r7.m12036o(r9)
            int r8 = com.fusion.AbstractC8777i.f27125c
            boolean r2 = r0.m32692b0(r9)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.setTag(r8, r2)
            r0.addView(r1)
            r8 = 0
            r0.measureChildWithMargins(r1, r8, r8)
            int r4 = r0.getDecoratedMeasuredWidth(r1)
            int r8 = r0.getDecoratedMeasuredHeight(r1)
            int r5 = r3 + r8
            r2 = 0
            r0.layoutDecorated(r1, r2, r3, r4, r5)
            r8 = r1
            goto L3f
        L37:
            r0.attachView(r8)
            android.util.SparseArray r1 = r6.f65350d
            r1.remove(r9)
        L3f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            int r3 = r0.m32685U(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            boolean r1 = r0.m32693c0(r8)
            if (r1 == 0) goto L5c
            int r1 = r6.m70117k()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            int r8 = r0.m32685U(r8)
            if (r1 >= r8) goto L6c
        L5c:
            int r8 = r3 - r10
            int r1 = r6.m70117k()
            int r2 = r0.getHeight()
            int r1 = java.lang.Math.max(r1, r2)
            if (r8 >= r1) goto L6f
        L6c:
            int r9 = r9 + 1
            goto L3
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tw.C21951e.m70112f(androidx.recyclerview.widget.RecyclerView$s, int, int, int, int):void");
    }

    /* renamed from: g */
    public final void m70113g(int i11) {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65347a;
        if (i11 < 0) {
            return;
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            View view = (View) this.f65350d.get(i12);
            if (view != null) {
                Intrinsics.checkNotNull(view);
                lazyColumnStickyLayoutManager.attachView(view, i13);
                this.f65350d.remove(i12);
                i13++;
            }
            if (i12 == i11) {
                return;
            } else {
                i12++;
            }
        }
    }

    /* renamed from: h */
    public final void m70114h(RecyclerView.C2577s c2577s, int i11, int i12) {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65347a;
        this.f65350d.clear();
        int childCount = lazyColumnStickyLayoutManager.getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = lazyColumnStickyLayoutManager.getChildAt(i13);
            if (childAt == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.checkNotNullExpressionValue(childAt, "requireNotNull(...)");
            this.f65350d.put(lazyColumnStickyLayoutManager.getPosition(childAt), childAt);
        }
        View viewM70116j = m70116j();
        if (viewM70116j == null) {
            viewM70116j = lazyColumnStickyLayoutManager.getChildAt(0);
        }
        int size = this.f65350d.size();
        for (int i14 = 0; i14 < size; i14++) {
            lazyColumnStickyLayoutManager.detachView((View) this.f65350d.valueAt(i14));
        }
        int iM32691a0 = viewM70116j != null ? lazyColumnStickyLayoutManager.m32691a0(viewM70116j) : 0;
        int position = viewM70116j != null ? lazyColumnStickyLayoutManager.getPosition(viewM70116j) : 0;
        m70115i(c2577s, iM32691a0, position, i11);
        m70112f(c2577s, iM32691a0, position, i11, i12);
        int size2 = this.f65350d.size();
        for (int i15 = 0; i15 < size2; i15++) {
            c2577s.m12010B((View) this.f65350d.valueAt(i15));
        }
    }

    /* renamed from: i */
    public final void m70115i(RecyclerView.C2577s c2577s, int i11, int i12, int i13) {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65347a;
        int i14 = i12 - 1;
        int iM32689Y = i11;
        while (i14 >= 0) {
            View view = (View) this.f65350d.get(i14);
            if (view == null) {
                View viewM12036o = c2577s.m12036o(i14);
                viewM12036o.setTag(AbstractC8777i.f27125c, Boolean.valueOf(lazyColumnStickyLayoutManager.m32692b0(i14)));
                lazyColumnStickyLayoutManager.addView(viewM12036o, 0);
                lazyColumnStickyLayoutManager.measureChildWithMargins(viewM12036o, 0, 0);
                lazyColumnStickyLayoutManager.layoutDecorated(viewM12036o, 0, iM32689Y - lazyColumnStickyLayoutManager.getDecoratedMeasuredHeight(viewM12036o), lazyColumnStickyLayoutManager.getDecoratedMeasuredWidth(viewM12036o), iM32689Y);
                view = viewM12036o;
            } else {
                lazyColumnStickyLayoutManager.attachView(view, 0);
                this.f65350d.remove(i14);
            }
            Intrinsics.checkNotNull(view);
            if (lazyColumnStickyLayoutManager.m32693c0(view)) {
                int iM70117k = m70117k();
                Intrinsics.checkNotNull(view);
                if (iM70117k >= lazyColumnStickyLayoutManager.m32685U(view)) {
                    Intrinsics.checkNotNull(view);
                    iM32689Y -= lazyColumnStickyLayoutManager.m32689Y(view);
                }
                i14--;
            }
            Intrinsics.checkNotNull(view);
            int iM32691a0 = lazyColumnStickyLayoutManager.m32691a0(view);
            if (iM32691a0 - i13 <= 0) {
                break;
            }
            iM32689Y = iM32691a0;
            i14--;
        }
        m70113g(i14);
    }

    /* renamed from: j */
    public final View m70116j() {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65347a;
        int childCount = lazyColumnStickyLayoutManager.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = lazyColumnStickyLayoutManager.getChildAt(i11);
            if (childAt == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.checkNotNullExpressionValue(childAt, "requireNotNull(...)");
            if (!lazyColumnStickyLayoutManager.m32693c0(childAt) || m70117k() < lazyColumnStickyLayoutManager.m32685U(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: k */
    public final int m70117k() {
        return this.f65348b.m70084b();
    }

    /* renamed from: l */
    public final void m70118l(int i11) {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65347a;
        if (lazyColumnStickyLayoutManager.getChildCount() == 0) {
            return;
        }
        int childCount = lazyColumnStickyLayoutManager.getChildCount();
        int i12 = -1;
        int iM32689Y = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = lazyColumnStickyLayoutManager.getChildAt(i13);
            if (childAt == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.checkNotNullExpressionValue(childAt, "requireNotNull(...)");
            int position = lazyColumnStickyLayoutManager.getPosition(childAt);
            if (lazyColumnStickyLayoutManager.m32693c0(childAt)) {
                childAt.setTranslationZ(1.0f);
                if (i11 >= 0) {
                    if (lazyColumnStickyLayoutManager.m32691a0(childAt) - i11 >= m70117k()) {
                        childAt.offsetTopAndBottom(-i11);
                    } else {
                        childAt.offsetTopAndBottom(m70117k() - lazyColumnStickyLayoutManager.m32691a0(childAt));
                    }
                } else if (i12 == -1) {
                    this.f65348b.m70086d(childAt);
                    iM32689Y += lazyColumnStickyLayoutManager.m32689Y(childAt);
                } else {
                    View viewM32686V = lazyColumnStickyLayoutManager.m32686V(i12);
                    if (viewM32686V == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    int iM32685U = (lazyColumnStickyLayoutManager.m32685U(viewM32686V) + iM32689Y) - lazyColumnStickyLayoutManager.m32691a0(childAt);
                    if (iM32685U > 0) {
                        childAt.offsetTopAndBottom(iM32685U);
                    }
                    iM32689Y += lazyColumnStickyLayoutManager.m32689Y(childAt);
                }
                this.f65348b.m70086d(childAt);
            } else {
                childAt.setTranslationZ(0.0f);
                childAt.offsetTopAndBottom(-i11);
                i12 = position;
                iM32689Y = 0;
            }
        }
    }

    /* renamed from: m */
    public final int m70119m(int i11, RecyclerView.C2577s recycler, RecyclerView.C2581w state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        int iM12074c = state.m12074c();
        int iM70107a = m70107a(i11, iM12074c);
        m70114h(recycler, iM70107a, iM12074c);
        int iM70110d = m70110d(iM70107a);
        this.f65348b.m70085c();
        m70118l(iM70110d);
        m70111e(recycler);
        this.f65349c.m70082c();
        return iM70110d;
    }
}
