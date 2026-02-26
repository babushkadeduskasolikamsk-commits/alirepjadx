package fusion.p228ds.parser.factory.laimonFresh;

import fusion.p228ds.parser.node.laimonFresh.LFCheckboxNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class LFCheckboxNodeFactory$buildNode$1$6 extends FunctionReferenceImpl implements Function1<Object, LFCheckboxNode.IsChecked> {
    public LFCheckboxNodeFactory$buildNode$1$6(Object obj) {
        super(1, obj, LFCheckboxNode.IsChecked.Companion.class, "parse", "parse(Ljava/lang/Object;)Lfusion/ds/parser/node/laimonFresh/LFCheckboxNode$IsChecked;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final LFCheckboxNode.IsChecked invoke(@Nullable Object obj) {
        return ((LFCheckboxNode.IsChecked.Companion) this.receiver).m51438a(obj);
    }
}
