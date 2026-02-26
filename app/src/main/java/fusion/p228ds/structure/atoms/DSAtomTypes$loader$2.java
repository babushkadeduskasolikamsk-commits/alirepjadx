package fusion.p228ds.structure.atoms;

import aa0.C0158b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p592rx.C21313d;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class DSAtomTypes$loader$2 extends FunctionReferenceImpl implements Function1<C21313d, C0158b> {
    public static final DSAtomTypes$loader$2 INSTANCE = new DSAtomTypes$loader$2();

    public DSAtomTypes$loader$2() {
        super(1, C0158b.class, "<init>", "<init>(Lcom/fusion/identifiers/atoms/base/AtomTypeId;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C0158b invoke(@NotNull C21313d p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new C0158b(p02);
    }
}
