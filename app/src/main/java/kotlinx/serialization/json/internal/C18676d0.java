package kotlinx.serialization.json.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.d0 */
/* loaded from: classes6.dex */
public final class C18676d0 extends AbstractC18677e {

    /* renamed from: g */
    public JsonElement f54200g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18676d0(AbstractC22443a json, Function1 nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        m70719Y("primitive");
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18677e
    /* renamed from: r0 */
    public JsonElement mo60094r0() {
        JsonElement jsonElement = this.f54200g;
        if (jsonElement != null) {
            return jsonElement;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18677e
    /* renamed from: v0 */
    public void mo60095v0(String key, JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        if (key != "primitive") {
            throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
        }
        if (this.f54200g != null) {
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
        }
        this.f54200g = element;
        m60131s0().invoke(element);
    }
}
