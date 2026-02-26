package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Arrays;
import p007a3.C0105y;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    public boolean f9018a;

    /* renamed from: b */
    public int f9019b;

    /* renamed from: c */
    public int[] f9020c;

    /* renamed from: d */
    public View[] f9021d;

    /* renamed from: e */
    public final SparseIntArray f9022e;

    /* renamed from: f */
    public final SparseIntArray f9023f;

    /* renamed from: g */
    public AbstractC2548c f9024g;

    /* renamed from: h */
    public final Rect f9025h;

    /* renamed from: i */
    public boolean f9026i;

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    /* loaded from: classes3.dex */
    public static final class C2546a extends AbstractC2548c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC2548c
        /* renamed from: e */
        public int mo11695e(int i11, int i12) {
            return i11 % i12;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC2548c
        /* renamed from: f */
        public int mo11696f(int i11) {
            return 1;
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$c */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC2548c {

        /* renamed from: a */
        public final SparseIntArray f9029a = new SparseIntArray();

        /* renamed from: b */
        public final SparseIntArray f9030b = new SparseIntArray();

        /* renamed from: c */
        public boolean f9031c = false;

        /* renamed from: d */
        public boolean f9032d = false;

        /* renamed from: a */
        public static int m11699a(SparseIntArray sparseIntArray, int i11) {
            int size = sparseIntArray.size() - 1;
            int i12 = 0;
            while (i12 <= size) {
                int i13 = (i12 + size) >>> 1;
                if (sparseIntArray.keyAt(i13) < i11) {
                    i12 = i13 + 1;
                } else {
                    size = i13 - 1;
                }
            }
            int i14 = i12 - 1;
            if (i14 < 0 || i14 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i14);
        }

        /* renamed from: b */
        public int m11700b(int i11, int i12) {
            if (!this.f9032d) {
                return m11702d(i11, i12);
            }
            int i13 = this.f9030b.get(i11, -1);
            if (i13 != -1) {
                return i13;
            }
            int iM11702d = m11702d(i11, i12);
            this.f9030b.put(i11, iM11702d);
            return iM11702d;
        }

        /* renamed from: c */
        public int m11701c(int i11, int i12) {
            if (!this.f9031c) {
                return mo11695e(i11, i12);
            }
            int i13 = this.f9029a.get(i11, -1);
            if (i13 != -1) {
                return i13;
            }
            int iMo11695e = mo11695e(i11, i12);
            this.f9029a.put(i11, iMo11695e);
            return iMo11695e;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int m11702d(int r7, int r8) {
            /*
                r6 = this;
                boolean r0 = r6.f9032d
                r1 = 0
                if (r0 == 0) goto L25
                android.util.SparseIntArray r0 = r6.f9030b
                int r0 = m11699a(r0, r7)
                r2 = -1
                if (r0 == r2) goto L25
                android.util.SparseIntArray r2 = r6.f9030b
                int r2 = r2.get(r0)
                int r3 = r0 + 1
                int r4 = r6.m11701c(r0, r8)
                int r0 = r6.mo11696f(r0)
                int r4 = r4 + r0
                if (r4 != r8) goto L28
                int r2 = r2 + 1
            L23:
                r4 = 0
                goto L28
            L25:
                r2 = 0
                r3 = 0
                goto L23
            L28:
                int r0 = r6.mo11696f(r7)
            L2c:
                if (r3 >= r7) goto L41
                int r5 = r6.mo11696f(r3)
                int r4 = r4 + r5
                if (r4 != r8) goto L39
                int r2 = r2 + 1
                r4 = 0
                goto L3e
            L39:
                if (r4 <= r8) goto L3e
                int r2 = r2 + 1
                r4 = r5
            L3e:
                int r3 = r3 + 1
                goto L2c
            L41:
                int r4 = r4 + r0
                if (r4 <= r8) goto L46
                int r2 = r2 + 1
            L46:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.AbstractC2548c.m11702d(int, int):int");
        }

        /* renamed from: e */
        public abstract int mo11695e(int i11, int i12);

        /* renamed from: f */
        public abstract int mo11696f(int i11);

        /* renamed from: g */
        public void m11703g() {
            this.f9030b.clear();
        }

        /* renamed from: h */
        public void m11704h() {
            this.f9029a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f9018a = false;
        this.f9019b = -1;
        this.f9022e = new SparseIntArray();
        this.f9023f = new SparseIntArray();
        this.f9024g = new C2546a();
        this.f9025h = new Rect();
        m11693j0(RecyclerView.LayoutManager.getProperties(context, attributeSet, i11, i12).f9156b);
    }

    /* renamed from: V */
    public static int[] m11676V(int[] iArr, int i11, int i12) {
        int i13;
        if (iArr == null || iArr.length != i11 + 1 || iArr[iArr.length - 1] != i12) {
            iArr = new int[i11 + 1];
        }
        int i14 = 0;
        iArr[0] = 0;
        int i15 = i12 / i11;
        int i16 = i12 % i11;
        int i17 = 0;
        for (int i18 = 1; i18 <= i11; i18++) {
            i14 += i16;
            if (i14 <= 0 || i11 - i14 >= i16) {
                i13 = i15;
            } else {
                i13 = i15 + 1;
                i14 -= i11;
            }
            i17 += i13;
            iArr[i18] = i17;
        }
        return iArr;
    }

    /* renamed from: S */
    public final void m11677S(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, int i11, boolean z11) {
        int i12;
        int i13;
        int i14;
        int i15 = 0;
        if (z11) {
            i13 = i11;
            i12 = 0;
            i14 = 1;
        } else {
            i12 = i11 - 1;
            i13 = -1;
            i14 = -1;
        }
        while (i12 != i13) {
            View view = this.f9021d[i12];
            C2547b c2547b = (C2547b) view.getLayoutParams();
            int iM11689f0 = m11689f0(c2577s, c2581w, getPosition(view));
            c2547b.f9028f = iM11689f0;
            c2547b.f9027e = i15;
            i15 += iM11689f0;
            i12 += i14;
        }
    }

    /* renamed from: T */
    public final void m11678T() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            C2547b c2547b = (C2547b) getChildAt(i11).getLayoutParams();
            int iM11984a = c2547b.m11984a();
            this.f9022e.put(iM11984a, c2547b.m11698g());
            this.f9023f.put(iM11984a, c2547b.m11697f());
        }
    }

    /* renamed from: U */
    public final void m11679U(int i11) {
        this.f9020c = m11676V(this.f9020c, this.f9019b, i11);
    }

    /* renamed from: W */
    public final void m11680W() {
        this.f9022e.clear();
        this.f9023f.clear();
    }

    /* renamed from: X */
    public final int m11681X(RecyclerView.C2581w c2581w) {
        if (getChildCount() != 0 && c2581w.m12074c() != 0) {
            ensureLayoutState();
            boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!zIsSmoothScrollbarEnabled, true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!zIsSmoothScrollbarEnabled, true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                int iM11700b = this.f9024g.m11700b(getPosition(viewFindFirstVisibleChildClosestToStart), this.f9019b);
                int iM11700b2 = this.f9024g.m11700b(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f9019b);
                int iMax = this.mShouldReverseLayout ? Math.max(0, ((this.f9024g.m11700b(c2581w.m12074c() - 1, this.f9019b) + 1) - Math.max(iM11700b, iM11700b2)) - 1) : Math.max(0, Math.min(iM11700b, iM11700b2));
                if (zIsSmoothScrollbarEnabled) {
                    return Math.round((iMax * (Math.abs(this.mOrientationHelper.mo12454d(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo12457g(viewFindFirstVisibleChildClosestToStart)) / ((this.f9024g.m11700b(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f9019b) - this.f9024g.m11700b(getPosition(viewFindFirstVisibleChildClosestToStart), this.f9019b)) + 1))) + (this.mOrientationHelper.mo12463m() - this.mOrientationHelper.mo12457g(viewFindFirstVisibleChildClosestToStart)));
                }
                return iMax;
            }
        }
        return 0;
    }

    /* renamed from: Y */
    public final int m11682Y(RecyclerView.C2581w c2581w) {
        if (getChildCount() != 0 && c2581w.m12074c() != 0) {
            ensureLayoutState();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.f9024g.m11700b(c2581w.m12074c() - 1, this.f9019b) + 1;
                }
                int iMo12454d = this.mOrientationHelper.mo12454d(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo12457g(viewFindFirstVisibleChildClosestToStart);
                int iM11700b = this.f9024g.m11700b(getPosition(viewFindFirstVisibleChildClosestToStart), this.f9019b);
                return (int) ((iMo12454d / ((this.f9024g.m11700b(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f9019b) - iM11700b) + 1)) * (this.f9024g.m11700b(c2581w.m12074c() - 1, this.f9019b) + 1));
            }
        }
        return 0;
    }

    /* renamed from: Z */
    public final void m11683Z(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, LinearLayoutManager.C2550a c2550a, int i11) {
        boolean z11 = i11 == 1;
        int iM11688e0 = m11688e0(c2577s, c2581w, c2550a.f9037b);
        if (z11) {
            while (iM11688e0 > 0) {
                int i12 = c2550a.f9037b;
                if (i12 <= 0) {
                    return;
                }
                int i13 = i12 - 1;
                c2550a.f9037b = i13;
                iM11688e0 = m11688e0(c2577s, c2581w, i13);
            }
            return;
        }
        int iM12074c = c2581w.m12074c() - 1;
        int i14 = c2550a.f9037b;
        while (i14 < iM12074c) {
            int i15 = i14 + 1;
            int iM11688e02 = m11688e0(c2577s, c2581w, i15);
            if (iM11688e02 <= iM11688e0) {
                break;
            }
            i14 = i15;
            iM11688e0 = iM11688e02;
        }
        c2550a.f9037b = i14;
    }

    /* renamed from: a0 */
    public final void m11684a0() {
        View[] viewArr = this.f9021d;
        if (viewArr == null || viewArr.length != this.f9019b) {
            this.f9021d = new View[this.f9019b];
        }
    }

    /* renamed from: b0 */
    public int m11685b0(int i11, int i12) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f9020c;
            return iArr[i12 + i11] - iArr[i11];
        }
        int[] iArr2 = this.f9020c;
        int i13 = this.f9019b;
        return iArr2[i13 - i11] - iArr2[(i13 - i11) - i12];
    }

    /* renamed from: c0 */
    public int m11686c0() {
        return this.f9019b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.C2571m c2571m) {
        return c2571m instanceof C2547b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void collectPrefetchPositionsForLayoutState(RecyclerView.C2581w c2581w, LinearLayoutManager.C2552c c2552c, RecyclerView.LayoutManager.InterfaceC2557c interfaceC2557c) {
        int iMo11696f = this.f9019b;
        for (int i11 = 0; i11 < this.f9019b && c2552c.m11741c(c2581w) && iMo11696f > 0; i11++) {
            int i12 = c2552c.f9048d;
            interfaceC2557c.mo11935a(i12, Math.max(0, c2552c.f9051g));
            iMo11696f -= this.f9024g.mo11696f(i12);
            c2552c.f9048d += c2552c.f9049e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.C2581w c2581w) {
        return this.f9026i ? m11681X(c2581w) : super.computeHorizontalScrollOffset(c2581w);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.C2581w c2581w) {
        return this.f9026i ? m11682Y(c2581w) : super.computeHorizontalScrollRange(c2581w);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.C2581w c2581w) {
        return this.f9026i ? m11681X(c2581w) : super.computeVerticalScrollOffset(c2581w);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.C2581w c2581w) {
        return this.f9026i ? m11682Y(c2581w) : super.computeVerticalScrollRange(c2581w);
    }

    /* renamed from: d0 */
    public final int m11687d0(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, int i11) {
        if (!c2581w.m12077f()) {
            return this.f9024g.m11700b(i11, this.f9019b);
        }
        int iM12027f = c2577s.m12027f(i11);
        if (iM12027f == -1) {
            return 0;
        }
        return this.f9024g.m11700b(iM12027f, this.f9019b);
    }

    /* renamed from: e0 */
    public final int m11688e0(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, int i11) {
        if (!c2581w.m12077f()) {
            return this.f9024g.m11701c(i11, this.f9019b);
        }
        int i12 = this.f9023f.get(i11, -1);
        if (i12 != -1) {
            return i12;
        }
        int iM12027f = c2577s.m12027f(i11);
        if (iM12027f == -1) {
            return 0;
        }
        return this.f9024g.m11701c(iM12027f, this.f9019b);
    }

    /* renamed from: f0 */
    public final int m11689f0(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, int i11) {
        if (!c2581w.m12077f()) {
            return this.f9024g.mo11696f(i11);
        }
        int i12 = this.f9022e.get(i11, -1);
        if (i12 != -1) {
            return i12;
        }
        int iM12027f = c2577s.m12027f(i11);
        if (iM12027f == -1) {
            return 1;
        }
        return this.f9024g.mo11696f(iM12027f);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View findReferenceChild(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, boolean z11, boolean z12) {
        int i11;
        int childCount;
        int childCount2 = getChildCount();
        int i12 = 1;
        if (z12) {
            childCount = getChildCount() - 1;
            i11 = -1;
            i12 = -1;
        } else {
            i11 = childCount2;
            childCount = 0;
        }
        int iM12074c = c2581w.m12074c();
        ensureLayoutState();
        int iMo12463m = this.mOrientationHelper.mo12463m();
        int iMo12459i = this.mOrientationHelper.mo12459i();
        View view = null;
        View view2 = null;
        while (childCount != i11) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            if (position >= 0 && position < iM12074c && m11688e0(c2577s, c2581w, position) == 0) {
                if (((RecyclerView.C2571m) childAt.getLayoutParams()).m11987d()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.mo12457g(childAt) < iMo12459i && this.mOrientationHelper.mo12454d(childAt) >= iMo12463m) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            childCount += i12;
        }
        return view != null ? view : view2;
    }

    /* renamed from: g0 */
    public final void m11690g0(float f11, int i11) {
        m11679U(Math.max(Math.round(f11 * this.f9019b), i11));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new C2547b(-2, -1) : new C2547b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C2547b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getColumnCountForAccessibility(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (this.mOrientation == 1) {
            return this.f9019b;
        }
        if (c2581w.m12074c() < 1) {
            return 0;
        }
        return m11687d0(c2577s, c2581w, c2581w.m12074c() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getRowCountForAccessibility(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (this.mOrientation == 0) {
            return this.f9019b;
        }
        if (c2581w.m12074c() < 1) {
            return 0;
        }
        return m11687d0(c2577s, c2581w, c2581w.m12074c() - 1) + 1;
    }

    /* renamed from: h0 */
    public final void m11691h0(View view, int i11, boolean z11) {
        int childMeasureSpec;
        int childMeasureSpec2;
        C2547b c2547b = (C2547b) view.getLayoutParams();
        Rect rect = c2547b.f9170b;
        int i12 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c2547b).topMargin + ((ViewGroup.MarginLayoutParams) c2547b).bottomMargin;
        int i13 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c2547b).leftMargin + ((ViewGroup.MarginLayoutParams) c2547b).rightMargin;
        int iM11685b0 = m11685b0(c2547b.f9027e, c2547b.f9028f);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec(iM11685b0, i11, i13, ((ViewGroup.MarginLayoutParams) c2547b).width, false);
            childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.mo12464n(), getHeightMode(), i12, ((ViewGroup.MarginLayoutParams) c2547b).height, true);
        } else {
            int childMeasureSpec3 = RecyclerView.LayoutManager.getChildMeasureSpec(iM11685b0, i11, i12, ((ViewGroup.MarginLayoutParams) c2547b).height, false);
            int childMeasureSpec4 = RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.mo12464n(), getWidthMode(), i13, ((ViewGroup.MarginLayoutParams) c2547b).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        m11692i0(view, childMeasureSpec2, childMeasureSpec, z11);
    }

    /* renamed from: i0 */
    public final void m11692i0(View view, int i11, int i12, boolean z11) {
        RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
        if (z11 ? shouldReMeasureChild(view, i11, i12, c2571m) : shouldMeasureChild(view, i11, i12, c2571m)) {
            view.measure(i11, i12);
        }
    }

    /* renamed from: j0 */
    public void m11693j0(int i11) {
        if (i11 == this.f9019b) {
            return;
        }
        this.f9018a = true;
        if (i11 >= 1) {
            this.f9019b = i11;
            this.f9024g.m11704h();
            requestLayout();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i11);
        }
    }

    /* renamed from: k0 */
    public final void m11694k0() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        m11679U(height - paddingTop);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void layoutChunk(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, LinearLayoutManager.C2552c c2552c, LinearLayoutManager.C2551b c2551b) {
        int i11;
        int i12;
        int paddingLeft;
        int paddingTop;
        int iMo12456f;
        int iMo12456f2;
        int i13;
        int childMeasureSpec;
        int childMeasureSpec2;
        View viewM11742d;
        int iMo12462l = this.mOrientationHelper.mo12462l();
        boolean z11 = iMo12462l != 1073741824;
        int i14 = getChildCount() > 0 ? this.f9020c[this.f9019b] : 0;
        if (z11) {
            m11694k0();
        }
        boolean z12 = c2552c.f9049e == 1;
        int iM11688e0 = this.f9019b;
        if (!z12) {
            iM11688e0 = m11688e0(c2577s, c2581w, c2552c.f9048d) + m11689f0(c2577s, c2581w, c2552c.f9048d);
        }
        int i15 = 0;
        while (i15 < this.f9019b && c2552c.m11741c(c2581w) && iM11688e0 > 0) {
            int i16 = c2552c.f9048d;
            int iM11689f0 = m11689f0(c2577s, c2581w, i16);
            if (iM11689f0 > this.f9019b) {
                throw new IllegalArgumentException("Item at position " + i16 + " requires " + iM11689f0 + " spans but GridLayoutManager has only " + this.f9019b + " spans.");
            }
            iM11688e0 -= iM11689f0;
            if (iM11688e0 < 0 || (viewM11742d = c2552c.m11742d(c2577s)) == null) {
                break;
            }
            this.f9021d[i15] = viewM11742d;
            i15++;
        }
        if (i15 == 0) {
            c2551b.f9042b = true;
            return;
        }
        m11677S(c2577s, c2581w, i15, z12);
        float f11 = 0.0f;
        int i17 = 0;
        for (int i18 = 0; i18 < i15; i18++) {
            View view = this.f9021d[i18];
            if (c2552c.f9056l == null) {
                if (z12) {
                    addView(view);
                } else {
                    addView(view, 0);
                }
            } else if (z12) {
                addDisappearingView(view);
            } else {
                addDisappearingView(view, 0);
            }
            calculateItemDecorationsForChild(view, this.f9025h);
            m11691h0(view, iMo12462l, false);
            int iMo12455e = this.mOrientationHelper.mo12455e(view);
            if (iMo12455e > i17) {
                i17 = iMo12455e;
            }
            float fMo12456f = (this.mOrientationHelper.mo12456f(view) * 1.0f) / ((C2547b) view.getLayoutParams()).f9028f;
            if (fMo12456f > f11) {
                f11 = fMo12456f;
            }
        }
        if (z11) {
            m11690g0(f11, i14);
            i17 = 0;
            for (int i19 = 0; i19 < i15; i19++) {
                View view2 = this.f9021d[i19];
                m11691h0(view2, UCCore.VERIFY_POLICY_QUICK, true);
                int iMo12455e2 = this.mOrientationHelper.mo12455e(view2);
                if (iMo12455e2 > i17) {
                    i17 = iMo12455e2;
                }
            }
        }
        for (int i21 = 0; i21 < i15; i21++) {
            View view3 = this.f9021d[i21];
            if (this.mOrientationHelper.mo12455e(view3) != i17) {
                C2547b c2547b = (C2547b) view3.getLayoutParams();
                Rect rect = c2547b.f9170b;
                int i22 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c2547b).topMargin + ((ViewGroup.MarginLayoutParams) c2547b).bottomMargin;
                int i23 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c2547b).leftMargin + ((ViewGroup.MarginLayoutParams) c2547b).rightMargin;
                int iM11685b0 = m11685b0(c2547b.f9027e, c2547b.f9028f);
                if (this.mOrientation == 1) {
                    childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec(iM11685b0, UCCore.VERIFY_POLICY_QUICK, i23, ((ViewGroup.MarginLayoutParams) c2547b).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - i22, UCCore.VERIFY_POLICY_QUICK);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - i23, UCCore.VERIFY_POLICY_QUICK);
                    childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec(iM11685b0, UCCore.VERIFY_POLICY_QUICK, i22, ((ViewGroup.MarginLayoutParams) c2547b).height, false);
                    childMeasureSpec2 = iMakeMeasureSpec;
                }
                m11692i0(view3, childMeasureSpec2, childMeasureSpec, true);
            }
        }
        c2551b.f9041a = i17;
        if (this.mOrientation == 1) {
            if (c2552c.f9050f == -1) {
                iMo12456f2 = c2552c.f9046b;
                i13 = iMo12456f2 - i17;
            } else {
                i13 = c2552c.f9046b;
                iMo12456f2 = i13 + i17;
            }
            paddingTop = i13;
            iMo12456f = 0;
            paddingLeft = 0;
        } else {
            if (c2552c.f9050f == -1) {
                i12 = c2552c.f9046b;
                i11 = i12 - i17;
            } else {
                i11 = c2552c.f9046b;
                i12 = i11 + i17;
            }
            paddingLeft = i11;
            paddingTop = 0;
            iMo12456f = i12;
            iMo12456f2 = 0;
        }
        for (int i24 = 0; i24 < i15; i24++) {
            View view4 = this.f9021d[i24];
            C2547b c2547b2 = (C2547b) view4.getLayoutParams();
            if (this.mOrientation != 1) {
                paddingTop = this.f9020c[c2547b2.f9027e] + getPaddingTop();
                iMo12456f2 = this.mOrientationHelper.mo12456f(view4) + paddingTop;
            } else if (isLayoutRTL()) {
                iMo12456f = getPaddingLeft() + this.f9020c[this.f9019b - c2547b2.f9027e];
                paddingLeft = iMo12456f - this.mOrientationHelper.mo12456f(view4);
            } else {
                paddingLeft = this.f9020c[c2547b2.f9027e] + getPaddingLeft();
                iMo12456f = this.mOrientationHelper.mo12456f(view4) + paddingLeft;
            }
            int i25 = iMo12456f2;
            int i26 = paddingTop;
            int i27 = iMo12456f;
            int i28 = paddingLeft;
            layoutDecoratedWithMargins(view4, i28, i26, i27, i25);
            iMo12456f2 = i25;
            paddingLeft = i28;
            iMo12456f = i27;
            paddingTop = i26;
            if (c2547b2.m11987d() || c2547b2.m11986c()) {
                c2551b.f9043c = true;
            }
            c2551b.f9044d = view4.hasFocusable() | c2551b.f9044d;
        }
        Arrays.fill(this.f9021d, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void onAnchorReady(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, LinearLayoutManager.C2550a c2550a, int i11) {
        super.onAnchorReady(c2577s, c2581w, c2550a, i11);
        m11694k0();
        if (c2581w.m12074c() > 0 && !c2581w.m12077f()) {
            m11683Z(c2577s, c2581w, c2550a, i11);
        }
        m11684a0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0111  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.C2577s r26, androidx.recyclerview.widget.RecyclerView.C2581w r27) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.RecyclerView$w):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, View view, C0105y c0105y) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C2547b)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, c0105y);
            return;
        }
        C2547b c2547b = (C2547b) layoutParams;
        int iM11687d0 = m11687d0(c2577s, c2581w, c2547b.m11984a());
        if (this.mOrientation == 0) {
            c0105y.m336r0(C0105y.g.m367a(c2547b.m11697f(), c2547b.m11698g(), iM11687d0, 1, false, false));
        } else {
            c0105y.m336r0(C0105y.g.m367a(iM11687d0, 1, c2547b.m11697f(), c2547b.m11698g(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i11, int i12) {
        this.f9024g.m11704h();
        this.f9024g.m11703g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f9024g.m11704h();
        this.f9024g.m11703g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i11, int i12, int i13) {
        this.f9024g.m11704h();
        this.f9024g.m11703g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i11, int i12) {
        this.f9024g.m11704h();
        this.f9024g.m11703g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i11, int i12, Object obj) {
        this.f9024g.m11704h();
        this.f9024g.m11703g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (c2581w.m12077f()) {
            m11678T();
        }
        super.onLayoutChildren(c2577s, c2581w);
        m11680W();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.C2581w c2581w) {
        super.onLayoutCompleted(c2581w);
        this.f9018a = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        m11694k0();
        m11684a0();
        return super.scrollHorizontallyBy(i11, c2577s, c2581w);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        m11694k0();
        m11684a0();
        return super.scrollVerticallyBy(i11, c2577s, c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect rect, int i11, int i12) {
        int iChooseSize;
        int iChooseSize2;
        if (this.f9020c == null) {
            super.setMeasuredDimension(rect, i11, i12);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i12, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f9020c;
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i11, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i11, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f9020c;
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i12, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z11) {
        if (z11) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f9018a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C2547b((ViewGroup.MarginLayoutParams) layoutParams) : new C2547b(layoutParams);
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    /* loaded from: classes3.dex */
    public static class C2547b extends RecyclerView.C2571m {

        /* renamed from: e */
        public int f9027e;

        /* renamed from: f */
        public int f9028f;

        public C2547b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f9027e = -1;
            this.f9028f = 0;
        }

        /* renamed from: f */
        public int m11697f() {
            return this.f9027e;
        }

        /* renamed from: g */
        public int m11698g() {
            return this.f9028f;
        }

        public C2547b(int i11, int i12) {
            super(i11, i12);
            this.f9027e = -1;
            this.f9028f = 0;
        }

        public C2547b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f9027e = -1;
            this.f9028f = 0;
        }

        public C2547b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f9027e = -1;
            this.f9028f = 0;
        }
    }

    public GridLayoutManager(Context context, int i11) {
        super(context);
        this.f9018a = false;
        this.f9019b = -1;
        this.f9022e = new SparseIntArray();
        this.f9023f = new SparseIntArray();
        this.f9024g = new C2546a();
        this.f9025h = new Rect();
        m11693j0(i11);
    }

    public GridLayoutManager(Context context, int i11, int i12, boolean z11) {
        super(context, i12, z11);
        this.f9018a = false;
        this.f9019b = -1;
        this.f9022e = new SparseIntArray();
        this.f9023f = new SparseIntArray();
        this.f9024g = new C2546a();
        this.f9025h = new Rect();
        m11693j0(i11);
    }
}
