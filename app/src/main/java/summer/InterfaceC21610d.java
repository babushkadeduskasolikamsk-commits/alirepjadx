package summer;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: summer.d */
/* loaded from: classes6.dex */
public interface InterfaceC21610d {

    /* renamed from: summer.d$a */
    public static final class a {
        /* renamed from: a */
        public static C21609c m69333a(InterfaceC21610d interfaceC21610d, Function1 onSet) {
            Intrinsics.checkNotNullParameter(onSet, "onSet");
            return new C21609c(onSet);
        }

        /* renamed from: b */
        public static DidSetNotNull m69334b(InterfaceC21610d interfaceC21610d, Function1 onSet) {
            Intrinsics.checkNotNullParameter(onSet, "onSet");
            return new DidSetNotNull(onSet);
        }
    }
}
