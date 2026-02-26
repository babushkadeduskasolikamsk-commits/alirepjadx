package fusion.p228ds.parser.factory.old;

import fusion.p228ds.parser.node.old.CheckboxNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class CheckboxNodeFactory$buildNode$1$1 extends FunctionReferenceImpl implements Function1<Object, CheckboxNode.IsChecked> {
    public CheckboxNodeFactory$buildNode$1$1(Object obj) {
        super(1, obj, CheckboxNode.IsChecked.Companion.class, "parse", "parse(Ljava/lang/Object;)Lfusion/ds/parser/node/old/CheckboxNode$IsChecked;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final CheckboxNode.IsChecked invoke(@Nullable Object obj) {
        return ((CheckboxNode.IsChecked.Companion) this.receiver).m51476a(obj);
    }
}
