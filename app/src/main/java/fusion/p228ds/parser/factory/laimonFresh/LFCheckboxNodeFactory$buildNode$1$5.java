package fusion.p228ds.parser.factory.laimonFresh;

import fusion.p228ds.parser.node.laimonFresh.LFCheckboxNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class LFCheckboxNodeFactory$buildNode$1$5 extends FunctionReferenceImpl implements Function1<Object, List<? extends LFCheckboxNode.C14622a>> {
    public LFCheckboxNodeFactory$buildNode$1$5(Object obj) {
        super(1, obj, LFCheckboxNode.C14622a.a.class, "parse", "parse$ds_fusion_release(Ljava/lang/Object;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final List<? extends LFCheckboxNode.C14622a> invoke(@Nullable Object obj) {
        return ((LFCheckboxNode.C14622a.a) this.receiver).m51448a(obj);
    }
}
