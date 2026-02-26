package fusion.biz.structure;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p592rx.C21313d;
import q90.C20405c;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class BizAtomTypes$htmlText$2 extends FunctionReferenceImpl implements Function1<C21313d, C20405c> {
    public static final BizAtomTypes$htmlText$2 INSTANCE = new BizAtomTypes$htmlText$2();

    public BizAtomTypes$htmlText$2() {
        super(1, C20405c.class, "<init>", "<init>(Lcom/fusion/identifiers/atoms/base/AtomTypeId;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C20405c invoke(@NotNull C21313d p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new C20405c(p02);
    }
}
