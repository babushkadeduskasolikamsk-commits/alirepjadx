package fusion.biz.structure;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p592rx.C21313d;
import q90.C20412j;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class BizAtomTypes$video$2 extends FunctionReferenceImpl implements Function1<C21313d, C20412j> {
    public static final BizAtomTypes$video$2 INSTANCE = new BizAtomTypes$video$2();

    public BizAtomTypes$video$2() {
        super(1, C20412j.class, "<init>", "<init>(Lcom/fusion/identifiers/atoms/base/AtomTypeId;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C20412j invoke(@NotNull C21313d p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new C20412j(p02);
    }
}
