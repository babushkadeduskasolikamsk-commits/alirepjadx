package y70;

import androidx.recyclerview.widget.AbstractC2616w;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: y70.b */
/* loaded from: classes4.dex */
public abstract class AbstractC23152b {
    /* renamed from: a */
    public static final void m73311a(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        AbstractC2616w abstractC2616w = itemAnimator instanceof AbstractC2616w ? (AbstractC2616w) itemAnimator : null;
        if (abstractC2616w != null) {
            abstractC2616w.m12502Q(false);
        }
    }
}
