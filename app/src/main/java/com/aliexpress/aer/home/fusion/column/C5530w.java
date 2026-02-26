package com.aliexpress.aer.home.fusion.column;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import l90.C18898b;

/* renamed from: com.aliexpress.aer.home.fusion.column.w */
/* loaded from: classes.dex */
public final class C5530w implements NestedScrollView.InterfaceC1716c {

    /* renamed from: a */
    public final C18898b f18943a;

    /* renamed from: b */
    public int f18944b;

    public C5530w(C18898b node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.f18943a = node;
    }

    @Override // androidx.core.widget.NestedScrollView.InterfaceC1716c
    /* renamed from: a */
    public void mo1329a(NestedScrollView v11, int i11, int i12, int i13, int i14) {
        int position;
        Intrinsics.checkNotNullParameter(v11, "v");
        RecyclerView recyclerViewM22305b = m22305b(v11, i12);
        if (recyclerViewM22305b == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerViewM22305b.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int childCount = linearLayoutManager.getChildCount();
        int i15 = 0;
        while (true) {
            if (i15 >= childCount) {
                position = -1;
                break;
            }
            View childAt = linearLayoutManager.getChildAt(i15);
            if (childAt != null) {
                IntRange intRange = new IntRange(childAt.getTop(), childAt.getBottom());
                int first = intRange.getFirst();
                if (i12 <= intRange.getLast() && first <= i12) {
                    position = linearLayoutManager.getPosition(childAt);
                    break;
                }
            }
            i15++;
        }
        if (position >= 0 && position != this.f18944b) {
            this.f18943a.m60750C(position);
            this.f18944b = position;
        }
    }

    /* renamed from: b */
    public final RecyclerView m22305b(NestedScrollView nestedScrollView, int i11) {
        Object objFirst = SequencesKt.first(ViewGroupKt.m7411a(nestedScrollView));
        Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type android.view.ViewGroup");
        Iterator it = ViewGroupKt.m7411a((ViewGroup) objFirst).iterator();
        while (it.hasNext()) {
            IntRange intRange = new IntRange(((View) it.next()).getTop(), (r1.getTop() + r1.getHeight()) - 1);
            int first = intRange.getFirst();
            if (i11 <= intRange.getLast() && first <= i11) {
                return m22306c(nestedScrollView);
            }
        }
        return null;
    }

    /* renamed from: c */
    public final RecyclerView m22306c(View view) {
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        Iterator it = ViewGroupKt.m7411a((ViewGroup) view).iterator();
        while (it.hasNext()) {
            RecyclerView recyclerViewM22306c = m22306c((View) it.next());
            if (recyclerViewM22306c != null) {
                return recyclerViewM22306c;
            }
        }
        return null;
    }
}
