package m60;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: m60.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19043a extends AbstractC19044b {
    /* renamed from: d */
    public abstract boolean mo61051d(Object obj, List list, int i11);

    @Override // m60.AbstractC19044b
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean mo61049a(List items, int i11) {
        Intrinsics.checkNotNullParameter(items, "items");
        return mo61051d(items.get(i11), items, i11);
    }

    /* renamed from: f */
    public abstract void mo61053f(Object obj, RecyclerView.AbstractC2584z abstractC2584z, List list);

    @Override // m60.AbstractC19044b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo61050b(List items, int i11, RecyclerView.AbstractC2584z holder, List payloads) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        mo61053f(items.get(i11), holder, payloads);
    }
}
