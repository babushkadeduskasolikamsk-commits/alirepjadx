package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.datetime.internal.format.t */
/* loaded from: classes6.dex */
public abstract class AbstractC18649t {
    /* renamed from: a */
    public static final InterfaceC18648s m59919a(List predicates) {
        Intrinsics.checkNotNullParameter(predicates, "predicates");
        return predicates.isEmpty() ? C18651v.f54137a : predicates.size() == 1 ? (InterfaceC18648s) CollectionsKt.single(predicates) : new C18620i(predicates);
    }
}
