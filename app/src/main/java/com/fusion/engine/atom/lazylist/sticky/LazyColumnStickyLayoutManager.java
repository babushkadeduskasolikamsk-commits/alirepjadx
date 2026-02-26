package com.fusion.engine.atom.lazylist.sticky;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroupPO;
import com.fusion.AbstractC8777i;
import com.fusion.engine.atom.lazylist.LazyListLayoutManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import tw.C21947a;
import tw.C21948b;
import tw.C21949c;
import tw.C21950d;
import tw.C21951e;

@Metadata(m57990d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\rR\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00162\n\u0010\u000e\u001a\u00060\rR\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0016H\u0000¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010<\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010&R\u0014\u0010=\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0018\u0010@\u001a\u00020\u0016*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0018\u0010B\u001a\u00020\u0016*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bA\u0010?R\u0018\u0010D\u001a\u00020\u0016*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010?R\u0018\u0010G\u001a\u00020\b*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, m57991d2 = {"Lcom/fusion/engine/atom/lazylist/sticky/LazyColumnStickyLayoutManager;", "Lcom/fusion/engine/atom/lazylist/LazyListLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/content/Context;", "context", "Ltw/c;", "adapter", "", "isAutoMeasureEnabled", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/content/Context;Ltw/c;Z)V", "()Z", "Landroidx/recyclerview/widget/RecyclerView$s;", "recycler", "Landroidx/recyclerview/widget/RecyclerView$w;", "state", "", "onLayoutChildren", "(Landroidx/recyclerview/widget/RecyclerView$s;Landroidx/recyclerview/widget/RecyclerView$w;)V", "d0", "(Landroidx/recyclerview/widget/RecyclerView$w;)V", "", "position", "scrollToPosition", "(I)V", "offset", "scrollToPositionWithOffset", "(II)V", "b0", "(I)Z", ExperimentGroupPO.TYPE_REDIRECT_EXPERIMENT, "scrollVerticallyBy", "(ILandroidx/recyclerview/widget/RecyclerView$s;Landroidx/recyclerview/widget/RecyclerView$w;)I", "Landroid/view/View;", "V", "(I)Landroid/view/View;", "X", "()I", "e", "Ltw/c;", "f", "Z", "Ltw/b;", "g", "Ltw/b;", "headerHeightHelper", "Ltw/a;", "h", "Ltw/a;", "firstVisibleNonStickyPositionHolder", "Ltw/d;", "i", "Ltw/d;", "layoutHelper", "Ltw/e;", "j", "Ltw/e;", "scrollHelper", "W", "firstNonStickyPosition", "lastNonStickyPosition", "a0", "(Landroid/view/View;)I", "topDecorated", "U", "bottomDecorated", "Y", "heightDecorated", "c0", "(Landroid/view/View;)Z", "isStickyTag", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class LazyColumnStickyLayoutManager extends LazyListLayoutManager {

    /* renamed from: e, reason: from kotlin metadata */
    public final C21949c adapter;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean isAutoMeasureEnabled;

    /* renamed from: g, reason: from kotlin metadata */
    public final C21948b headerHeightHelper;

    /* renamed from: h, reason: from kotlin metadata */
    public final C21947a firstVisibleNonStickyPositionHolder;

    /* renamed from: i, reason: from kotlin metadata */
    public final C21950d layoutHelper;

    /* renamed from: j, reason: from kotlin metadata */
    public final C21951e scrollHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyColumnStickyLayoutManager(RecyclerView recyclerView, Context context, C21949c adapter, boolean z11) {
        super(recyclerView, context, 1, false, false, 16, null);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
        this.isAutoMeasureEnabled = z11;
        C21948b c21948b = new C21948b(this);
        this.headerHeightHelper = c21948b;
        C21947a c21947a = new C21947a(this);
        this.firstVisibleNonStickyPositionHolder = c21947a;
        this.layoutHelper = new C21950d(this, c21948b, c21947a);
        this.scrollHelper = new C21951e(this, c21948b, c21947a);
    }

    /* renamed from: U */
    public final int m32685U(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return getDecoratedBottom(view);
    }

    /* renamed from: V */
    public final View m32686V(int position) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.checkNotNullExpressionValue(childAt, "requireNotNull(...)");
            if (getPosition(childAt) == position) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: W */
    public final int m32687W() {
        return this.adapter.m70088Y();
    }

    /* renamed from: X */
    public final int m32688X() {
        return this.firstVisibleNonStickyPositionHolder.m70080a();
    }

    /* renamed from: Y */
    public final int m32689Y(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return getDecoratedBottom(view) - getDecoratedTop(view);
    }

    /* renamed from: Z */
    public final int m32690Z() {
        return this.adapter.m70090a0();
    }

    /* renamed from: a0 */
    public final int m32691a0(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return getDecoratedTop(view);
    }

    /* renamed from: b0 */
    public final boolean m32692b0(int position) {
        return this.adapter.m70091b0(position);
    }

    /* renamed from: c0 */
    public final boolean m32693c0(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(AbstractC8777i.f27125c);
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) tag).booleanValue();
    }

    /* renamed from: d0 */
    public final void m32694d0(RecyclerView.C2581w state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.m12077f()) {
            return;
        }
        this.adapter.m70092c0();
    }

    @Override // com.fusion.engine.atom.lazylist.LazyListLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: isAutoMeasureEnabled, reason: from getter */
    public boolean getIsAutoMeasureEnabled() {
        return this.isAutoMeasureEnabled;
    }

    @Override // com.fusion.engine.atom.lazylist.LazyListLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.C2577s recycler, RecyclerView.C2581w state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        this.layoutHelper.m70099f(recycler, state);
    }

    @Override // com.fusion.engine.atom.lazylist.LazyListLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int position) {
        this.layoutHelper.m70106n(position);
        this.layoutHelper.m70105m(Integer.MIN_VALUE);
        super.scrollToPosition(position);
    }

    @Override // com.fusion.engine.atom.lazylist.LazyListLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int position, int offset) {
        this.layoutHelper.m70106n(position);
        this.layoutHelper.m70105m(offset);
        super.scrollToPositionWithOffset(position, offset);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int dy2, RecyclerView.C2577s recycler, RecyclerView.C2581w state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        return this.scrollHelper.m70119m(dy2, recycler, state);
    }
}
