package fusion.p228ds.parser.factory.old;

import fusion.p228ds.parser.node.old.RadioButtonNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class RadioButtonNodeFactory$buildNode$1$1 extends FunctionReferenceImpl implements Function1<Object, RadioButtonNode.IsChecked> {
    public RadioButtonNodeFactory$buildNode$1$1(Object obj) {
        super(1, obj, RadioButtonNode.IsChecked.Companion.class, "parse", "parse(Ljava/lang/Object;)Lfusion/ds/parser/node/old/RadioButtonNode$IsChecked;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final RadioButtonNode.IsChecked invoke(@Nullable Object obj) {
        return ((RadioButtonNode.IsChecked.Companion) this.receiver).m51501a(obj);
    }
}
