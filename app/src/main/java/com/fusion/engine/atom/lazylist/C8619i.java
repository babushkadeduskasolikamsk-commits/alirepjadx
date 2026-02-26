package com.fusion.engine.atom.lazylist;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.nodes.standard.C8846i;
import com.fusion.nodes.standard.C8847j;
import com.fusion.nodes.standard.LazyListNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.atom.lazylist.i */
/* loaded from: classes4.dex */
public final class C8619i extends RecyclerView.AbstractC2575q {

    /* renamed from: a */
    public final LazyListNode f26744a;

    /* renamed from: b */
    public Integer f26745b;

    public C8619i(LazyListNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.f26744a = node;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
    /* renamed from: b */
    public void mo11996b(RecyclerView recyclerView, int i11, int i12) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            Integer num = this.f26745b;
            if (num != null && iFindLastVisibleItemPosition == num.intValue()) {
                return;
            }
            C8847j c8847jM33332p = ((C8846i) this.f26744a.mo33216H().getValue()).m33332p(iFindLastVisibleItemPosition);
            this.f26744a.m33214F(iFindLastVisibleItemPosition, c8847jM33332p != null ? c8847jM33332p.m33344j() : null);
            this.f26745b = Integer.valueOf(iFindLastVisibleItemPosition);
        }
    }
}
