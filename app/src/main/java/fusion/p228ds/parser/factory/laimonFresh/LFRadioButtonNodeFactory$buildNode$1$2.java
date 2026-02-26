package fusion.p228ds.parser.factory.laimonFresh;

import com.fusion.nodes.standard.TextValue;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class LFRadioButtonNodeFactory$buildNode$1$2 extends FunctionReferenceImpl implements Function1<Object, TextValue> {
    public LFRadioButtonNodeFactory$buildNode$1$2(Object obj) {
        super(1, obj, TextValue.C8836a.class, "parse", "parse(Ljava/lang/Object;)Lcom/fusion/nodes/standard/TextValue;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final TextValue invoke(@Nullable Object obj) {
        return ((TextValue.C8836a) this.receiver).m33275a(obj);
    }
}
