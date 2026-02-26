package fusion.p228ds.parser.factory.old;

import fusion.p228ds.structure.atoms.ShimmerShape;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class ShimmerNodeFactory$buildNode$1 extends FunctionReferenceImpl implements Function1<Object, ShimmerShape> {
    public static final ShimmerNodeFactory$buildNode$1 INSTANCE = new ShimmerNodeFactory$buildNode$1();

    public ShimmerNodeFactory$buildNode$1() {
        super(1, AbstractC14620a.class, "shape", "shape(Ljava/lang/Object;)Lfusion/ds/structure/atoms/ShimmerShape;", 1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final ShimmerShape invoke(@Nullable Object obj) {
        return AbstractC14620a.m51430a(obj);
    }
}
