package kotlinx.serialization.json.internal;

import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import va0.AbstractC22443a;
import va0.C22444a0;
import va0.C22447c;

/* renamed from: kotlinx.serialization.json.internal.l0 */
/* loaded from: classes6.dex */
public final class C18692l0 extends C18684h0 {

    /* renamed from: h */
    public String f54231h;

    /* renamed from: i */
    public boolean f54232i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18692l0(AbstractC22443a json, Function1 nodeConsumer) {
        super(json, nodeConsumer);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.f54232i = true;
    }

    @Override // kotlinx.serialization.json.internal.C18684h0, kotlinx.serialization.json.internal.AbstractC18677e
    /* renamed from: r0 */
    public JsonElement mo60094r0() {
        return new JsonObject(m60157w0());
    }

    @Override // kotlinx.serialization.json.internal.C18684h0, kotlinx.serialization.json.internal.AbstractC18677e
    /* renamed from: v0 */
    public void mo60095v0(String key, JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        if (!this.f54232i) {
            Map mapM60157w0 = m60157w0();
            String str = this.f54231h;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tag");
                str = null;
            }
            mapM60157w0.put(str, element);
            this.f54232i = true;
            return;
        }
        if (element instanceof JsonPrimitive) {
            this.f54231h = ((JsonPrimitive) element).mo59971b();
            this.f54232i = false;
        } else {
            if (element instanceof JsonObject) {
                throw AbstractC18717y.m60252d(C22444a0.f66725a.getDescriptor());
            }
            if (!(element instanceof JsonArray)) {
                throw new NoWhenBranchMatchedException();
            }
            throw AbstractC18717y.m60252d(C22447c.f66733a.getDescriptor());
        }
    }
}
