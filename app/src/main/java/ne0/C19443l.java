package ne0;

import com.fusion.InterfaceC8554b;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p400lw.C18991e;

/* renamed from: ne0.l */
/* loaded from: classes3.dex */
public final class C19443l {

    /* renamed from: a */
    public final Map f57055a = new LinkedHashMap();

    /* renamed from: a */
    public final C19442k m62356a(String screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        return (C19442k) this.f57055a.get(C19441j.m62349a(screenId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final C19442k m62357b(String screenId, C19442k sharedState) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(sharedState, "sharedState");
        Map map = this.f57055a;
        C19441j c19441jM62349a = C19441j.m62349a(screenId);
        Object obj = map.get(c19441jM62349a);
        if (obj == 0) {
            map.put(c19441jM62349a, sharedState);
        } else {
            sharedState = obj;
        }
        return sharedState;
    }

    /* renamed from: c */
    public final void m62358c(String screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        this.f57055a.remove(C19441j.m62349a(screenId));
    }

    /* renamed from: d */
    public final void m62359d(InterfaceC8554b context, String screenIdToUpdate, String name, List path, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenIdToUpdate, "screenIdToUpdate");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        C19442k c19442k = (C19442k) this.f57055a.get(C19441j.m62349a(screenIdToUpdate));
        if (c19442k != null) {
            c19442k.m62355b(context, C18991e.m60937b(CollectionsKt.plus((Collection) CollectionsKt.listOf(name), (Iterable) path)), obj);
        }
    }
}
