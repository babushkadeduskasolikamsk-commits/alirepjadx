package p554rg;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rg.f */
/* loaded from: classes.dex */
public final class C20814f implements InterfaceC20813e {

    /* renamed from: a */
    public final List f61578a;

    /* renamed from: b */
    public final List f61579b;

    /* renamed from: c */
    public final List f61580c;

    public C20814f(List defaultSchemes, List defaultHosts) {
        Intrinsics.checkNotNullParameter(defaultSchemes, "defaultSchemes");
        Intrinsics.checkNotNullParameter(defaultHosts, "defaultHosts");
        this.f61578a = defaultSchemes;
        this.f61579b = defaultHosts;
        this.f61580c = new ArrayList();
    }

    /* renamed from: a */
    public final List m66661a() {
        return AbstractC20812d.m66660a(CollectionsKt.toList(this.f61580c));
    }

    @Override // p554rg.InterfaceC20813e
    public void filter(Function1 builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        List list = this.f61580c;
        C20811c c20811c = new C20811c();
        builderAction.invoke(c20811c);
        list.add(c20811c.m66659d(this.f61578a, this.f61579b));
    }
}
