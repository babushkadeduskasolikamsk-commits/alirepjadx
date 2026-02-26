package com.aliexpress.aer.home.fusion.column;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.InterfaceC1702s;
import androidx.core.view.ViewGroupKt;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.service.utils.AbstractC8182a;
import com.taobao.accs.common.Constants;
import fj.AbstractC14504b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class HomeVerticalScrollView extends NestedScrollView implements InterfaceC1702s {

    /* renamed from: E */
    public int f18899E;

    /* renamed from: F */
    public ScrollDirection f18900F;

    /* renamed from: G */
    public boolean f18901G;

    /* renamed from: H */
    public boolean f18902H;

    /* renamed from: I */
    public Pair f18903I;

    /* renamed from: J */
    public List f18904J;

    /* renamed from: K */
    public final Lazy f18905K;

    /* renamed from: L */
    public int f18906L;

    /* renamed from: M */
    public final ConstraintLayout f18907M;

    @Parcelize
    @Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0083\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b\u001f\u0010\u0010¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/aer/home/fusion/column/HomeVerticalScrollView$LayoutState;", "Landroid/os/Parcelable;", "topViewState", "bottomViewState", "superState", "", "tabsStickyOffset", "<init>", "(Landroid/os/Parcelable;Landroid/os/Parcelable;Landroid/os/Parcelable;I)V", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/os/Parcelable;", "d", "()Landroid/os/Parcelable;", "b", "c", "I", "module-aer-home-fusion_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final /* data */ class LayoutState implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<LayoutState> CREATOR = new C5506a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Parcelable topViewState;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Parcelable bottomViewState;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Parcelable superState;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int tabsStickyOffset;

        /* renamed from: com.aliexpress.aer.home.fusion.column.HomeVerticalScrollView$LayoutState$a */
        public static final class C5506a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LayoutState createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new LayoutState(parcel.readParcelable(LayoutState.class.getClassLoader()), parcel.readParcelable(LayoutState.class.getClassLoader()), parcel.readParcelable(LayoutState.class.getClassLoader()), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LayoutState[] newArray(int i11) {
                return new LayoutState[i11];
            }
        }

        public LayoutState(Parcelable parcelable, Parcelable parcelable2, Parcelable parcelable3, int i11) {
            this.topViewState = parcelable;
            this.bottomViewState = parcelable2;
            this.superState = parcelable3;
            this.tabsStickyOffset = i11;
        }

        /* renamed from: a, reason: from getter */
        public final Parcelable getBottomViewState() {
            return this.bottomViewState;
        }

        /* renamed from: b, reason: from getter */
        public final Parcelable getSuperState() {
            return this.superState;
        }

        /* renamed from: c, reason: from getter */
        public final int getTabsStickyOffset() {
            return this.tabsStickyOffset;
        }

        /* renamed from: d, reason: from getter */
        public final Parcelable getTopViewState() {
            return this.topViewState;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LayoutState)) {
                return false;
            }
            LayoutState layoutState = (LayoutState) other;
            return Intrinsics.areEqual(this.topViewState, layoutState.topViewState) && Intrinsics.areEqual(this.bottomViewState, layoutState.bottomViewState) && Intrinsics.areEqual(this.superState, layoutState.superState) && this.tabsStickyOffset == layoutState.tabsStickyOffset;
        }

        public int hashCode() {
            Parcelable parcelable = this.topViewState;
            int iHashCode = (parcelable == null ? 0 : parcelable.hashCode()) * 31;
            Parcelable parcelable2 = this.bottomViewState;
            int iHashCode2 = (iHashCode + (parcelable2 == null ? 0 : parcelable2.hashCode())) * 31;
            Parcelable parcelable3 = this.superState;
            return ((iHashCode2 + (parcelable3 != null ? parcelable3.hashCode() : 0)) * 31) + this.tabsStickyOffset;
        }

        public String toString() {
            return "LayoutState(topViewState=" + this.topViewState + ", bottomViewState=" + this.bottomViewState + ", superState=" + this.superState + ", tabsStickyOffset=" + this.tabsStickyOffset + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.topViewState, flags);
            dest.writeParcelable(this.bottomViewState, flags);
            dest.writeParcelable(this.superState, flags);
            dest.writeInt(this.tabsStickyOffset);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/home/fusion/column/HomeVerticalScrollView$ScrollDirection;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "TOP", "BOTTOM", "NONE", "module-aer-home-fusion_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ScrollDirection {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScrollDirection[] $VALUES;
        private final int value;
        public static final ScrollDirection TOP = new ScrollDirection("TOP", 0, -1);
        public static final ScrollDirection BOTTOM = new ScrollDirection("BOTTOM", 1, 1);
        public static final ScrollDirection NONE = new ScrollDirection("NONE", 2, 0);

        private static final /* synthetic */ ScrollDirection[] $values() {
            return new ScrollDirection[]{TOP, BOTTOM, NONE};
        }

        static {
            ScrollDirection[] scrollDirectionArr$values = $values();
            $VALUES = scrollDirectionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(scrollDirectionArr$values);
        }

        private ScrollDirection(String str, int i11, int i12) {
            this.value = i12;
        }

        @NotNull
        public static EnumEntries<ScrollDirection> getEntries() {
            return $ENTRIES;
        }

        public static ScrollDirection valueOf(String str) {
            return (ScrollDirection) Enum.valueOf(ScrollDirection.class, str);
        }

        public static ScrollDirection[] values() {
            return (ScrollDirection[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    public /* synthetic */ HomeVerticalScrollView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* renamed from: C0 */
    public static final boolean m22209C0(HomeVerticalScrollView homeVerticalScrollView) {
        return homeVerticalScrollView.m22262Q0(homeVerticalScrollView, ScrollDirection.BOTTOM);
    }

    /* renamed from: D0 */
    public static final boolean m22210D0(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: E0 */
    public static final boolean m22211E0(HomeVerticalScrollView homeVerticalScrollView) {
        return homeVerticalScrollView.m22262Q0(homeVerticalScrollView, ScrollDirection.TOP);
    }

    /* renamed from: F0 */
    public static final boolean m22212F0(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: G0 */
    public static final boolean m22213G0(HomeVerticalScrollView homeVerticalScrollView, View view) {
        return homeVerticalScrollView.m22262Q0(view, ScrollDirection.BOTTOM);
    }

    /* renamed from: H0 */
    public static final boolean m22214H0(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: I0 */
    public static final boolean m22215I0(HomeVerticalScrollView homeVerticalScrollView, View view) {
        return homeVerticalScrollView.m22262Q0(view, ScrollDirection.TOP) || view.getScrollY() == 0;
    }

    /* renamed from: J0 */
    public static final boolean m22216J0(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: K0 */
    public static final boolean m22217K0(Lazy lazy, Lazy lazy2) {
        return m22210D0(lazy) || m22214H0(lazy2);
    }

    /* renamed from: L0 */
    public static final boolean m22218L0(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: M0 */
    public static final boolean m22219M0(Lazy lazy, Lazy lazy2) {
        return m22212F0(lazy) || m22216J0(lazy2);
    }

    /* renamed from: N0 */
    public static final boolean m22220N0(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: T0 */
    public static final double m22221T0(HomeVerticalScrollView homeVerticalScrollView) {
        return ViewConfiguration.get(homeVerticalScrollView.getContext()).getScaledMinimumFlingVelocity() * 0.5d;
    }

    /* renamed from: U0 */
    public static final boolean m22222U0(HomeVerticalScrollView homeVerticalScrollView) {
        return homeVerticalScrollView.m22262Q0(homeVerticalScrollView, ScrollDirection.BOTTOM);
    }

    /* renamed from: V0 */
    public static final boolean m22223V0(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: W0 */
    public static final boolean m22224W0(HomeVerticalScrollView homeVerticalScrollView) {
        return homeVerticalScrollView.m22262Q0(homeVerticalScrollView, ScrollDirection.TOP);
    }

    /* renamed from: X0 */
    public static final boolean m22225X0(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: Y0 */
    public static final boolean m22226Y0(HomeVerticalScrollView homeVerticalScrollView, View view) {
        return homeVerticalScrollView.m22262Q0(view, ScrollDirection.BOTTOM);
    }

    /* renamed from: Z0 */
    public static final boolean m22227Z0(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: a1 */
    public static final boolean m22229a1(HomeVerticalScrollView homeVerticalScrollView, View view) {
        return homeVerticalScrollView.m22262Q0(view, ScrollDirection.TOP);
    }

    /* renamed from: b1 */
    public static final boolean m22231b1(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: c1 */
    public static final ViewGroup m22233c1(HomeVerticalScrollView homeVerticalScrollView, View view) {
        return homeVerticalScrollView.m22267m1(view);
    }

    /* renamed from: d1 */
    public static final ViewGroup m22235d1(Lazy lazy) {
        return (ViewGroup) lazy.getValue();
    }

    /* renamed from: e1 */
    public static final Integer m22237e1(HomeVerticalScrollView homeVerticalScrollView, Lazy lazy) {
        ViewGroup viewGroupM22235d1 = m22235d1(lazy);
        if (viewGroupM22235d1 != null) {
            return Integer.valueOf(homeVerticalScrollView.m22261P0(viewGroupM22235d1));
        }
        return null;
    }

    /* renamed from: f1 */
    public static final Integer m22239f1(Lazy lazy) {
        return (Integer) lazy.getValue();
    }

    /* renamed from: g1 */
    public static final boolean m22241g1(Lazy lazy, Lazy lazy2) {
        return !m22227Z0(lazy) && m22225X0(lazy2);
    }

    private final View getBottomView() {
        return (View) SequencesKt.elementAtOrNull(ViewGroupKt.m7411a(this.f18907M), 1);
    }

    private final double getMinFlingY() {
        return ((Number) this.f18905K.getValue()).doubleValue();
    }

    private final View getTopView() {
        return (View) SequencesKt.elementAtOrNull(ViewGroupKt.m7411a(this.f18907M), 0);
    }

    /* renamed from: h1 */
    public static final boolean m22243h1(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: i1 */
    public static final boolean m22245i1(Lazy lazy, Lazy lazy2) {
        return !m22231b1(lazy) && m22223V0(lazy2);
    }

    /* renamed from: j1 */
    public static final boolean m22247j1(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* renamed from: u0 */
    public static /* synthetic */ boolean m22255u0(HomeVerticalScrollView homeVerticalScrollView, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = homeVerticalScrollView.getHeight();
        }
        if ((i12 & 2) != 0) {
            z11 = true;
        }
        return homeVerticalScrollView.m22275t0(i11, z11);
    }

    /* renamed from: v0 */
    public static final void m22256v0(HomeVerticalScrollView homeVerticalScrollView) {
        m22255u0(homeVerticalScrollView, 0, false, 1, null);
    }

    /* renamed from: z0 */
    public static final List m22257z0(HomeVerticalScrollView homeVerticalScrollView, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return homeVerticalScrollView.m22277x0(it);
    }

    /* renamed from: A0 */
    public final ViewGroup m22258A0(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return null;
        }
        if (viewGroup.getId() != this.f18907M.getId()) {
            return m22258A0(viewGroup);
        }
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    /* renamed from: B0 */
    public final void m22259B0(final View view) {
        final Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22209C0(this.f18942a));
            }
        });
        final Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22211E0(this.f18917a));
            }
        });
        final Lazy lazy3 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22213G0(this.f18918a, view));
            }
        });
        final Lazy lazy4 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22215I0(this.f18920a, view));
            }
        });
        Lazy lazy5 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22217K0(lazy, lazy3));
            }
        });
        Lazy lazy6 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22219M0(lazy2, lazy4));
            }
        });
        if (m22218L0(lazy5) || m22220N0(lazy6)) {
            ViewGroup viewGroupM22258A0 = m22258A0(view);
            if (viewGroupM22258A0 == null) {
                return;
            }
            View childAt = this.f18907M.getChildAt(this.f18907M.indexOfChild(viewGroupM22258A0) + this.f18900F.getValue());
            ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            ViewParent viewParentM51049a = viewGroup != null ? AbstractC14504b.m51049a(viewGroup) : null;
            double minFlingY = this.f18899E * getMinFlingY();
            RecyclerView recyclerView = viewParentM51049a instanceof RecyclerView ? (RecyclerView) viewParentM51049a : null;
            if (recyclerView != null) {
                recyclerView.m11833i0(0, (int) minFlingY);
            } else {
                ScrollView scrollView = viewParentM51049a instanceof ScrollView ? (ScrollView) viewParentM51049a : null;
                if (scrollView != null) {
                    scrollView.fling((int) minFlingY);
                }
            }
        }
        this.f18899E = 0;
    }

    /* renamed from: O0 */
    public final View m22260O0(int i11) {
        View childAt = this.f18907M.getChildAt(i11);
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        return childAt;
    }

    /* renamed from: P0 */
    public final int m22261P0(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        return iArr[1] - iArr2[1];
    }

    /* renamed from: Q0 */
    public final boolean m22262Q0(View view, ScrollDirection scrollDirection) {
        return !view.canScrollVertically(scrollDirection.getValue());
    }

    /* renamed from: R0 */
    public final boolean m22263R0() {
        return m22262Q0(this, ScrollDirection.BOTTOM);
    }

    /* renamed from: S0 */
    public final boolean m22264S0() {
        return m22262Q0(this, ScrollDirection.TOP);
    }

    public final int getTabsStickyOffset() {
        return this.f18906L;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC1700r
    /* renamed from: j */
    public void mo1828j(View target, int i11) {
        Intrinsics.checkNotNullParameter(target, "target");
        super.mo1828j(target, i11);
        if (this.f18899E == 0 || !this.f18902H) {
            return;
        }
        m22259B0(target);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC1700r
    /* renamed from: k */
    public void mo1829k(final View target, int i11, int i12, int[] consumed, int i13) {
        Integer numM22239f1;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        final Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22222U0(this.f18916a));
            }
        });
        final Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22224W0(this.f18928a));
            }
        });
        final Lazy lazy3 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22226Y0(this.f18929a, target));
            }
        });
        final Lazy lazy4 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22229a1(this.f18931a, target));
            }
        });
        final Lazy lazy5 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeVerticalScrollView.m22233c1(this.f18933a, target);
            }
        });
        Lazy lazy6 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeVerticalScrollView.m22237e1(this.f18935a, lazy5);
            }
        });
        m22271q1();
        if (i12 > 0 && m22225X0(lazy2) && !m22227Z0(lazy3) && ((numM22239f1 = m22239f1(lazy6)) == null || numM22239f1.intValue() != 0)) {
            scrollBy(0, i12);
            consumed[1] = i12;
            return;
        }
        Lazy lazy7 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22241g1(lazy3, lazy2));
            }
        });
        Lazy lazy8 = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HomeVerticalScrollView.m22245i1(lazy4, lazy));
            }
        });
        if (m22243h1(lazy7) || m22247j1(lazy8)) {
            return;
        }
        if (i12 < 0 && !m22225X0(lazy2) && !m22231b1(lazy4)) {
            scrollBy(0, i12);
            consumed[1] = i12;
        } else if (i12 <= 0 || m22223V0(lazy) || m22227Z0(lazy3)) {
            super.mo1829k(target, i11, i12, consumed, i13);
        } else {
            scrollBy(0, i12);
            consumed[1] = i12;
        }
    }

    /* renamed from: k1 */
    public final void m22265k1() {
        this.f18907M.removeAllViews();
    }

    /* renamed from: l1 */
    public final void m22266l1(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f18907M.removeView(view);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC1702s
    /* renamed from: m */
    public void mo1831m(View target, int i11, int i12, int i13, int i14, int i15, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i14 != 0) {
            this.f18899E = i14;
            this.f18900F = i14 < 0 ? ScrollDirection.TOP : ScrollDirection.BOTTOM;
        }
        if (i12 != 0) {
            this.f18900F = i12 < 0 ? ScrollDirection.TOP : ScrollDirection.BOTTOM;
        }
        super.mo1831m(target, i11, i12, i13, i14, i15, consumed);
    }

    /* renamed from: m1 */
    public final ViewGroup m22267m1(View view) {
        WeakReference weakReference;
        Pair pair = this.f18903I;
        if (pair != null) {
            Integer num = (Integer) pair.getFirst();
            int id2 = view.getId();
            if (num != null && num.intValue() == id2) {
                Pair pair2 = this.f18903I;
                if (pair2 == null || (weakReference = (WeakReference) pair2.getSecond()) == null) {
                    return null;
                }
                return (ViewGroup) weakReference.get();
            }
        }
        ViewGroup viewGroupM22258A0 = m22258A0(view);
        if (viewGroupM22258A0 == null) {
            return null;
        }
        this.f18903I = TuplesKt.m57998to(Integer.valueOf(view.getId()), new WeakReference(viewGroupM22258A0));
        return viewGroupM22258A0;
    }

    /* renamed from: n1 */
    public final int m22268n1() {
        return AbstractC8182a.m30835n(getContext()) - AbstractC8182a.m30822a(getContext(), 56.0f);
    }

    /* renamed from: o1 */
    public final void m22269o1() {
        View topView = getTopView();
        ViewGroup viewGroup = topView instanceof ViewGroup ? (ViewGroup) topView : null;
        ViewGroup viewGroupM51049a = viewGroup != null ? AbstractC14504b.m51049a(viewGroup) : null;
        RecyclerView recyclerView = viewGroupM51049a instanceof RecyclerView ? (RecyclerView) viewGroupM51049a : null;
        Object layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (m22262Q0(this, ScrollDirection.BOTTOM) || recyclerView == null || linearLayoutManager == null) {
            return;
        }
        this.f18902H = false;
        recyclerView.m11860t1(linearLayoutManager.getItemCount() - 1);
        this.f18902H = true;
        m7755U(0, this.f18907M.getHeight(), 600);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        Intrinsics.checkNotNullParameter(ev2, "ev");
        if (ev2.getAction() != 0) {
            return false;
        }
        m22273r1();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.View] */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.LayoutManager layoutManager2;
        LayoutState layoutState = parcelable instanceof LayoutState ? (LayoutState) parcelable : null;
        super.onRestoreInstanceState(layoutState != null ? layoutState.getSuperState() : null);
        View topView = getTopView();
        ViewGroup viewGroup = topView instanceof ViewGroup ? (ViewGroup) topView : null;
        int i11 = 0;
        if (viewGroup != null) {
            if (!(viewGroup instanceof RecyclerView)) {
                LinkedList linkedList = new LinkedList();
                CollectionsKt.addAll(linkedList, ViewGroupKt.m7411a(viewGroup));
                int i12 = 0;
                while (true) {
                    ?? r52 = (View) linkedList.pollFirst();
                    if (r52 == 0) {
                        break;
                    }
                    if (!(r52 instanceof RecyclerView)) {
                        if (r52 instanceof ViewGroup) {
                            CollectionsKt.addAll(linkedList, ViewGroupKt.m7411a((ViewGroup) r52));
                            i12++;
                        }
                        if (linkedList.isEmpty() && i12 != 10) {
                            break;
                        }
                    } else {
                        viewGroup = r52;
                        break;
                    }
                }
                viewGroup = null;
            }
            recyclerView = (RecyclerView) viewGroup;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null && (layoutManager2 = recyclerView.getLayoutManager()) != null) {
            layoutManager2.onRestoreInstanceState(layoutState != null ? layoutState.getTopViewState() : null);
        }
        View bottomView = getBottomView();
        ?? r02 = bottomView instanceof ViewGroup ? (ViewGroup) bottomView : 0;
        if (r02 != 0) {
            if (!(r02 instanceof RecyclerView)) {
                LinkedList linkedList2 = new LinkedList();
                CollectionsKt.addAll(linkedList2, ViewGroupKt.m7411a(r02));
                while (true) {
                    r02 = (View) linkedList2.pollFirst();
                    if (r02 == 0) {
                        break;
                    }
                    if (!(r02 instanceof RecyclerView)) {
                        if (r02 instanceof ViewGroup) {
                            CollectionsKt.addAll(linkedList2, ViewGroupKt.m7411a((ViewGroup) r02));
                            i11++;
                        }
                        if (linkedList2.isEmpty() && i11 != 10) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                r02 = 0;
            }
            recyclerView2 = (RecyclerView) r02;
        } else {
            recyclerView2 = null;
        }
        if (recyclerView2 != null && (layoutManager = recyclerView2.getLayoutManager()) != null) {
            layoutManager.onRestoreInstanceState(layoutState != null ? layoutState.getBottomViewState() : null);
        }
        if (layoutState != null) {
            setTabsStickyOffset(layoutState.getTabsStickyOffset());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View] */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.LayoutManager layoutManager2;
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(parcelableOnSaveInstanceState, "onSaveInstanceState(...)");
        View topView = getTopView();
        Parcelable parcelableOnSaveInstanceState2 = null;
        ViewGroup viewGroup = topView instanceof ViewGroup ? (ViewGroup) topView : null;
        int i11 = 0;
        if (viewGroup != null) {
            if (!(viewGroup instanceof RecyclerView)) {
                LinkedList linkedList = new LinkedList();
                CollectionsKt.addAll(linkedList, ViewGroupKt.m7411a(viewGroup));
                int i12 = 0;
                while (true) {
                    ?? r62 = (View) linkedList.pollFirst();
                    if (r62 == 0) {
                        break;
                    }
                    if (!(r62 instanceof RecyclerView)) {
                        if (r62 instanceof ViewGroup) {
                            CollectionsKt.addAll(linkedList, ViewGroupKt.m7411a((ViewGroup) r62));
                            i12++;
                        }
                        if (linkedList.isEmpty() && i12 != 10) {
                            break;
                        }
                    } else {
                        viewGroup = r62;
                        break;
                    }
                }
                viewGroup = null;
            }
            recyclerView = (RecyclerView) viewGroup;
        } else {
            recyclerView = null;
        }
        Parcelable parcelableOnSaveInstanceState3 = (recyclerView == null || (layoutManager2 = recyclerView.getLayoutManager()) == null) ? null : layoutManager2.onSaveInstanceState();
        View bottomView = getBottomView();
        ?? r52 = bottomView instanceof ViewGroup ? (ViewGroup) bottomView : 0;
        if (r52 != 0) {
            if (!(r52 instanceof RecyclerView)) {
                LinkedList linkedList2 = new LinkedList();
                CollectionsKt.addAll(linkedList2, ViewGroupKt.m7411a(r52));
                while (true) {
                    r52 = (View) linkedList2.pollFirst();
                    if (r52 == 0) {
                        break;
                    }
                    if (!(r52 instanceof RecyclerView)) {
                        if (r52 instanceof ViewGroup) {
                            CollectionsKt.addAll(linkedList2, ViewGroupKt.m7411a((ViewGroup) r52));
                            i11++;
                        }
                        if (linkedList2.isEmpty() && i11 != 10) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                r52 = 0;
            }
            recyclerView2 = (RecyclerView) r52;
        } else {
            recyclerView2 = null;
        }
        if (recyclerView2 != null && (layoutManager = recyclerView2.getLayoutManager()) != null) {
            parcelableOnSaveInstanceState2 = layoutManager.onSaveInstanceState();
        }
        return new LayoutState(parcelableOnSaveInstanceState3, parcelableOnSaveInstanceState2, parcelableOnSaveInstanceState, this.f18906L);
    }

    /* renamed from: p1 */
    public final void m22270p1() {
        View bottomView = getBottomView();
        ViewGroup viewGroup = bottomView instanceof ViewGroup ? (ViewGroup) bottomView : null;
        ViewGroup viewGroupM51049a = viewGroup != null ? AbstractC14504b.m51049a(viewGroup) : null;
        RecyclerView recyclerView = viewGroupM51049a instanceof RecyclerView ? (RecyclerView) viewGroupM51049a : null;
        View topView = getTopView();
        ViewGroup viewGroup2 = topView instanceof ViewGroup ? (ViewGroup) topView : null;
        ViewGroup viewGroupM51049a2 = viewGroup2 != null ? AbstractC14504b.m51049a(viewGroup2) : null;
        RecyclerView recyclerView2 = viewGroupM51049a2 instanceof RecyclerView ? (RecyclerView) viewGroupM51049a2 : null;
        Object layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (m22262Q0(this, ScrollDirection.TOP) || (linearLayoutManager != null && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0)) {
            if (recyclerView2 != null) {
                recyclerView2.m11860t1(0);
            }
            m7755U(0, 0, 600);
        } else {
            this.f18902H = false;
            if (recyclerView != null) {
                recyclerView.m11860t1(0);
            }
            this.f18902H = true;
        }
    }

    /* renamed from: q1 */
    public final void m22271q1() {
        View bottomView = getBottomView();
        boolean z11 = getScrollY() < (bottomView != null ? (int) bottomView.getY() : -1) - this.f18906L;
        if (this.f18901G == z11) {
            return;
        }
        this.f18901G = z11;
        Iterator it = this.f18904J.iterator();
        while (it.hasNext()) {
            ((InterfaceC5532y) it.next()).mo22309a();
        }
    }

    /* renamed from: r0 */
    public final void m22272r0(View view) {
        ViewGroup viewGroupM51049a;
        ViewGroup viewGroupM51049a2;
        Intrinsics.checkNotNullParameter(view, "view");
        int childCount = this.f18907M.getChildCount();
        View view2 = (View) SequencesKt.lastOrNull(ViewGroupKt.m7411a(this.f18907M));
        this.f18907M.addView(view);
        if (childCount == 0) {
            view.setId(View.generateViewId());
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null && (viewGroupM51049a2 = AbstractC14504b.m51049a(viewGroup)) != null) {
                viewGroupM51049a2.setId(View.generateViewId());
            }
            view.setLayoutParams(new ConstraintLayout.C1493b(-1, -2));
            C1496a c1496a = new C1496a();
            c1496a.m6445j(this.f18907M);
            c1496a.m6451p(view.getId(), m22268n1());
            if (view2 != null) {
                c1496a.m6447l(view.getId(), 3, view2.getId(), 4);
            }
            c1496a.m6439d(this.f18907M);
        }
        if (childCount == 1) {
            view.setId(View.generateViewId());
            ViewGroup viewGroup2 = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup2 != null && (viewGroupM51049a = AbstractC14504b.m51049a(viewGroup2)) != null) {
                viewGroupM51049a.setId(View.generateViewId());
            }
            view.setLayoutParams(new ConstraintLayout.C1493b(-1, m22268n1() - this.f18906L));
            C1496a c1496a2 = new C1496a();
            c1496a2.m6445j(this.f18907M);
            if (view2 != null) {
                c1496a2.m6447l(view.getId(), 3, view2.getId(), 4);
            }
            c1496a2.m6439d(this.f18907M);
            m22278y0();
        }
    }

    /* renamed from: r1 */
    public final void m22273r1() {
        View topView = getTopView();
        ViewGroup viewGroup = topView instanceof ViewGroup ? (ViewGroup) topView : null;
        ViewGroup viewGroupM51049a = viewGroup != null ? AbstractC14504b.m51049a(viewGroup) : null;
        RecyclerView recyclerView = viewGroupM51049a instanceof RecyclerView ? (RecyclerView) viewGroupM51049a : null;
        if (recyclerView != null) {
            recyclerView.m11773G1();
        }
        View bottomView = getBottomView();
        ViewGroup viewGroup2 = bottomView instanceof ViewGroup ? (ViewGroup) bottomView : null;
        ViewParent viewParentM51049a = viewGroup2 != null ? AbstractC14504b.m51049a(viewGroup2) : null;
        RecyclerView recyclerView2 = viewParentM51049a instanceof RecyclerView ? (RecyclerView) viewParentM51049a : null;
        if (recyclerView2 != null) {
            recyclerView2.m11773G1();
        }
    }

    /* renamed from: s0 */
    public final int m22274s0(int i11) {
        return Math.min(i11, i11 - this.f18906L);
    }

    public final void setTabsStickyOffset(int i11) {
        View bottomView;
        if (this.f18906L == i11) {
            return;
        }
        this.f18906L = i11;
        if (!m22255u0(this, 0, false, 3, null) || (bottomView = getBottomView()) == null) {
            return;
        }
        bottomView.invalidate();
    }

    /* renamed from: t0 */
    public final boolean m22275t0(int i11, boolean z11) {
        if (i11 == 0 && z11) {
            post(new Runnable() { // from class: com.aliexpress.aer.home.fusion.column.l
                @Override // java.lang.Runnable
                public final void run() {
                    HomeVerticalScrollView.m22256v0(this.f18926a);
                }
            });
            return false;
        }
        View bottomView = getBottomView();
        if (bottomView == null) {
            return false;
        }
        int iM22274s0 = m22274s0(i11);
        if (iM22274s0 == bottomView.getHeight() && iM22274s0 == bottomView.getLayoutParams().height) {
            return false;
        }
        ViewGroup.LayoutParams layoutParams = bottomView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iM22274s0;
        } else {
            layoutParams = null;
        }
        bottomView.setLayoutParams(layoutParams);
        return true;
    }

    /* renamed from: w0 */
    public final int m22276w0() {
        return this.f18907M.getChildCount();
    }

    /* renamed from: x0 */
    public final List m22277x0(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof InterfaceC5532y) {
            arrayList.add(view);
            return arrayList;
        }
        if (view instanceof ViewGroup) {
            CollectionsKt.addAll(arrayList, SequencesKt.flattenSequenceOfIterable(SequencesKt.map(ViewGroupKt.m7411a((ViewGroup) view), new Function1() { // from class: com.aliexpress.aer.home.fusion.column.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HomeVerticalScrollView.m22257z0(this.f18927a, (View) obj);
                }
            })));
        }
        return arrayList;
    }

    /* renamed from: y0 */
    public final void m22278y0() {
        View bottomView = getBottomView();
        if (bottomView == null) {
            return;
        }
        this.f18904J = m22277x0(bottomView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeVerticalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f18900F = ScrollDirection.NONE;
        this.f18902H = true;
        this.f18904J = CollectionsKt.emptyList();
        this.f18905K = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Double.valueOf(HomeVerticalScrollView.m22221T0(this.f18941a));
            }
        });
        ConstraintLayout constraintLayout = new ConstraintLayout(context, attributeSet);
        constraintLayout.setId(10000);
        constraintLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f18907M = constraintLayout;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(constraintLayout);
    }
}
