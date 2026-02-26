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

/* renamed from: com.aliexpress.aer.home.fusion.column.x */
/* loaded from: classes4.dex */
public final class C5531x implements NestedScrollView.InterfaceC1716c {

    /* renamed from: a */
    public final C18898b f18945a;

    /* renamed from: b */
    public int f18946b;

    public C5531x(C18898b node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.f18945a = node;
    }

    /* renamed from: b */
    private final RecyclerView m22307b(NestedScrollView nestedScrollView, int i11) {
        Object objFirst = SequencesKt.first(ViewGroupKt.m7411a(nestedScrollView));
        Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type android.view.ViewGroup");
        Iterator it = ViewGroupKt.m7411a((ViewGroup) objFirst).iterator();
        while (it.hasNext()) {
            IntRange intRange = new IntRange(((View) it.next()).getTop(), (r1.getTop() + r1.getHeight()) - 1);
            int first = intRange.getFirst();
            if (i11 <= intRange.getLast() && first <= i11) {
                return m22308c(nestedScrollView);
            }
        }
        return null;
    }

    /* renamed from: c */
    private final RecyclerView m22308c(View view) {
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        Iterator it = ViewGroupKt.m7411a((ViewGroup) view).iterator();
        while (it.hasNext()) {
            RecyclerView recyclerViewM22308c = m22308c((View) it.next());
            if (recyclerViewM22308c != null) {
                return recyclerViewM22308c;
            }
        }
        return null;
    }

    @Override // androidx.core.widget.NestedScrollView.InterfaceC1716c
    /* renamed from: a */
    public void mo1329a(NestedScrollView v11, int i11, int i12, int i13, int i14) {
        int position;
        Intrinsics.checkNotNullParameter(v11, "v");
        int height = i12 + v11.getHeight();
        RecyclerView recyclerViewM22307b = m22307b(v11, height);
        if (recyclerViewM22307b == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerViewM22307b.getLayoutManager();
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
                if (height <= intRange.getLast() && first <= height) {
                    position = linearLayoutManager.getPosition(childAt);
                    break;
                }
            }
            i15++;
        }
        if (position >= 0 && position != this.f18946b) {
            this.f18945a.m60750C(position);
            this.f18946b = position;
        }
    }
}
