package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.AbstractC2580v.b {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final C2550a mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final C2551b mLayoutChunkResult;
    private C2552c mLayoutState;
    int mOrientation;
    AbstractC2612s mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2549a();

        /* renamed from: a */
        public int f9033a;

        /* renamed from: b */
        public int f9034b;

        /* renamed from: c */
        public boolean f9035c;

        /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$SavedState$a */
        /* loaded from: classes3.dex */
        public class C2549a implements Parcelable.Creator {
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

        public SavedState() {
        }

        /* renamed from: a */
        public boolean m11729a() {
            return this.f9033a >= 0;
        }

        /* renamed from: b */
        public void m11730b() {
            this.f9033a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f9033a);
            parcel.writeInt(this.f9034b);
            parcel.writeInt(this.f9035c ? 1 : 0);
        }

        public SavedState(Parcel parcel) {
            this.f9033a = parcel.readInt();
            this.f9034b = parcel.readInt();
            this.f9035c = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.f9033a = savedState.f9033a;
            this.f9034b = savedState.f9034b;
            this.f9035c = savedState.f9035c;
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    public static class C2550a {

        /* renamed from: a */
        public AbstractC2612s f9036a;

        /* renamed from: b */
        public int f9037b;

        /* renamed from: c */
        public int f9038c;

        /* renamed from: d */
        public boolean f9039d;

        /* renamed from: e */
        public boolean f9040e;

        public C2550a() {
            m11737e();
        }

        /* renamed from: a */
        public void m11733a() {
            this.f9038c = this.f9039d ? this.f9036a.mo12459i() : this.f9036a.mo12463m();
        }

        /* renamed from: b */
        public void m11734b(View view, int i11) {
            if (this.f9039d) {
                this.f9038c = this.f9036a.mo12454d(view) + this.f9036a.m12465o();
            } else {
                this.f9038c = this.f9036a.mo12457g(view);
            }
            this.f9037b = i11;
        }

        /* renamed from: c */
        public void m11735c(View view, int i11) {
            int iM12465o = this.f9036a.m12465o();
            if (iM12465o >= 0) {
                m11734b(view, i11);
                return;
            }
            this.f9037b = i11;
            if (this.f9039d) {
                int iMo12459i = (this.f9036a.mo12459i() - iM12465o) - this.f9036a.mo12454d(view);
                this.f9038c = this.f9036a.mo12459i() - iMo12459i;
                if (iMo12459i > 0) {
                    int iMo12455e = this.f9038c - this.f9036a.mo12455e(view);
                    int iMo12463m = this.f9036a.mo12463m();
                    int iMin = iMo12455e - (iMo12463m + Math.min(this.f9036a.mo12457g(view) - iMo12463m, 0));
                    if (iMin < 0) {
                        this.f9038c += Math.min(iMo12459i, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo12457g = this.f9036a.mo12457g(view);
            int iMo12463m2 = iMo12457g - this.f9036a.mo12463m();
            this.f9038c = iMo12457g;
            if (iMo12463m2 > 0) {
                int iMo12459i2 = (this.f9036a.mo12459i() - Math.min(0, (this.f9036a.mo12459i() - iM12465o) - this.f9036a.mo12454d(view))) - (iMo12457g + this.f9036a.mo12455e(view));
                if (iMo12459i2 < 0) {
                    this.f9038c -= Math.min(iMo12463m2, -iMo12459i2);
                }
            }
        }

        /* renamed from: d */
        public boolean m11736d(View view, RecyclerView.C2581w c2581w) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            return !c2571m.m11987d() && c2571m.m11984a() >= 0 && c2571m.m11984a() < c2581w.m12074c();
        }

        /* renamed from: e */
        public void m11737e() {
            this.f9037b = -1;
            this.f9038c = Integer.MIN_VALUE;
            this.f9039d = false;
            this.f9040e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f9037b + ", mCoordinate=" + this.f9038c + ", mLayoutFromEnd=" + this.f9039d + ", mValid=" + this.f9040e + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    public static class C2551b {

        /* renamed from: a */
        public int f9041a;

        /* renamed from: b */
        public boolean f9042b;

        /* renamed from: c */
        public boolean f9043c;

        /* renamed from: d */
        public boolean f9044d;

        /* renamed from: a */
        public void m11738a() {
            this.f9041a = 0;
            this.f9042b = false;
            this.f9043c = false;
            this.f9044d = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    public static class C2552c {

        /* renamed from: b */
        public int f9046b;

        /* renamed from: c */
        public int f9047c;

        /* renamed from: d */
        public int f9048d;

        /* renamed from: e */
        public int f9049e;

        /* renamed from: f */
        public int f9050f;

        /* renamed from: g */
        public int f9051g;

        /* renamed from: k */
        public int f9055k;

        /* renamed from: m */
        public boolean f9057m;

        /* renamed from: a */
        public boolean f9045a = true;

        /* renamed from: h */
        public int f9052h = 0;

        /* renamed from: i */
        public int f9053i = 0;

        /* renamed from: j */
        public boolean f9054j = false;

        /* renamed from: l */
        public List f9056l = null;

        /* renamed from: a */
        public void m11739a() {
            m11740b(null);
        }

        /* renamed from: b */
        public void m11740b(View view) {
            View viewM11744f = m11744f(view);
            if (viewM11744f == null) {
                this.f9048d = -1;
            } else {
                this.f9048d = ((RecyclerView.C2571m) viewM11744f.getLayoutParams()).m11984a();
            }
        }

        /* renamed from: c */
        public boolean m11741c(RecyclerView.C2581w c2581w) {
            int i11 = this.f9048d;
            return i11 >= 0 && i11 < c2581w.m12074c();
        }

        /* renamed from: d */
        public View m11742d(RecyclerView.C2577s c2577s) {
            if (this.f9056l != null) {
                return m11743e();
            }
            View viewM12036o = c2577s.m12036o(this.f9048d);
            this.f9048d += this.f9049e;
            return viewM12036o;
        }

        /* renamed from: e */
        public final View m11743e() {
            int size = this.f9056l.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = ((RecyclerView.AbstractC2584z) this.f9056l.get(i11)).f9228a;
                RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
                if (!c2571m.m11987d() && this.f9048d == c2571m.m11984a()) {
                    m11740b(view);
                    return view;
                }
            }
            return null;
        }

        /* renamed from: f */
        public View m11744f(View view) {
            int iM11984a;
            int size = this.f9056l.size();
            View view2 = null;
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < size; i12++) {
                View view3 = ((RecyclerView.AbstractC2584z) this.f9056l.get(i12)).f9228a;
                RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view3.getLayoutParams();
                if (view3 != view && !c2571m.m11987d() && (iM11984a = (c2571m.m11984a() - this.f9048d) * this.f9049e) >= 0 && iM11984a < i11) {
                    if (iM11984a == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i11 = iM11984a;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    /* renamed from: D */
    private View m11705D() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    /* renamed from: E */
    private View m11706E() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    private void recycleChildren(RecyclerView.C2577s c2577s, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        if (i12 <= i11) {
            while (i11 > i12) {
                removeAndRecycleViewAt(i11, c2577s);
                i11--;
            }
        } else {
            for (int i13 = i12 - 1; i13 >= i11; i13--) {
                removeAndRecycleViewAt(i13, c2577s);
            }
        }
    }

    /* renamed from: A */
    public final View m11707A() {
        return this.mShouldReverseLayout ? m11727y() : m11726x();
    }

    /* renamed from: B */
    public final int m11708B(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, boolean z11) {
        int iMo12459i;
        int iMo12459i2 = this.mOrientationHelper.mo12459i() - i11;
        if (iMo12459i2 <= 0) {
            return 0;
        }
        int i12 = -scrollBy(-iMo12459i2, c2577s, c2581w);
        int i13 = i11 + i12;
        if (!z11 || (iMo12459i = this.mOrientationHelper.mo12459i() - i13) <= 0) {
            return i12;
        }
        this.mOrientationHelper.mo12468r(iMo12459i);
        return iMo12459i + i12;
    }

    /* renamed from: C */
    public final int m11709C(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, boolean z11) {
        int iMo12463m;
        int iMo12463m2 = i11 - this.mOrientationHelper.mo12463m();
        if (iMo12463m2 <= 0) {
            return 0;
        }
        int i12 = -scrollBy(iMo12463m2, c2577s, c2581w);
        int i13 = i11 + i12;
        if (!z11 || (iMo12463m = i13 - this.mOrientationHelper.mo12463m()) <= 0) {
            return i12;
        }
        this.mOrientationHelper.mo12468r(-iMo12463m);
        return i12 - iMo12463m;
    }

    /* renamed from: F */
    public final void m11710F(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, int i11, int i12) {
        if (!c2581w.m12079h() || getChildCount() == 0 || c2581w.m12077f() || !supportsPredictiveItemAnimations()) {
            return;
        }
        List listM12032k = c2577s.m12032k();
        int size = listM12032k.size();
        int position = getPosition(getChildAt(0));
        int iMo12455e = 0;
        int iMo12455e2 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView.AbstractC2584z abstractC2584z = (RecyclerView.AbstractC2584z) listM12032k.get(i13);
            if (!abstractC2584z.m12124x()) {
                if ((abstractC2584z.m12114n() < position) != this.mShouldReverseLayout) {
                    iMo12455e += this.mOrientationHelper.mo12455e(abstractC2584z.f9228a);
                } else {
                    iMo12455e2 += this.mOrientationHelper.mo12455e(abstractC2584z.f9228a);
                }
            }
        }
        this.mLayoutState.f9056l = listM12032k;
        if (iMo12455e > 0) {
            m11721Q(getPosition(m11706E()), i11);
            C2552c c2552c = this.mLayoutState;
            c2552c.f9052h = iMo12455e;
            c2552c.f9047c = 0;
            c2552c.m11739a();
            fill(c2577s, this.mLayoutState, c2581w, false);
        }
        if (iMo12455e2 > 0) {
            m11719O(getPosition(m11705D()), i12);
            C2552c c2552c2 = this.mLayoutState;
            c2552c2.f9052h = iMo12455e2;
            c2552c2.f9047c = 0;
            c2552c2.m11739a();
            fill(c2577s, this.mLayoutState, c2581w, false);
        }
        this.mLayoutState.f9056l = null;
    }

    /* renamed from: G */
    public final void m11711G(RecyclerView.C2577s c2577s, C2552c c2552c) {
        if (!c2552c.f9045a || c2552c.f9057m) {
            return;
        }
        int i11 = c2552c.f9051g;
        int i12 = c2552c.f9053i;
        if (c2552c.f9050f == -1) {
            m11712H(c2577s, i11, i12);
        } else {
            m11713I(c2577s, i11, i12);
        }
    }

    /* renamed from: H */
    public final void m11712H(RecyclerView.C2577s c2577s, int i11, int i12) {
        int childCount = getChildCount();
        if (i11 < 0) {
            return;
        }
        int iMo12458h = (this.mOrientationHelper.mo12458h() - i11) + i12;
        if (this.mShouldReverseLayout) {
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                if (this.mOrientationHelper.mo12457g(childAt) < iMo12458h || this.mOrientationHelper.mo12467q(childAt) < iMo12458h) {
                    recycleChildren(c2577s, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = childCount - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View childAt2 = getChildAt(i15);
            if (this.mOrientationHelper.mo12457g(childAt2) < iMo12458h || this.mOrientationHelper.mo12467q(childAt2) < iMo12458h) {
                recycleChildren(c2577s, i14, i15);
                return;
            }
        }
    }

    /* renamed from: I */
    public final void m11713I(RecyclerView.C2577s c2577s, int i11, int i12) {
        if (i11 < 0) {
            return;
        }
        int i13 = i11 - i12;
        int childCount = getChildCount();
        if (!this.mShouldReverseLayout) {
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                if (this.mOrientationHelper.mo12454d(childAt) > i13 || this.mOrientationHelper.mo12466p(childAt) > i13) {
                    recycleChildren(c2577s, 0, i14);
                    return;
                }
            }
            return;
        }
        int i15 = childCount - 1;
        for (int i16 = i15; i16 >= 0; i16--) {
            View childAt2 = getChildAt(i16);
            if (this.mOrientationHelper.mo12454d(childAt2) > i13 || this.mOrientationHelper.mo12466p(childAt2) > i13) {
                recycleChildren(c2577s, i15, i16);
                return;
            }
        }
    }

    /* renamed from: J */
    public final void m11714J() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    /* renamed from: K */
    public final boolean m11715K(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, C2550a c2550a) {
        View viewFindReferenceChild;
        boolean z11 = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && c2550a.m11736d(focusedChild, c2581w)) {
            c2550a.m11735c(focusedChild, getPosition(focusedChild));
            return true;
        }
        boolean z12 = this.mLastStackFromEnd;
        boolean z13 = this.mStackFromEnd;
        if (z12 != z13 || (viewFindReferenceChild = findReferenceChild(c2577s, c2581w, c2550a.f9039d, z13)) == null) {
            return false;
        }
        c2550a.m11734b(viewFindReferenceChild, getPosition(viewFindReferenceChild));
        if (!c2581w.m12077f() && supportsPredictiveItemAnimations()) {
            int iMo12457g = this.mOrientationHelper.mo12457g(viewFindReferenceChild);
            int iMo12454d = this.mOrientationHelper.mo12454d(viewFindReferenceChild);
            int iMo12463m = this.mOrientationHelper.mo12463m();
            int iMo12459i = this.mOrientationHelper.mo12459i();
            boolean z14 = iMo12454d <= iMo12463m && iMo12457g < iMo12463m;
            if (iMo12457g >= iMo12459i && iMo12454d > iMo12459i) {
                z11 = true;
            }
            if (z14 || z11) {
                if (c2550a.f9039d) {
                    iMo12463m = iMo12459i;
                }
                c2550a.f9038c = iMo12463m;
            }
        }
        return true;
    }

    /* renamed from: L */
    public final boolean m11716L(RecyclerView.C2581w c2581w, C2550a c2550a) {
        int i11;
        if (!c2581w.m12077f() && (i11 = this.mPendingScrollPosition) != -1) {
            if (i11 >= 0 && i11 < c2581w.m12074c()) {
                c2550a.f9037b = this.mPendingScrollPosition;
                SavedState savedState = this.mPendingSavedState;
                if (savedState != null && savedState.m11729a()) {
                    boolean z11 = this.mPendingSavedState.f9035c;
                    c2550a.f9039d = z11;
                    if (z11) {
                        c2550a.f9038c = this.mOrientationHelper.mo12459i() - this.mPendingSavedState.f9034b;
                    } else {
                        c2550a.f9038c = this.mOrientationHelper.mo12463m() + this.mPendingSavedState.f9034b;
                    }
                    return true;
                }
                if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) {
                    boolean z12 = this.mShouldReverseLayout;
                    c2550a.f9039d = z12;
                    if (z12) {
                        c2550a.f9038c = this.mOrientationHelper.mo12459i() - this.mPendingScrollPositionOffset;
                    } else {
                        c2550a.f9038c = this.mOrientationHelper.mo12463m() + this.mPendingScrollPositionOffset;
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0) {
                        c2550a.f9039d = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                    }
                    c2550a.m11733a();
                } else {
                    if (this.mOrientationHelper.mo12455e(viewFindViewByPosition) > this.mOrientationHelper.mo12464n()) {
                        c2550a.m11733a();
                        return true;
                    }
                    if (this.mOrientationHelper.mo12457g(viewFindViewByPosition) - this.mOrientationHelper.mo12463m() < 0) {
                        c2550a.f9038c = this.mOrientationHelper.mo12463m();
                        c2550a.f9039d = false;
                        return true;
                    }
                    if (this.mOrientationHelper.mo12459i() - this.mOrientationHelper.mo12454d(viewFindViewByPosition) < 0) {
                        c2550a.f9038c = this.mOrientationHelper.mo12459i();
                        c2550a.f9039d = true;
                        return true;
                    }
                    c2550a.f9038c = c2550a.f9039d ? this.mOrientationHelper.mo12454d(viewFindViewByPosition) + this.mOrientationHelper.m12465o() : this.mOrientationHelper.mo12457g(viewFindViewByPosition);
                }
                return true;
            }
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: M */
    public final void m11717M(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, C2550a c2550a) {
        if (m11716L(c2581w, c2550a) || m11715K(c2577s, c2581w, c2550a)) {
            return;
        }
        c2550a.m11733a();
        c2550a.f9037b = this.mStackFromEnd ? c2581w.m12074c() - 1 : 0;
    }

    /* renamed from: N */
    public final void m11718N(int i11, int i12, boolean z11, RecyclerView.C2581w c2581w) {
        int iMo12463m;
        this.mLayoutState.f9057m = resolveIsInfinite();
        this.mLayoutState.f9050f = i11;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(c2581w, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]);
        int iMax2 = Math.max(0, this.mReusableIntPair[1]);
        boolean z12 = i11 == 1;
        C2552c c2552c = this.mLayoutState;
        int i13 = z12 ? iMax2 : iMax;
        c2552c.f9052h = i13;
        if (!z12) {
            iMax = iMax2;
        }
        c2552c.f9053i = iMax;
        if (z12) {
            c2552c.f9052h = i13 + this.mOrientationHelper.mo12460j();
            View viewM11705D = m11705D();
            C2552c c2552c2 = this.mLayoutState;
            c2552c2.f9049e = this.mShouldReverseLayout ? -1 : 1;
            int position = getPosition(viewM11705D);
            C2552c c2552c3 = this.mLayoutState;
            c2552c2.f9048d = position + c2552c3.f9049e;
            c2552c3.f9046b = this.mOrientationHelper.mo12454d(viewM11705D);
            iMo12463m = this.mOrientationHelper.mo12454d(viewM11705D) - this.mOrientationHelper.mo12459i();
        } else {
            View viewM11706E = m11706E();
            this.mLayoutState.f9052h += this.mOrientationHelper.mo12463m();
            C2552c c2552c4 = this.mLayoutState;
            c2552c4.f9049e = this.mShouldReverseLayout ? 1 : -1;
            int position2 = getPosition(viewM11706E);
            C2552c c2552c5 = this.mLayoutState;
            c2552c4.f9048d = position2 + c2552c5.f9049e;
            c2552c5.f9046b = this.mOrientationHelper.mo12457g(viewM11706E);
            iMo12463m = (-this.mOrientationHelper.mo12457g(viewM11706E)) + this.mOrientationHelper.mo12463m();
        }
        C2552c c2552c6 = this.mLayoutState;
        c2552c6.f9047c = i12;
        if (z11) {
            c2552c6.f9047c = i12 - iMo12463m;
        }
        c2552c6.f9051g = iMo12463m;
    }

    /* renamed from: O */
    public final void m11719O(int i11, int i12) {
        this.mLayoutState.f9047c = this.mOrientationHelper.mo12459i() - i12;
        C2552c c2552c = this.mLayoutState;
        c2552c.f9049e = this.mShouldReverseLayout ? -1 : 1;
        c2552c.f9048d = i11;
        c2552c.f9050f = 1;
        c2552c.f9046b = i12;
        c2552c.f9051g = Integer.MIN_VALUE;
    }

    /* renamed from: P */
    public final void m11720P(C2550a c2550a) {
        m11719O(c2550a.f9037b, c2550a.f9038c);
    }

    /* renamed from: Q */
    public final void m11721Q(int i11, int i12) {
        this.mLayoutState.f9047c = i12 - this.mOrientationHelper.mo12463m();
        C2552c c2552c = this.mLayoutState;
        c2552c.f9048d = i11;
        c2552c.f9049e = this.mShouldReverseLayout ? 1 : -1;
        c2552c.f9050f = -1;
        c2552c.f9046b = i12;
        c2552c.f9051g = Integer.MIN_VALUE;
    }

    /* renamed from: R */
    public final void m11722R(C2550a c2550a) {
        m11721Q(c2550a.f9037b, c2550a.f9038c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void calculateExtraLayoutSpace(@NonNull RecyclerView.C2581w c2581w, @NonNull int[] iArr) {
        int i11;
        int extraLayoutSpace = getExtraLayoutSpace(c2581w);
        if (this.mLayoutState.f9050f == -1) {
            i11 = 0;
        } else {
            i11 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int i11, int i12, RecyclerView.C2581w c2581w, RecyclerView.LayoutManager.InterfaceC2557c interfaceC2557c) {
        if (this.mOrientation != 0) {
            i11 = i12;
        }
        if (getChildCount() == 0 || i11 == 0) {
            return;
        }
        ensureLayoutState();
        m11718N(i11 > 0 ? 1 : -1, Math.abs(i11), true, c2581w);
        collectPrefetchPositionsForLayoutState(c2581w, this.mLayoutState, interfaceC2557c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectInitialPrefetchPositions(int i11, RecyclerView.LayoutManager.InterfaceC2557c interfaceC2557c) {
        boolean z11;
        int i12;
        SavedState savedState = this.mPendingSavedState;
        if (savedState == null || !savedState.m11729a()) {
            m11714J();
            z11 = this.mShouldReverseLayout;
            i12 = this.mPendingScrollPosition;
            if (i12 == -1) {
                i12 = z11 ? i11 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.mPendingSavedState;
            z11 = savedState2.f9035c;
            i12 = savedState2.f9033a;
        }
        int i13 = z11 ? -1 : 1;
        for (int i14 = 0; i14 < this.mInitialPrefetchItemCount && i12 >= 0 && i12 < i11; i14++) {
            interfaceC2557c.mo11935a(i12, 0);
            i12 += i13;
        }
    }

    public void collectPrefetchPositionsForLayoutState(RecyclerView.C2581w c2581w, C2552c c2552c, RecyclerView.LayoutManager.InterfaceC2557c interfaceC2557c) {
        int i11 = c2552c.f9048d;
        if (i11 < 0 || i11 >= c2581w.m12074c()) {
            return;
        }
        interfaceC2557c.mo11935a(i11, Math.max(0, c2552c.f9051g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.C2581w c2581w) {
        return m11723u(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.C2581w c2581w) {
        return m11724v(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.C2581w c2581w) {
        return m11725w(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2580v.b
    public PointF computeScrollVectorForPosition(int i11) {
        if (getChildCount() == 0) {
            return null;
        }
        int i12 = (i11 < getPosition(getChildAt(0))) != this.mShouldReverseLayout ? -1 : 1;
        return this.mOrientation == 0 ? new PointF(i12, 0.0f) : new PointF(0.0f, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.C2581w c2581w) {
        return m11723u(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.C2581w c2581w) {
        return m11724v(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.C2581w c2581w) {
        return m11725w(c2581w);
    }

    public int convertFocusDirectionToLayoutDirection(int i11) {
        return i11 != 1 ? i11 != 2 ? i11 != 17 ? i11 != 33 ? i11 != 66 ? (i11 == 130 && this.mOrientation == 1) ? 1 : Integer.MIN_VALUE : this.mOrientation == 0 ? 1 : Integer.MIN_VALUE : this.mOrientation == 1 ? -1 : Integer.MIN_VALUE : this.mOrientation == 0 ? -1 : Integer.MIN_VALUE : (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1 : (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
    }

    public C2552c createLayoutState() {
        return new C2552c();
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public int fill(RecyclerView.C2577s c2577s, C2552c c2552c, RecyclerView.C2581w c2581w, boolean z11) {
        int i11 = c2552c.f9047c;
        int i12 = c2552c.f9051g;
        if (i12 != Integer.MIN_VALUE) {
            if (i11 < 0) {
                c2552c.f9051g = i12 + i11;
            }
            m11711G(c2577s, c2552c);
        }
        int i13 = c2552c.f9047c + c2552c.f9052h;
        C2551b c2551b = this.mLayoutChunkResult;
        while (true) {
            if ((!c2552c.f9057m && i13 <= 0) || !c2552c.m11741c(c2581w)) {
                break;
            }
            c2551b.m11738a();
            layoutChunk(c2577s, c2581w, c2552c, c2551b);
            if (!c2551b.f9042b) {
                c2552c.f9046b += c2551b.f9041a * c2552c.f9050f;
                if (!c2551b.f9043c || c2552c.f9056l != null || !c2581w.m12077f()) {
                    int i14 = c2552c.f9047c;
                    int i15 = c2551b.f9041a;
                    c2552c.f9047c = i14 - i15;
                    i13 -= i15;
                }
                int i16 = c2552c.f9051g;
                if (i16 != Integer.MIN_VALUE) {
                    int i17 = i16 + c2551b.f9041a;
                    c2552c.f9051g = i17;
                    int i18 = c2552c.f9047c;
                    if (i18 < 0) {
                        c2552c.f9051g = i17 + i18;
                    }
                    m11711G(c2577s, c2552c);
                }
                if (z11 && c2551b.f9044d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i11 - c2552c.f9047c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z11, boolean z12) {
        return this.mShouldReverseLayout ? findOneVisibleChild(0, getChildCount(), z11, z12) : findOneVisibleChild(getChildCount() - 1, -1, z11, z12);
    }

    public View findFirstVisibleChildClosestToStart(boolean z11, boolean z12) {
        return this.mShouldReverseLayout ? findOneVisibleChild(getChildCount() - 1, -1, z11, z12) : findOneVisibleChild(0, getChildCount(), z11, z12);
    }

    public int findFirstVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i11, int i12) {
        int i13;
        int i14;
        ensureLayoutState();
        if (i12 <= i11 && i12 >= i11) {
            return getChildAt(i11);
        }
        if (this.mOrientationHelper.mo12457g(getChildAt(i11)) < this.mOrientationHelper.mo12463m()) {
            i13 = 16644;
            i14 = 16388;
        } else {
            i13 = 4161;
            i14 = 4097;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.m12230a(i11, i12, i13, i14) : this.mVerticalBoundCheck.m12230a(i11, i12, i13, i14);
    }

    public View findOneVisibleChild(int i11, int i12, boolean z11, boolean z12) {
        ensureLayoutState();
        int i13 = z11 ? 24579 : 320;
        int i14 = z12 ? 320 : 0;
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.m12230a(i11, i12, i13, i14) : this.mVerticalBoundCheck.m12230a(i11, i12, i13, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View findReferenceChild(androidx.recyclerview.widget.RecyclerView.C2577s r17, androidx.recyclerview.widget.RecyclerView.C2581w r18, boolean r19, boolean r20) {
        /*
            r16 = this;
            r0 = r16
            r0.ensureLayoutState()
            int r1 = r0.getChildCount()
            r2 = 0
            r3 = 1
            if (r20 == 0) goto L15
            int r1 = r0.getChildCount()
            int r1 = r1 - r3
            r4 = -1
            r5 = -1
            goto L18
        L15:
            r4 = r1
            r1 = 0
            r5 = 1
        L18:
            int r6 = r18.m12074c()
            androidx.recyclerview.widget.s r7 = r0.mOrientationHelper
            int r7 = r7.mo12463m()
            androidx.recyclerview.widget.s r8 = r0.mOrientationHelper
            int r8 = r8.mo12459i()
            r9 = 0
            r10 = r9
            r11 = r10
        L2b:
            if (r1 == r4) goto L7a
            android.view.View r12 = r0.getChildAt(r1)
            int r13 = r0.getPosition(r12)
            androidx.recyclerview.widget.s r14 = r0.mOrientationHelper
            int r14 = r14.mo12457g(r12)
            androidx.recyclerview.widget.s r15 = r0.mOrientationHelper
            int r15 = r15.mo12454d(r12)
            if (r13 < 0) goto L78
            if (r13 >= r6) goto L78
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$m r13 = (androidx.recyclerview.widget.RecyclerView.C2571m) r13
            boolean r13 = r13.m11987d()
            if (r13 == 0) goto L55
            if (r11 != 0) goto L78
            r11 = r12
            goto L78
        L55:
            if (r15 > r7) goto L5b
            if (r14 >= r7) goto L5b
            r13 = 1
            goto L5c
        L5b:
            r13 = 0
        L5c:
            if (r14 < r8) goto L62
            if (r15 <= r8) goto L62
            r14 = 1
            goto L63
        L62:
            r14 = 0
        L63:
            if (r13 != 0) goto L69
            if (r14 == 0) goto L68
            goto L69
        L68:
            return r12
        L69:
            if (r19 == 0) goto L71
            if (r14 == 0) goto L6e
            goto L73
        L6e:
            if (r9 != 0) goto L78
            goto L77
        L71:
            if (r13 == 0) goto L75
        L73:
            r10 = r12
            goto L78
        L75:
            if (r9 != 0) goto L78
        L77:
            r9 = r12
        L78:
            int r1 = r1 + r5
            goto L2b
        L7a:
            if (r9 == 0) goto L7d
            return r9
        L7d:
            if (r10 == 0) goto L80
            return r10
        L80:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.findReferenceChild(androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.RecyclerView$w, boolean, boolean):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i11) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i11 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i11) {
                return childAt;
            }
        }
        return super.findViewByPosition(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateDefaultLayoutParams() {
        return new RecyclerView.C2571m(-2, -2);
    }

    @Deprecated
    public int getExtraLayoutSpace(RecyclerView.C2581w c2581w) {
        if (c2581w.m12076e()) {
            return this.mOrientationHelper.mo12464n();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: isAutoMeasureEnabled */
    public boolean getIsAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public void layoutChunk(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, C2552c c2552c, C2551b c2551b) {
        int i11;
        int i12;
        int i13;
        int i14;
        int paddingLeft;
        int iMo12456f;
        int i15;
        int i16;
        View viewM11742d = c2552c.m11742d(c2577s);
        if (viewM11742d == null) {
            c2551b.f9042b = true;
            return;
        }
        RecyclerView.C2571m c2571m = (RecyclerView.C2571m) viewM11742d.getLayoutParams();
        if (c2552c.f9056l == null) {
            if (this.mShouldReverseLayout == (c2552c.f9050f == -1)) {
                addView(viewM11742d);
            } else {
                addView(viewM11742d, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (c2552c.f9050f == -1)) {
                addDisappearingView(viewM11742d);
            } else {
                addDisappearingView(viewM11742d, 0);
            }
        }
        measureChildWithMargins(viewM11742d, 0, 0);
        c2551b.f9041a = this.mOrientationHelper.mo12455e(viewM11742d);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                iMo12456f = getWidth() - getPaddingRight();
                paddingLeft = iMo12456f - this.mOrientationHelper.mo12456f(viewM11742d);
            } else {
                paddingLeft = getPaddingLeft();
                iMo12456f = this.mOrientationHelper.mo12456f(viewM11742d) + paddingLeft;
            }
            if (c2552c.f9050f == -1) {
                i16 = c2552c.f9046b;
                i15 = i16 - c2551b.f9041a;
            } else {
                i15 = c2552c.f9046b;
                i16 = c2551b.f9041a + i15;
            }
            int i17 = paddingLeft;
            i14 = i15;
            i13 = i17;
            i12 = i16;
            i11 = iMo12456f;
        } else {
            int paddingTop = getPaddingTop();
            int iMo12456f2 = this.mOrientationHelper.mo12456f(viewM11742d) + paddingTop;
            if (c2552c.f9050f == -1) {
                int i18 = c2552c.f9046b;
                i13 = i18 - c2551b.f9041a;
                i11 = i18;
                i12 = iMo12456f2;
            } else {
                int i19 = c2552c.f9046b;
                i11 = c2551b.f9041a + i19;
                i12 = iMo12456f2;
                i13 = i19;
            }
            i14 = paddingTop;
        }
        layoutDecoratedWithMargins(viewM11742d, i13, i14, i11, i12);
        if (c2571m.m11987d() || c2571m.m11986c()) {
            c2551b.f9043c = true;
        }
        c2551b.f9044d = viewM11742d.hasFocusable();
    }

    public final void logChildren() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            getPosition(childAt);
            this.mOrientationHelper.mo12457g(childAt);
        }
    }

    public void onAnchorReady(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, C2550a c2550a, int i11) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C2577s c2577s) {
        super.onDetachedFromWindow(recyclerView, c2577s);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(c2577s);
            c2577s.m12024c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        int iConvertFocusDirectionToLayoutDirection;
        m11714J();
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i11)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        m11718N(iConvertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.mo12464n() * MAX_SCROLL_FACTOR), false, c2581w);
        C2552c c2552c = this.mLayoutState;
        c2552c.f9051g = Integer.MIN_VALUE;
        c2552c.f9045a = false;
        fill(c2577s, c2552c, c2581w, true);
        View viewM11707A = iConvertFocusDirectionToLayoutDirection == -1 ? m11707A() : m11728z();
        View viewM11706E = iConvertFocusDirectionToLayoutDirection == -1 ? m11706E() : m11705D();
        if (!viewM11706E.hasFocusable()) {
            return viewM11707A;
        }
        if (viewM11707A == null) {
            return null;
        }
        return viewM11706E;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        int i11;
        int i12;
        int i13;
        int i14;
        int iM11708B;
        int i15;
        View viewFindViewByPosition;
        int iMo12457g;
        int iMo12459i;
        int i16 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && c2581w.m12074c() == 0) {
            removeAndRecycleAllViews(c2577s);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.m11729a()) {
            this.mPendingScrollPosition = this.mPendingSavedState.f9033a;
        }
        ensureLayoutState();
        this.mLayoutState.f9045a = false;
        m11714J();
        View focusedChild = getFocusedChild();
        C2550a c2550a = this.mAnchorInfo;
        if (!c2550a.f9040e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            c2550a.m11737e();
            C2550a c2550a2 = this.mAnchorInfo;
            c2550a2.f9039d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            m11717M(c2577s, c2581w, c2550a2);
            this.mAnchorInfo.f9040e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.mo12457g(focusedChild) >= this.mOrientationHelper.mo12459i() || this.mOrientationHelper.mo12454d(focusedChild) <= this.mOrientationHelper.mo12463m())) {
            this.mAnchorInfo.m11735c(focusedChild, getPosition(focusedChild));
        }
        C2552c c2552c = this.mLayoutState;
        c2552c.f9050f = c2552c.f9055k >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(c2581w, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.mo12463m();
        int iMax2 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.mo12460j();
        if (c2581w.m12077f() && (i15 = this.mPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i15)) != null) {
            if (this.mShouldReverseLayout) {
                iMo12459i = this.mOrientationHelper.mo12459i() - this.mOrientationHelper.mo12454d(viewFindViewByPosition);
                iMo12457g = this.mPendingScrollPositionOffset;
            } else {
                iMo12457g = this.mOrientationHelper.mo12457g(viewFindViewByPosition) - this.mOrientationHelper.mo12463m();
                iMo12459i = this.mPendingScrollPositionOffset;
            }
            int i17 = iMo12459i - iMo12457g;
            if (i17 > 0) {
                iMax += i17;
            } else {
                iMax2 -= i17;
            }
        }
        C2550a c2550a3 = this.mAnchorInfo;
        if (!c2550a3.f9039d ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i16 = 1;
        }
        onAnchorReady(c2577s, c2581w, c2550a3, i16);
        detachAndScrapAttachedViews(c2577s);
        this.mLayoutState.f9057m = resolveIsInfinite();
        this.mLayoutState.f9054j = c2581w.m12077f();
        this.mLayoutState.f9053i = 0;
        C2550a c2550a4 = this.mAnchorInfo;
        if (c2550a4.f9039d) {
            m11722R(c2550a4);
            C2552c c2552c2 = this.mLayoutState;
            c2552c2.f9052h = iMax;
            fill(c2577s, c2552c2, c2581w, false);
            C2552c c2552c3 = this.mLayoutState;
            i12 = c2552c3.f9046b;
            int i18 = c2552c3.f9048d;
            int i19 = c2552c3.f9047c;
            if (i19 > 0) {
                iMax2 += i19;
            }
            m11720P(this.mAnchorInfo);
            C2552c c2552c4 = this.mLayoutState;
            c2552c4.f9052h = iMax2;
            c2552c4.f9048d += c2552c4.f9049e;
            fill(c2577s, c2552c4, c2581w, false);
            C2552c c2552c5 = this.mLayoutState;
            i11 = c2552c5.f9046b;
            int i21 = c2552c5.f9047c;
            if (i21 > 0) {
                m11721Q(i18, i12);
                C2552c c2552c6 = this.mLayoutState;
                c2552c6.f9052h = i21;
                fill(c2577s, c2552c6, c2581w, false);
                i12 = this.mLayoutState.f9046b;
            }
        } else {
            m11720P(c2550a4);
            C2552c c2552c7 = this.mLayoutState;
            c2552c7.f9052h = iMax2;
            fill(c2577s, c2552c7, c2581w, false);
            C2552c c2552c8 = this.mLayoutState;
            i11 = c2552c8.f9046b;
            int i22 = c2552c8.f9048d;
            int i23 = c2552c8.f9047c;
            if (i23 > 0) {
                iMax += i23;
            }
            m11722R(this.mAnchorInfo);
            C2552c c2552c9 = this.mLayoutState;
            c2552c9.f9052h = iMax;
            c2552c9.f9048d += c2552c9.f9049e;
            fill(c2577s, c2552c9, c2581w, false);
            C2552c c2552c10 = this.mLayoutState;
            i12 = c2552c10.f9046b;
            int i24 = c2552c10.f9047c;
            if (i24 > 0) {
                m11719O(i22, i11);
                C2552c c2552c11 = this.mLayoutState;
                c2552c11.f9052h = i24;
                fill(c2577s, c2552c11, c2581w, false);
                i11 = this.mLayoutState.f9046b;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int iM11708B2 = m11708B(i11, c2577s, c2581w, true);
                i13 = i12 + iM11708B2;
                i14 = i11 + iM11708B2;
                iM11708B = m11709C(i13, c2577s, c2581w, false);
            } else {
                int iM11709C = m11709C(i12, c2577s, c2581w, true);
                i13 = i12 + iM11709C;
                i14 = i11 + iM11709C;
                iM11708B = m11708B(i14, c2577s, c2581w, false);
            }
            i12 = i13 + iM11708B;
            i11 = i14 + iM11708B;
        }
        m11710F(c2577s, c2581w, i12, i11);
        if (c2581w.m12077f()) {
            this.mAnchorInfo.m11737e();
        } else {
            this.mOrientationHelper.m12469s();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.C2581w c2581w) {
        super.onLayoutCompleted(c2581w);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.m11737e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.m11730b();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.m11730b();
            return savedState;
        }
        ensureLayoutState();
        boolean z11 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
        savedState.f9035c = z11;
        if (z11) {
            View viewM11705D = m11705D();
            savedState.f9034b = this.mOrientationHelper.mo12459i() - this.mOrientationHelper.mo12454d(viewM11705D);
            savedState.f9033a = getPosition(viewM11705D);
            return savedState;
        }
        View viewM11706E = m11706E();
        savedState.f9033a = getPosition(viewM11706E);
        savedState.f9034b = this.mOrientationHelper.mo12457g(viewM11706E) - this.mOrientationHelper.mo12463m();
        return savedState;
    }

    public void prepareForDrop(@NonNull View view, @NonNull View view2, int i11, int i12) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        m11714J();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        char c11 = position < position2 ? (char) 1 : (char) 65535;
        if (this.mShouldReverseLayout) {
            if (c11 == 1) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo12459i() - (this.mOrientationHelper.mo12457g(view2) + this.mOrientationHelper.mo12455e(view)));
                return;
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo12459i() - this.mOrientationHelper.mo12454d(view2));
                return;
            }
        }
        if (c11 == 65535) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo12457g(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo12454d(view2) - this.mOrientationHelper.mo12455e(view));
        }
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.mo12461k() == 0 && this.mOrientationHelper.mo12458h() == 0;
    }

    public int scrollBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0 || i11 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f9045a = true;
        int i12 = i11 > 0 ? 1 : -1;
        int iAbs = Math.abs(i11);
        m11718N(i12, iAbs, true, c2581w);
        C2552c c2552c = this.mLayoutState;
        int iFill = c2552c.f9051g + fill(c2577s, c2552c, c2581w, false);
        if (iFill < 0) {
            return 0;
        }
        if (iAbs > iFill) {
            i11 = i12 * iFill;
        }
        this.mOrientationHelper.mo12468r(-i11);
        this.mLayoutState.f9055k = i11;
        return i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i11, c2577s, c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i11) {
        this.mPendingScrollPosition = i11;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.m11730b();
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i11, int i12) {
        this.mPendingScrollPosition = i11;
        this.mPendingScrollPositionOffset = i12;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.m11730b();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i11, c2577s, c2581w);
    }

    public void setInitialPrefetchItemCount(int i11) {
        this.mInitialPrefetchItemCount = i11;
    }

    public void setOrientation(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i11);
        }
        assertNotInLayoutOrScroll(null);
        if (i11 != this.mOrientation || this.mOrientationHelper == null) {
            AbstractC2612s abstractC2612sM12452b = AbstractC2612s.m12452b(this, i11);
            this.mOrientationHelper = abstractC2612sM12452b;
            this.mAnchorInfo.f9036a = abstractC2612sM12452b;
            this.mOrientation = i11;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z11) {
        this.mRecycleChildrenOnDetach = z11;
    }

    public void setReverseLayout(boolean z11) {
        assertNotInLayoutOrScroll(null);
        if (z11 == this.mReverseLayout) {
            return;
        }
        this.mReverseLayout = z11;
        requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean z11) {
        this.mSmoothScrollbarEnabled = z11;
    }

    public void setStackFromEnd(boolean z11) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd == z11) {
            return;
        }
        this.mStackFromEnd = z11;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C2581w c2581w, int i11) {
        C2606m c2606m = new C2606m(recyclerView.getContext());
        c2606m.m12064p(i11);
        startSmoothScroll(c2606m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    /* renamed from: u */
    public final int m11723u(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return AbstractC2615v.m12483a(c2581w, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    /* renamed from: v */
    public final int m11724v(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return AbstractC2615v.m12484b(c2581w, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    public void validateChildOrder() {
        getChildCount();
        if (getChildCount() < 1) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int iMo12457g = this.mOrientationHelper.mo12457g(getChildAt(0));
        if (this.mShouldReverseLayout) {
            for (int i11 = 1; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                int position2 = getPosition(childAt);
                int iMo12457g2 = this.mOrientationHelper.mo12457g(childAt);
                if (position2 < position) {
                    logChildren();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("detected invalid position. loc invalid? ");
                    sb2.append(iMo12457g2 < iMo12457g);
                    throw new RuntimeException(sb2.toString());
                }
                if (iMo12457g2 > iMo12457g) {
                    logChildren();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i12 = 1; i12 < getChildCount(); i12++) {
            View childAt2 = getChildAt(i12);
            int position3 = getPosition(childAt2);
            int iMo12457g3 = this.mOrientationHelper.mo12457g(childAt2);
            if (position3 < position) {
                logChildren();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("detected invalid position. loc invalid? ");
                sb3.append(iMo12457g3 < iMo12457g);
                throw new RuntimeException(sb3.toString());
            }
            if (iMo12457g3 < iMo12457g) {
                logChildren();
                throw new RuntimeException("detected invalid location");
            }
        }
    }

    /* renamed from: w */
    public final int m11725w(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return AbstractC2615v.m12485c(c2581w, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    /* renamed from: x */
    public final View m11726x() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    /* renamed from: y */
    public final View m11727y() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    /* renamed from: z */
    public final View m11728z() {
        return this.mShouldReverseLayout ? m11726x() : m11727y();
    }

    public LinearLayoutManager(Context context, int i11, boolean z11) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new C2550a();
        this.mLayoutChunkResult = new C2551b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i11);
        setReverseLayout(z11);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new C2550a();
        this.mLayoutChunkResult = new C2551b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i11, i12);
        setOrientation(properties.f9155a);
        setReverseLayout(properties.f9157c);
        setStackFromEnd(properties.f9158d);
    }
}
