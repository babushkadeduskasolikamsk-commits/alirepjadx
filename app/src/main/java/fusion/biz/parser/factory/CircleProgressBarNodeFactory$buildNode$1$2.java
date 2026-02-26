package fusion.biz.parser.factory;

import com.fusion.parser.atom.standard.ViewNodeFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class CircleProgressBarNodeFactory$buildNode$1$2 extends FunctionReferenceImpl implements Function1<Object, Long> {
    public CircleProgressBarNodeFactory$buildNode$1$2(Object obj) {
        super(1, obj, ViewNodeFactory.C8855a.class, "color", "color(Ljava/lang/Object;)Ljava/lang/Long;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Long invoke(@Nullable Object obj) {
        return ((ViewNodeFactory.C8855a) this.receiver).m33477a(obj);
    }
}
