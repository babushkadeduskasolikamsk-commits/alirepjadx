package io;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;

/* renamed from: io.j */
/* loaded from: classes4.dex */
public final class C16834j {

    /* renamed from: a */
    public final Map f49190a = new LinkedHashMap();

    /* renamed from: a */
    public final AbstractC19771z m55711a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (AbstractC19771z) this.f49190a.remove(key);
    }

    /* renamed from: b */
    public final void m55712b(String key, AbstractC19771z body) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f49190a.put(key, body);
    }
}
