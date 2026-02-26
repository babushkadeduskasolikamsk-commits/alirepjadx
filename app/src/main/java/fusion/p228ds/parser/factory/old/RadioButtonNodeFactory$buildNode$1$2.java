package fusion.p228ds.parser.factory.old;

import fusion.p228ds.parser.node.old.RadioButtonNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class RadioButtonNodeFactory$buildNode$1$2 extends FunctionReferenceImpl implements Function1<Object, List<? extends RadioButtonNode.C14631a>> {
    public RadioButtonNodeFactory$buildNode$1$2(Object obj) {
        super(1, obj, RadioButtonNode.C14631a.a.class, "parse", "parse$ds_fusion_release(Ljava/lang/Object;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final List<? extends RadioButtonNode.C14631a> invoke(@Nullable Object obj) {
        return ((RadioButtonNode.C14631a.a) this.receiver).m51507a(obj);
    }
}
