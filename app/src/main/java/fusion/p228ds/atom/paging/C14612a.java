package fusion.p228ds.atom.paging;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import p310iw.C16874b;

/* renamed from: fusion.ds.atom.paging.a */
/* loaded from: classes3.dex */
public final class C14612a extends RecyclerView.AbstractC2575q {

    /* renamed from: a */
    public C16874b f43170a;

    public C14612a(C16874b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f43170a = state;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
    /* renamed from: b */
    public void mo11996b(RecyclerView recyclerView, int i11, int i12) {
        int iFindFirstVisibleItemPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) < 0 || iFindFirstVisibleItemPosition == this.f43170a.m55868c()) {
            return;
        }
        this.f43170a.m55871f(iFindFirstVisibleItemPosition);
    }

    /* renamed from: c */
    public final void m51357c(C16874b c16874b) {
        Intrinsics.checkNotNullParameter(c16874b, "<set-?>");
        this.f43170a = c16874b;
    }
}
