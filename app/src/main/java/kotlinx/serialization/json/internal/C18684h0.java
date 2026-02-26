package kotlinx.serialization.json.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import qa0.InterfaceC20427l;
import sa0.InterfaceC21492f;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.h0 */
/* loaded from: classes3.dex */
public class C18684h0 extends AbstractC18677e {

    /* renamed from: g */
    public final Map f54218g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18684h0(AbstractC22443a json, Function1 nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.f54218g = new LinkedHashMap();
    }

    @Override // ua0.AbstractC22196z2, ta0.InterfaceC21830d
    /* renamed from: D */
    public void mo60156D(InterfaceC21492f descriptor, int i11, InterfaceC20427l serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (obj != null || this.f54203d.m71686j()) {
            super.mo60156D(descriptor, i11, serializer, obj);
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18677e
    /* renamed from: r0 */
    public JsonElement mo60094r0() {
        return new JsonObject(this.f54218g);
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18677e
    /* renamed from: v0 */
    public void mo60095v0(String key, JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        this.f54218g.put(key, element);
    }

    /* renamed from: w0 */
    public final Map m60157w0() {
        return this.f54218g;
    }
}
