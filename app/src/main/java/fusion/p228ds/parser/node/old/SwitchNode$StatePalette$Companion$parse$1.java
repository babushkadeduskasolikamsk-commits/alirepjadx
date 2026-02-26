package fusion.p228ds.parser.node.old;

import fusion.p228ds.parser.node.old.SwitchNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class SwitchNode$StatePalette$Companion$parse$1 extends FunctionReferenceImpl implements Function2<Long, Map<?, ?>, SwitchNode.StatePalette> {
    public SwitchNode$StatePalette$Companion$parse$1(Object obj) {
        super(2, obj, SwitchNode.StatePalette.Companion.class, "parseStatePalette", "parseStatePalette(JLjava/util/Map;)Lfusion/ds/parser/node/old/SwitchNode$StatePalette;", 0);
    }

    @NotNull
    public final SwitchNode.StatePalette invoke(long j11, @NotNull Map<?, ?> p12) {
        Intrinsics.checkNotNullParameter(p12, "p1");
        return ((SwitchNode.StatePalette.Companion) this.receiver).m51520c(j11, p12);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ SwitchNode.StatePalette invoke(Long l11, Map<?, ?> map) {
        return invoke(l11.longValue(), map);
    }
}
