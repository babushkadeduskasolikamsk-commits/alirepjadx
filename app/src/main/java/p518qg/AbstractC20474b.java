package p518qg;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p518qg.InterfaceC20473a;
import p554rg.C20814f;

/* renamed from: qg.b */
/* loaded from: classes.dex */
public abstract class AbstractC20474b {
    /* renamed from: a */
    public static final List m65471a(InterfaceC20473a interfaceC20473a, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(interfaceC20473a, "<this>");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        InterfaceC20473a.a aVar = InterfaceC20473a.f60215a;
        C20814f c20814f = new C20814f(aVar.m65470b(), aVar.m65469a());
        builderAction.invoke(c20814f);
        return c20814f.m66661a();
    }
}
