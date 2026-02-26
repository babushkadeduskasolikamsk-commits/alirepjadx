package fusion.p228ds.parser.factory.old;

import com.fusion.FusionContext;
import com.fusion.nodes.FusionScope;
import fusion.p228ds.parser.node.old.PagingRowNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class PagingRowNodeFactory$buildNode$1$6 extends FunctionReferenceImpl implements Function2<FusionContext, FusionScope, PagingRowNode.PagingIndicatorAttributes> {
    public PagingRowNodeFactory$buildNode$1$6(Object obj) {
        super(2, obj, PagingRowNodeFactory.class, "pagingIndicatorAttributes", "pagingIndicatorAttributes(Lcom/fusion/FusionContext;Lcom/fusion/nodes/FusionScope;)Lfusion/ds/parser/node/old/PagingRowNode$PagingIndicatorAttributes;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    @NotNull
    public final PagingRowNode.PagingIndicatorAttributes invoke(@NotNull FusionContext p02, @Nullable FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return ((PagingRowNodeFactory) this.receiver).m51422V(p02, fusionScope);
    }
}
