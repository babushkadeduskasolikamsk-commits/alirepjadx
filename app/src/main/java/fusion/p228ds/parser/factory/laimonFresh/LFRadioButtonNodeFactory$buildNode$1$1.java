package fusion.p228ds.parser.factory.laimonFresh;

import fusion.p228ds.parser.node.laimonFresh.LFRadioButtonNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class LFRadioButtonNodeFactory$buildNode$1$1 extends FunctionReferenceImpl implements Function1<Object, LFRadioButtonNode.IsChecked> {
    public LFRadioButtonNodeFactory$buildNode$1$1(Object obj) {
        super(1, obj, LFRadioButtonNode.IsChecked.Companion.class, "parse", "parse(Ljava/lang/Object;)Lfusion/ds/parser/node/laimonFresh/LFRadioButtonNode$IsChecked;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final LFRadioButtonNode.IsChecked invoke(@Nullable Object obj) {
        return ((LFRadioButtonNode.IsChecked.Companion) this.receiver).m51461a(obj);
    }
}
