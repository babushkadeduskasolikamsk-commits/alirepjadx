package me0;

import com.fusion.functions.FusionFunction;
import com.fusion.nodes.InterfaceC8820b;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;

/* renamed from: me0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC19105a {
    /* renamed from: a */
    public static final String m61438a(List list, int i11) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Object orNull = CollectionsKt.getOrNull(list, i11);
        InterfaceC8820b.b.l lVar = orNull instanceof InterfaceC8820b.b.l ? (InterfaceC8820b.b.l) orNull : null;
        if (lVar != null) {
            return lVar.getValue();
        }
        return null;
    }

    /* renamed from: b */
    public static final FusionFunction m61439b(List list, int i11) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Object orNull = CollectionsKt.getOrNull(list, i11);
        InterfaceC8820b.c cVar = orNull instanceof InterfaceC8820b.c ? (InterfaceC8820b.c) orNull : null;
        if (cVar != null) {
            return cVar.m33194d();
        }
        return null;
    }

    /* renamed from: c */
    public static final boolean m61440c(FusionFunction fusionFunction) {
        return Intrinsics.areEqual(fusionFunction != null ? fusionFunction.getId() : null, C22295a.f66207d.m71028T());
    }

    /* renamed from: d */
    public static final boolean m61441d(InterfaceC8820b.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return ArraysKt.contains(C22295a.f66207d.m70988C1(), cVar.m33194d().getId());
    }
}
