package p536qy;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p592rx.C21313d;

/* renamed from: qy.b */
/* loaded from: classes.dex */
public final class C20556b {

    /* renamed from: a */
    public final Map f60539a = new LinkedHashMap();

    /* renamed from: a */
    public final InterfaceC20557c m65742a(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        return (InterfaceC20557c) this.f60539a.get(typeId);
    }

    /* renamed from: b */
    public final void m65743b(Map providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.f60539a.putAll(providers);
    }
}
