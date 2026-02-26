package fusion.p228ds.parser.factory.old;

import fusion.p228ds.structure.atoms.ShimmerShape;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.ds.parser.factory.old.a */
/* loaded from: classes3.dex */
public abstract class AbstractC14620a {
    /* renamed from: a */
    public static final ShimmerShape m51430a(Object obj) {
        ShimmerShape shimmerShape = ShimmerShape.Circle;
        if (Intrinsics.areEqual(obj, Long.valueOf(shimmerShape.getValue()))) {
            return shimmerShape;
        }
        ShimmerShape shimmerShape2 = ShimmerShape.Parent;
        return Intrinsics.areEqual(obj, Long.valueOf(shimmerShape2.getValue())) ? shimmerShape2 : ShimmerShape.Block;
    }
}
