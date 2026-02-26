package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import sa0.InterfaceC21492f;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.j0 */
/* loaded from: classes6.dex */
public final class C18688j0 extends AbstractC18677e {

    /* renamed from: g */
    public final ArrayList f54223g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18688j0(AbstractC22443a json, Function1 nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.f54223g = new ArrayList();
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18677e, ua0.AbstractC22143n1
    /* renamed from: a0 */
    public String mo60113a0(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return String.valueOf(i11);
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18677e
    /* renamed from: r0 */
    public JsonElement mo60094r0() {
        return new JsonArray(this.f54223g);
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18677e
    /* renamed from: v0 */
    public void mo60095v0(String key, JsonElement element) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        this.f54223g.add(Integer.parseInt(key), element);
    }
}
