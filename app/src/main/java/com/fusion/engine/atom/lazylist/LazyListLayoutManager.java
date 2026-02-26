package com.fusion.engine.atom.lazylist;

import android.content.Context;
import android.graphics.PointF;
import androidx.recyclerview.widget.C2606m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0016\u0018\u00002\u00020\u0001:\u0001#B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\rJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\u00112\n\u0010\u0018\u001a\u00060\u0017R\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\rJ\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010(\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010&\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010&¨\u0006-"}, m57991d2 = {"Lcom/fusion/engine/atom/lazylist/LazyListLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/content/Context;", "context", "", "orientation", "", "reverseLayout", "isAutoMeasureEnabled", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/content/Context;IZZ)V", "()Z", "Landroidx/recyclerview/widget/RecyclerView$w;", "state", "position", "", "smoothScrollToPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$w;I)V", "offset", "T", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Landroidx/recyclerview/widget/RecyclerView$s;", "recycler", "onLayoutChildren", "(Landroidx/recyclerview/widget/RecyclerView$s;Landroidx/recyclerview/widget/RecyclerView$w;)V", "onLayoutCompleted", "(Landroidx/recyclerview/widget/RecyclerView$w;)V", "scrollToPosition", "(I)V", "scrollToPositionWithOffset", "(II)V", "canScrollVertically", "canScrollHorizontally", "a", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Z", "c", "isScrollEnabled", "S", "(Z)V", "d", "isLayoutInProgress", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public class LazyListLayoutManager extends LinearLayoutManager {

    /* renamed from: a, reason: from kotlin metadata */
    public final RecyclerView recyclerView;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isAutoMeasureEnabled;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isScrollEnabled;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isLayoutInProgress;

    public /* synthetic */ LazyListLayoutManager(RecyclerView recyclerView, Context context, int i11, boolean z11, boolean z12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(recyclerView, context, i11, z11, (i12 & 16) != 0 ? false : z12);
    }

    /* renamed from: S */
    public final void m32669S(boolean z11) {
        this.isScrollEnabled = z11;
    }

    /* renamed from: T */
    public final void m32670T(RecyclerView recyclerView, int position, int offset) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C8610a c8610a = new C8610a(recyclerView.getContext(), offset);
        c8610a.m12064p(position);
        startSmoothScroll(c8610a);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.isScrollEnabled && super.canScrollHorizontally();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.isScrollEnabled && super.canScrollVertically();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: isAutoMeasureEnabled, reason: from getter */
    public boolean getIsAutoMeasureEnabled() {
        return this.isAutoMeasureEnabled;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.C2577s recycler, RecyclerView.C2581w state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        if (!this.isLayoutInProgress) {
            this.isLayoutInProgress = true;
        }
        super.onLayoutChildren(recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.C2581w state) {
        super.onLayoutCompleted(state);
        this.isLayoutInProgress = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int position) {
        super.scrollToPosition(position);
        offsetChildrenVertical(0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int position, int offset) {
        super.scrollToPositionWithOffset(position, offset);
        if (offset == Integer.MIN_VALUE || offset == 0) {
            offsetChildrenVertical(0);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C2581w state, int position) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C8610a c8610a = new C8610a(this, recyclerView.getContext(), 0, 2, null);
        c8610a.m12064p(position);
        startSmoothScroll(c8610a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyListLayoutManager(RecyclerView recyclerView, Context context, int i11, boolean z11, boolean z12) {
        super(context, i11, z11);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.recyclerView = recyclerView;
        this.isAutoMeasureEnabled = z12;
        this.isScrollEnabled = true;
    }

    /* renamed from: com.fusion.engine.atom.lazylist.LazyListLayoutManager$a */
    public final class C8610a extends C2606m {

        /* renamed from: q */
        public final int f26734q;

        public C8610a(Context context, int i11) {
            super(context);
            this.f26734q = i11;
        }

        @Override // androidx.recyclerview.widget.C2606m
        /* renamed from: B */
        public int mo12419B() {
            return this.f26734q == 0 ? 0 : -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2580v
        /* renamed from: a */
        public PointF mo12049a(int i11) {
            return LazyListLayoutManager.this.computeScrollVectorForPosition(i11);
        }

        @Override // androidx.recyclerview.widget.C2606m
        /* renamed from: s */
        public int mo12421s(int i11, int i12, int i13, int i14, int i15) {
            int i16 = this.f26734q;
            if (i16 == 0 && i13 <= i11 && i12 <= i14) {
                return 0;
            }
            if (i15 == -1) {
                return (i13 - i11) - i16;
            }
            if (i15 != 0) {
                if (i15 == 1) {
                    return (i14 - i12) + i16;
                }
                throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            }
            int i17 = (i13 - i11) - i16;
            if (i17 > 0) {
                return i17;
            }
            int i18 = (i14 - i12) + i16;
            if (i18 < 0) {
                return i18;
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.C2606m
        /* renamed from: z */
        public int mo12428z() {
            return this.f26734q == 0 ? 0 : -1;
        }

        public /* synthetic */ C8610a(LazyListLayoutManager lazyListLayoutManager, Context context, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i12 & 2) != 0 ? 0 : i11);
        }
    }
}
