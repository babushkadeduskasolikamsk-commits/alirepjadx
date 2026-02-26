package com.fusion.engine.atom.lazylist;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.nodes.standard.C8846i;
import com.fusion.nodes.standard.C8847j;
import com.fusion.nodes.standard.LazyListNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.atom.lazylist.h */
/* loaded from: classes.dex */
public final class C8618h extends RecyclerView.AbstractC2575q {

    /* renamed from: a */
    public final LazyListNode f26742a;

    /* renamed from: b */
    public Integer f26743b;

    public C8618h(LazyListNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.f26742a = node;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
    /* renamed from: b */
    public void mo11996b(RecyclerView recyclerView, int i11, int i12) {
        int iFindFirstVisibleItemPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) < 0) {
            return;
        }
        Integer num = this.f26743b;
        if (num != null && iFindFirstVisibleItemPosition == num.intValue()) {
            return;
        }
        C8847j c8847jM33332p = ((C8846i) this.f26742a.mo33216H().getValue()).m33332p(iFindFirstVisibleItemPosition);
        this.f26742a.m33213E(iFindFirstVisibleItemPosition, c8847jM33332p != null ? c8847jM33332p.m33344j() : null);
        this.f26743b = Integer.valueOf(iFindFirstVisibleItemPosition);
    }
}
