package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19691c0;

/* renamed from: okhttp3.internal.connection.h */
/* loaded from: classes3.dex */
public final class C19716h {

    /* renamed from: a */
    public final Set f58086a = new LinkedHashSet();

    /* renamed from: a */
    public final synchronized void m63157a(C19691c0 route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.f58086a.remove(route);
    }

    /* renamed from: b */
    public final synchronized void m63158b(C19691c0 failedRoute) {
        Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        this.f58086a.add(failedRoute);
    }

    /* renamed from: c */
    public final synchronized boolean m63159c(C19691c0 route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.f58086a.contains(route);
    }
}
