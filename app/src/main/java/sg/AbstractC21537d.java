package sg;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p554rg.C20814f;

/* renamed from: sg.d */
/* loaded from: classes.dex */
public abstract class AbstractC21537d {
    /* renamed from: a */
    public static final List m69133a(InterfaceC21534a interfaceC21534a) {
        Intrinsics.checkNotNullParameter(interfaceC21534a, "<this>");
        return new C20814f(CollectionsKt.emptyList(), CollectionsKt.emptyList()).m66661a();
    }

    /* renamed from: b */
    public static final List m69134b(InterfaceC21534a interfaceC21534a, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(interfaceC21534a, "<this>");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        C20814f c20814f = new C20814f(InterfaceC21534a.f63825b.m69126a(), CollectionsKt.emptyList());
        builderAction.invoke(c20814f);
        return c20814f.m66661a();
    }
}
