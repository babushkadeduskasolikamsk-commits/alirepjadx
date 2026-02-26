package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import sa0.InterfaceC21492f;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.c0 */
/* loaded from: classes6.dex */
public final class C18674c0 extends AbstractC18673c {

    /* renamed from: g */
    public final JsonElement f54198g;

    public /* synthetic */ C18674c0(AbstractC22443a abstractC22443a, JsonElement jsonElement, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC22443a, jsonElement, (i11 & 4) != 0 ? null : str);
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18673c
    /* renamed from: l0 */
    public JsonElement mo60077l0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (tag == "primitive") {
            return mo60092z0();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return 0;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18673c
    /* renamed from: z0 */
    public JsonElement mo60092z0() {
        return this.f54198g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18674c0(AbstractC22443a json, JsonElement value, String str) {
        super(json, value, str, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f54198g = value;
        m70693c0("primitive");
    }
}
