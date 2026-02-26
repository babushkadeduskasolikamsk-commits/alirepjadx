package fusion.biz.atoms.lazylist;

import android.content.Context;
import com.fusion.engine.FusionView;
import com.fusion.engine.atom.lazylist.BaseLazyColumn;
import com.fusion.engine.atom.lazylist.InterfaceC8616f;
import com.fusion.nodes.standard.C8843f;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.biz.atoms.lazylist.a */
/* loaded from: classes3.dex */
public final class C14549a extends BaseLazyColumn {

    /* renamed from: d */
    public static final C14549a f42952d = new C14549a();

    @Override // com.fusion.engine.atom.lazylist.BaseLazyColumn, com.fusion.engine.atom.lazylist.LazyList
    /* renamed from: n0 */
    public InterfaceC8616f mo32613Y(FusionView fusionView, C8843f node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return m32620q0(new NestedVerticalRecyclerView(context), fusionView, node);
    }
}
