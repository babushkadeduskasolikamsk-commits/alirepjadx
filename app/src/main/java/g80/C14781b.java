package g80;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import l70.InterfaceC18884a;
import qa0.AbstractC20435t;
import qa0.InterfaceC20438w;
import va0.AbstractC22465t;
import va0.C22449d;

/* renamed from: g80.b */
/* loaded from: classes4.dex */
public final class C14781b implements InterfaceC18884a {

    /* renamed from: a */
    public final InterfaceC20438w f43697a = AbstractC22465t.m71739b(null, new Function1() { // from class: g80.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C14781b.m51942c((C22449d) obj);
        }
    }, 1, null);

    /* renamed from: c */
    public static final Unit m51942c(C22449d Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m71675e(true);
        return Unit.INSTANCE;
    }

    @Override // l70.InterfaceC18884a
    /* renamed from: a */
    public Object mo51943a(String string, KType kType) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(kType, "kType");
        InterfaceC20438w interfaceC20438w = this.f43697a;
        return interfaceC20438w.mo65389c(AbstractC20435t.m65372c(interfaceC20438w.mo65355a(), kType), string);
    }
}
