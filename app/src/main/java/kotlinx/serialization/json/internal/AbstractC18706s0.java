package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.s0 */
/* loaded from: classes6.dex */
public abstract class AbstractC18706s0 {
    /* renamed from: a */
    public static final C18704r0 m60231a(AbstractC22443a json, String source) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(source, "source");
        return !json.m71659f().m71677a() ? new C18704r0(source) : new C18708t0(source);
    }
}
