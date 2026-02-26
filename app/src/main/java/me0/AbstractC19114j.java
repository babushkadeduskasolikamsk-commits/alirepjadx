package me0;

import com.fusion.functions.FusionFunction;
import com.fusion.nodes.InterfaceC8820b;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: me0.j */
/* loaded from: classes3.dex */
public abstract class AbstractC19114j {
    /* renamed from: a */
    public static final InterfaceC8820b.c m61446a(InterfaceC8820b.c original, FusionFunction replacement, String... path) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        Intrinsics.checkNotNullParameter(path, "path");
        FusionFunction fusionFunctionM33194d = original.m33194d();
        if (!AbstractC19105a.m61441d(original)) {
            return null;
        }
        int i11 = 0;
        if (!AbstractC19105a.m61440c(AbstractC19105a.m61439b(original.m33193c(), 0))) {
            return null;
        }
        int length = path.length;
        while (i11 < length) {
            String str = path[i11];
            i11++;
            if (!Intrinsics.areEqual(AbstractC19105a.m61438a(original.m33193c(), i11), str)) {
                return null;
            }
        }
        return new InterfaceC8820b.c(fusionFunctionM33194d, CollectionsKt.plus((Collection) CollectionsKt.listOf(new InterfaceC8820b.c(replacement, InterfaceC8820b.f27347a.m33179a())), (Iterable) CollectionsKt.drop(original.m33193c(), path.length + 1)));
    }

    /* renamed from: b */
    public static final InterfaceC8820b.c m61447b(InterfaceC8820b.c original, String name, FusionFunction replacement) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        return m61446a(original, replacement, name);
    }
}
