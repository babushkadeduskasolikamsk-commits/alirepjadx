package p044bx;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.engine.atom.lazylist.LazyListAdapter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: bx.a */
/* loaded from: classes.dex */
public final class C3459a extends RecyclerView.AbstractC2570l {

    /* renamed from: a */
    public int f12057a;

    /* renamed from: b */
    public int f12058b;

    public /* synthetic */ C3459a(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12);
    }

    /* renamed from: k */
    public static /* synthetic */ void m15355k(C3459a c3459a, RecyclerView recyclerView, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        c3459a.m15356j(recyclerView, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
    /* renamed from: e */
    public void mo11979e(Rect outRect, View view, RecyclerView parent, RecyclerView.C2581w state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int iM11842m0 = parent.m11842m0(view);
        LazyListAdapter.CellWrapperLayout cellWrapperLayout = (LazyListAdapter.CellWrapperLayout) view;
        if (iM11842m0 == 0 || !cellWrapperLayout.m32662f()) {
            outRect.setEmpty();
        } else {
            outRect.set(this.f12058b, this.f12057a, 0, 0);
        }
    }

    /* renamed from: j */
    public final void m15356j(RecyclerView view, int i11, int i12) {
        boolean z11;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean z12 = true;
        if (this.f12057a != i11) {
            this.f12057a = i11;
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f12058b != i12) {
            this.f12058b = i12;
        } else {
            z12 = z11;
        }
        if (z12) {
            view.m11760C0();
        }
    }

    public C3459a(int i11, int i12) {
        this.f12057a = i11;
        this.f12058b = i12;
    }
}
