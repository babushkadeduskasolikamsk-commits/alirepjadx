package va0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: va0.t */
/* loaded from: classes3.dex */
public abstract class AbstractC22465t {
    /* renamed from: a */
    public static final AbstractC22443a m71738a(AbstractC22443a from, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        C22449d c22449d = new C22449d(from);
        builderAction.invoke(c22449d);
        return new C22464s(c22449d.m71671a(), c22449d.m71672b());
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC22443a m71739b(AbstractC22443a abstractC22443a, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            abstractC22443a = AbstractC22443a.f66721d;
        }
        return m71738a(abstractC22443a, function1);
    }
}
