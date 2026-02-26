package fusion.p228ds.parser.factory.old;

import fusion.p228ds.parser.node.old.SwitchNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class SwitchNodeFactory$buildNode$1$4 extends FunctionReferenceImpl implements Function1<Object, List<? extends SwitchNode.StatePalette>> {
    public SwitchNodeFactory$buildNode$1$4(Object obj) {
        super(1, obj, SwitchNode.StatePalette.Companion.class, "parse", "parse$ds_fusion_release(Ljava/lang/Object;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final List<? extends SwitchNode.StatePalette> invoke(@Nullable Object obj) {
        return ((SwitchNode.StatePalette.Companion) this.receiver).m51519b(obj);
    }
}
