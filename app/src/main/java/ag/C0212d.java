package ag;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mobile.performance.AbstractC21011s;
import ru.aliexpress.mobile.performance.C21009q;
import ru.aliexpress.mobile.performance.InterfaceC20987c0;

/* renamed from: ag.d */
/* loaded from: classes.dex */
public final class C0212d {

    /* renamed from: a */
    public static final C0212d f510a = new C0212d();

    /* renamed from: a */
    public final void m695a(String moleculeName, String moleculeVersion) {
        Intrinsics.checkNotNullParameter(moleculeName, "moleculeName");
        Intrinsics.checkNotNullParameter(moleculeVersion, "moleculeVersion");
        InterfaceC20987c0.a.m67295a(AbstractC21011s.m67327a(), "use_molecule", null, CollectionsKt.listOf((Object[]) new C21009q[]{new C21009q("name", moleculeName), new C21009q("version", moleculeVersion)}), 0, 10, null);
    }
}
