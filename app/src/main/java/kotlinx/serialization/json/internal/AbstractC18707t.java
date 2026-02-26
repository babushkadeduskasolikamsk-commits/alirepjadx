package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.t */
/* loaded from: classes3.dex */
public abstract class AbstractC18707t {
    /* renamed from: a */
    public static final C18695n m60232a(InterfaceC18713w sb2, AbstractC22443a json) {
        Intrinsics.checkNotNullParameter(sb2, "sb");
        Intrinsics.checkNotNullParameter(json, "json");
        return json.m71659f().m71689m() ? new C18705s(sb2, json) : new C18695n(sb2);
    }
}
